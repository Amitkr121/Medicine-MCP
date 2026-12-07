package ai.learn.mcp.dto;

import java.util.List;

public record MedicineSearchResult(
        String status,          // "found" | "not_found"
        String message,         // human-readable summary
        MedicineInfo bestMatch,
        List<MedicineInfo> cheaperAlternatives,   // same generic, different brand
        String hint       // ← only populated when status = "not_found"
) {}
