package com.fielddesk.Backend;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/visits")
@CrossOrigin(origins = "*")
public class VisitController {

    @Autowired
    private VisitRepository visitRepo;

    @Autowired
    private ComplaintRepository complaintRepo;

    @PostMapping
    public Visit createVisit(@RequestBody Map<String, Object> body) {
        Visit v = new Visit();
        v.setAreaId(Long.valueOf(body.get("areaId").toString()));
        v.setNotes(body.get("notes").toString());
        Visit savedVisit = visitRepo.save(v);

        // Visit se Complaint auto-banega
        Complaint c = new Complaint();
        c.setAreaId(savedVisit.getAreaId());
        c.setDescription(savedVisit.getNotes());
        c.setStatus(ComplaintStatus.OPEN);
        complaintRepo.save(c);

        return savedVisit;
    }

    @GetMapping
    public java.util.List<Visit> getAll() {
        return visitRepo.findAll();
    }
}