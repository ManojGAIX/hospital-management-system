package com.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.hospital.model.ScanReport;
import com.hospital.repository.ScanReportRepository;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/api/scanreports")
// FIXED: Ensured GET is explicitly allowed from your Vite frontend port origin
@CrossOrigin(origins = "http://localhost:5173", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE})
public class ScanReportController {

    @Autowired
    private ScanReportRepository repo;

    @Value("${file.upload-dir}")
    private String uploadDir;

    @GetMapping
    public List<ScanReport> getAllReports() {
        return repo.findAll();
    }

    // =========================================================================
    // NEW: DEDICATED STREAMING DOWNLOAD ENDPOINT
    // =========================================================================
    @GetMapping("/download/{fileName:.+}")
    public ResponseEntity<Resource> downloadFile(@PathVariable String fileName) {
        try {
            // Resolve file location on your D Drive safely
            Path filePath = Paths.get(uploadDir).resolve(fileName).normalize();
            Resource resource = new UrlResource(filePath.toUri());

            if (!resource.exists() || !resource.isReadable()) {
                return ResponseEntity.notFound().build();
            }

            // Probe content type dynamically (e.g., application/pdf, image/jpeg)
            String contentType = Files.probeContentType(filePath);
            if (contentType == null) {
                contentType = "application/octet-stream";
            }

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    // inline allows preview/printing, attachment forces immediate file download
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                    .body(resource);

        } catch (MalformedURLException e) {
            return ResponseEntity.internalServerError().build();
        } catch (IOException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> uploadReport(
            @RequestParam("patientId") Long patientId,
            @RequestParam("patientName") String patientName,
            @RequestParam("reportType") String reportType,
            @RequestParam("uploadDate") String uploadDate,
            @RequestParam("file") MultipartFile file
    ) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("Please select a file to upload.");
        }

        try {
            File directory = new File(uploadDir);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path filePath = Paths.get(uploadDir, fileName);
            Files.write(filePath, file.getBytes());

            ScanReport report = new ScanReport();
            report.setPatientId(patientId);
            report.setPatientName(patientName);
            report.setReportType(reportType);
            report.setFileName(fileName); 
            report.setUploadDate(uploadDate);

            repo.save(report);

            return ResponseEntity.ok("File Uploaded Successfully");

        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Upload failed: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReport(@PathVariable Long id) {
        try {
            repo.deleteById(id);
            return ResponseEntity.ok("Deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Delete failed");
        }
    }
}
