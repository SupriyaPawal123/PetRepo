package org.springframework.samples.petclinic.pettypes;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PetTypeDetailRepository extends JpaRepository<PetTypeDetail, Integer> {
    Optional<PetTypeDetail> findByPetTypeId(Integer petTypeId);
//    void deleteByPetTypeId(Integer petTypeId);
}
