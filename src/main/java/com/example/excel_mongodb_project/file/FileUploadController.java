package com.example.excel_mongodb_project.file;

import java.util.Collections;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.excel_mongodb_project.exception.FileUploadException;

@RestController
@RequestMapping("/api/files")
public class FileUploadController {

    private final ExcelService excelService;

    public FileUploadController(ExcelService excelService) {
        this.excelService = excelService;
    }

    // Endpoint: POST /api/files/upload [cite: 11]
    // Requires Authorization: Bearer <JWT> [cite: 12, 26]
    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(
            @RequestParam("file") MultipartFile file,
            @AuthenticationPrincipal UserDetails userDetails) { // Get username from JWT

        if (userDetails == null) {
            // Should be caught by SecurityConfig, but as a safeguard
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Collections.singletonMap("error", "Unauthenticated request [cite: 26]"));
        }

        try {
            String username = userDetails.getUsername();
            // Process file [cite: 14]
            UploadResponse response = excelService.processExcelFile(file, username); 
            
            // Return 200 OK with formatted response [cite: 22]
            return ResponseEntity.ok(response); 

        } catch (FileUploadException e) {
            // File type or size validation failure [cite: 27]
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Collections.singletonMap("error", e.getMessage()));
        } catch (Exception e) {
            // General server error
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.singletonMap("error", "An unexpected error occurred during file processing."));
        }
    }
}
