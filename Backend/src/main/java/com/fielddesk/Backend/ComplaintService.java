package com.fielddesk.Backend;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ComplaintService {

    private final ComplaintRepository repo;

    public ComplaintService(ComplaintRepository repo) {
        this.repo = repo;
    }

    public Complaint updateStatus(Long id, ComplaintStatus newStatus) {
        Complaint c = repo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Complaint not found"));

        ComplaintStatus current = c.getStatus();

        boolean allowed = (current == ComplaintStatus.OPEN && newStatus == ComplaintStatus.IN_PROGRESS)
                       || (current == ComplaintStatus.IN_PROGRESS && newStatus == ComplaintStatus.RESOLVED);

        if (!allowed) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "Invalid status transition from " + current + " to " + newStatus);
        }

        c.setStatus(newStatus);
        c.setUpdatedAt(LocalDateTime.now());
        return repo.save(c);
    }
}