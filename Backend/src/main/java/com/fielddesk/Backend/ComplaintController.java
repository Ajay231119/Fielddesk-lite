package com.fielddesk.Backend;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {

    private final ComplaintRepository complaintRepo;
    private final ComplaintService complaintsService;

    @Autowired
    
    public ComplaintController(ComplaintRepository complaintRepo, ComplaintService complaintsService) {
        this.complaintRepo = complaintRepo;
        this.complaintsService = complaintsService;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Complaint c) {
        if (c.getTitle() == null || c.getTitle().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Title is required"));
        }
        c.setStatus(ComplaintStatus.OPEN);
        return ResponseEntity.ok(complaintRepo.save(c));
    }

    @GetMapping
    public List<Complaint> getAll(@RequestParam(required = false) String status) {
        if (status != null) {
            return complaintRepo.findByStatus(ComplaintStatus.valueOf(status));
        }
        return complaintRepo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        var c = complaintRepo.findById(id).orElse(null);
        if (c == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(c);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String status = body.get("status");
        try {
            Complaint updated = complaintsService.updateStatus(id, ComplaintStatus.valueOf(status));
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}