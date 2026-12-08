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
@RequestMapping("/api/streets")
@CrossOrigin(origins = "*")
public class StreetController {

    private final StreetRepository streetRepo;
    private final BlockRepository blockRepo;

    public StreetController(StreetRepository streetRepo, BlockRepository blockRepo) {
        this.streetRepo = streetRepo;
        this.blockRepo = blockRepo;
    }

    @GetMapping
    public List<Street> getAll() {
        return streetRepo.findAll();
    }

    @GetMapping("/{id}")
    public Street getOne(@PathVariable Long id) {
        return streetRepo.findById(id).orElse(null);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String, Object> body) {
        Street street = new Street();
        street.setName((String) body.get("name"));
        if (body.get("code") != null) {
            street.setCode((String) body.get("code"));
        }

        if (body.get("blockId") != null) {
            Long blockId = Long.valueOf(body.get("blockId").toString());
            Block block = blockRepo.findById(blockId).orElse(null);
            if (block == null) {
                return ResponseEntity.badRequest().body("Block not found with id: " + blockId);
            }
            street.setBlock(block);
        }
        return ResponseEntity.ok(streetRepo.save(street));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        streetRepo.deleteById(id);
    }
}