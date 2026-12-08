package com.fielddesk.Backend;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/zones")
@CrossOrigin(origins = "*")
public class ZoneController {
    private final ZoneRepository zoneRepo;
    public ZoneController(ZoneRepository zoneRepo) { this.zoneRepo = zoneRepo; }

    @GetMapping
    public List<Zone> getAll() { return zoneRepo.findAll(); }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String, Object> body) {
        Zone zone = new Zone();
        zone.setName((String) body.get("name"));
        if (body.get("code") != null) zone.setCode((String) body.get("code"));
        return ResponseEntity.ok(zoneRepo.save(zone));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { zoneRepo.deleteById(id); }
}