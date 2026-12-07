package ai.learn.mcp.dto;

public record MedicineInfo(String name, String genericName, String category,
                           double price, int stock, boolean prescriptionRequired) {}

