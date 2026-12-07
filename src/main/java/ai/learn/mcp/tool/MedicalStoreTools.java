package ai.learn.mcp.tool;

import ai.learn.mcp.database.entity.Medicine;
import ai.learn.mcp.database.repo.MedicineRepository;
import ai.learn.mcp.dto.MedicineInfo;
import ai.learn.mcp.dto.MedicineSearchResult;
import ai.learn.mcp.dto.StockInfo;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class MedicalStoreTools {

    private final MedicineRepository medicineRepository;

    @McpTool(name = "getMedicineInfo", description = "Search medicine by name. Returns the medicine plus cheaper " +
            "alternatives with the same generic name. If not found, retry with the generic name.",
            annotations = @McpTool.McpAnnotations(
                    readOnlyHint = true,
                    destructiveHint = false,
                    idempotentHint = true
            ))
    public MedicineSearchResult searchMedicines(
            @McpToolParam(description = "Medicine name to search, like 'Sumo' or 'isozip 20'") String name) {

        var direct = medicineRepository.findByNameContainingIgnoreCase(name);
        var byGeneric = medicineRepository.findByGenericNameContainingIgnoreCase(name);

        if (CollectionUtils.isEmpty(direct) && CollectionUtils.isEmpty(byGeneric)) {
            return new MedicineSearchResult(
                    "'" + name + "' not in store.",
                    null,
                    List.of(),
                    "Hint: try searching by the generic/active ingredient name " +
                            "(e.g. for 'Crocin Extra' try 'Paracetamol'), " +
                            "or use listByCategory to browse options."
            );
        }

        Medicine best;
        List<MedicineInfo> alternatives;
        String hint = "";
        String message = "";

// Combined pool: all candidates
        var all = new ArrayList<>(direct);
        byGeneric.stream()
                .filter(m -> all.stream()
                        .noneMatch(b -> b.getId().equals(m.getId())))
                .forEach(all::add);

        if (!direct.isEmpty()) {
            // 1. Exact match first, else shortest name (closest to query)
            best = direct.stream()
                    .filter(m -> m.getName().equalsIgnoreCase(name))
                    .findFirst()
                    .orElseGet(() -> direct.stream()
                            .min(Comparator.comparingInt(m -> m.getName().length()))
                            .orElse(direct.getFirst()));

            // Alternatives: same generic as best, cheaper, from the FULL pool
            alternatives = all.stream()
                    .filter(m -> !m.getId().equals(best.getId()))
                    .filter(m -> m.getGenericName().equalsIgnoreCase(best.getGenericName()))
                    .filter(m -> m.getPrice() < best.getPrice())
                    .sorted(Comparator.comparingDouble(Medicine::getPrice))
                    .limit(3)
                    .map(this::toInfo)
                    .toList();
            message = "Found " + best.getName() + " (₹" + best.getPrice() + ")";
            if (!alternatives.isEmpty()) {
                message += " with " + alternatives.size() + " cheaper alternative(s)";
            }
        } else {
            best = null;
            alternatives = all.stream()
                    .sorted(Comparator.comparingDouble(Medicine::getPrice))
                    .limit(3)
                    .map(this::toInfo)
                    .toList();
            message = "No exact brand match for '" + name + "'. Found "
                    + alternatives.size() + " medicine(s) with the same generic name.";
            hint = "Verify with the user whether these are what they need.";
        }

        return new MedicineSearchResult(
                message,
                best != null ? toInfo(best) : null,
                alternatives,
                hint
        );
    }

    @McpTool(name = "checkMedicineStock", description =
            "Look for stock info by requested name. Return medicine stock details for exact requested name "
                    + "like how many in stock along with name and prescription Type",
            annotations = @McpTool.McpAnnotations(
                    readOnlyHint = true,
                    destructiveHint = false,
                    idempotentHint = true
            ))
    public StockInfo checkStock(
            @McpToolParam(description = "Medicine name to search, like 'Sumo' or 'isozip 20'") String name) {

        return medicineRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .filter(med -> name.equalsIgnoreCase(med.getName()))
                .findFirst()
                .map(med -> new StockInfo(med.getName(), med.isPrescriptionRequired() ? "RX" : "OTC", med.getStock()))
                .orElseGet(() -> new StockInfo(name, null, 0));
    }

    @McpTool(name = "listMedicineByManufacturer", description =
            "Look for medicine for requested manufactured name. Return medicine info for requested manufacturer "
                    + "like how many in stock along with name and prescription Type",
            annotations = @McpTool.McpAnnotations(
                    readOnlyHint = true,
                    destructiveHint = false,
                    idempotentHint = true
            ))
    public List<MedicineInfo> listByManufacturer(
            @McpToolParam(description = "Manufacturer name to look, like 'GSK' or 'Abbott'") String manufacturer) {

        return medicineRepository.findByManufacturerContainingIgnoreCase(manufacturer)
                .stream()
                .map(this::toInfo)
                .toList();
    }

    private MedicineInfo toInfo(Medicine m) {
        return new MedicineInfo(m.getName(), m.getGenericName(), m.getCategory(),
                m.getPrice(), m.getStock(), m.isPrescriptionRequired());
    }
}
