package com.fielddesk.Backend;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sites")
@CrossOrigin(origins = "*")
public class SiteController {

    private final SiteRepository siteRepo;
    private final StreetRepository streetRepo;

    public SiteController(SiteRepository siteRepo, StreetRepository streetRepo) {
        this.siteRepo = siteRepo;
        this.streetRepo = streetRepo;
    }

    @GetMapping
    public List<Site> getAll() {
        return siteRepo.findAll();
    }
@PostMapping
public ResponseEntity<?> create(@RequestBody Map<String, Object> body) {
    String code = (String) body.get("code");
    String name = (String) body.get("name");
    Long streetId = Long.valueOf(body.get("streetId").toString());

    if (siteRepo.existsByCode(code)) {
        return ResponseEntity.badRequest().body("Code already exists");
    }

    Street street = streetRepo.findById(streetId).orElseThrow();
    Site site = new Site();
    site.setCode(code);
    site.setName(name);
    site.setStreet(street);
    return ResponseEntity.ok(siteRepo.save(site));  
    }
    @GetMapping("/{id}")
    public Site getOne(@PathVariable Long id) {
        return siteRepo.findById(id).orElse(null);
    }

    

    @PutMapping("/{id}")
    public Site update(@PathVariable Long id, @RequestBody Site updated) {
        Site site = siteRepo.findById(id).orElse(null);
        if (site == null) return null;
        site.setCode(updated.getCode());
        site.setName(updated.getName());
        if (updated.getStreet() != null && updated.getStreet().getId() != null) {
            Street street = streetRepo.findById(updated.getStreet().getId()).orElse(null);
            site.setStreet(street);
        }
        return siteRepo.save(site);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        siteRepo.deleteById(id);
    }
}