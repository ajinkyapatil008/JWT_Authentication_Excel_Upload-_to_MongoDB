package com.example.excel_mongodb_project.file;

import java.util.List;
import java.util.Map;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UploadResponse {
    private int totalRows;
    private int inserted;
    private int skipped;
    // Errors: List of Map<String, Object> to represent {"row": 7, "reason": "email invalid"} [cite: 23]
    private List<Map<String, Object>> errors; 
    private String batchId;
}
