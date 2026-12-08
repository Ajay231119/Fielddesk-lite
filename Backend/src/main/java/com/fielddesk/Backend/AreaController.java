package com.fielddesk.Backend;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
@RequestMapping("/api/areas")
@CrossOrigin(origins = "*")
public class AreaController {

    private final AreaRepository repo;

    public AreaController(AreaRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Area> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}/children")
    public List<Area> children(@PathVariable Long id) {
    return repo.findByParentId(id);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Area area) {
        String type = area.getType();
        Long parentId = area.getParentId();

        if ("Zone".equals(type) && parentId != null) {
            return ResponseEntity.status(400).body(Map.of("error", "Zone has no parent"));
        }
        if ("Block".equals(type)) {
            if (parentId == null) return ResponseEntity.status(400).body(Map.of("error", "Block needs Zone parent"));
            Area parent = repo.findById(parentId).orElse(null);
            if (parent == null || !"Zone".equals(parent.getType()))
                return ResponseEntity.status(400).body(Map.of("error", "Block parent must be Zone"));
        }
        if ("Street".equals(type)) {
            if (parentId == null) return ResponseEntity.status(400).body(Map.of("error", "Street needs Block parent"));
            Area parent = repo.findById(parentId).orElse(null);
            if (parent == null || !"Block".equals(parent.getType()))
                return ResponseEntity.status(400).body(Map.of("error", "Street parent must be Block"));
        }
        return ResponseEntity.ok(repo.save(area));
    }
}