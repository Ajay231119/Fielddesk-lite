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
@RequestMapping("/api/blocks")
@CrossOrigin(origins = "*")
public class BlockController {
    private final BlockRepository blockRepo;
    private final ZoneRepository zoneRepo;
    public BlockController(BlockRepository blockRepo, ZoneRepository zoneRepo) {
        this.blockRepo = blockRepo;
        this.zoneRepo = zoneRepo;
    }

    @GetMapping
    public List<Block> getAll() { return blockRepo.findAll(); }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String, Object> body) {
        Block block = new Block();
        block.setName((String) body.get("name"));
        if (body.get("code") != null) block.setCode((String) body.get("code"));

        if (body.get("zoneId") != null) {
            Long zoneId = Long.valueOf(body.get("zoneId").toString());
            Zone zone = zoneRepo.findById(zoneId).orElse(null);
            if (zone == null) return ResponseEntity.badRequest().body("Zone not found with id: " + zoneId);
            block.setZone(zone);
        }
        return ResponseEntity.ok(blockRepo.save(block));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { blockRepo.deleteById(id); }
}