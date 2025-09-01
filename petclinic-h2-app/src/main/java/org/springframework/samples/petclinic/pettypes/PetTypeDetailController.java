package org.springframework.samples.petclinic.pettypes;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class PetTypeDetailController {
    private final PetTypeDetailService service;

    public PetTypeDetailController(PetTypeDetailService service) {
        this.service = service;
    }

    @GetMapping("/details")
    public List<PetTypeDetail> getAll() {
        return service.findAll();
    }

    @GetMapping("/details/{petTypeId}")
    public ResponseEntity<PetTypeDetail> getByPetTypeId(@PathVariable Integer petTypeId) {
        return service.findByPetTypeId(petTypeId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/details/{petTypeId}")
    public ResponseEntity<PetTypeDetail> create(@PathVariable Integer petTypeId, @RequestBody PetTypeDetail detail) {
        detail.setPetTypeId(petTypeId);
        return ResponseEntity.ok(service.save(detail));
    }

    
}
