package org.springframework.samples.petclinic.pettypes;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class PetTypeDetailService {
	private final PetTypeDetailRepository repository;

	public PetTypeDetailService(PetTypeDetailRepository repository) {
		this.repository = repository;
	}

	public List<PetTypeDetail> findAll() {
		return repository.findAll();
	}

	public Optional<PetTypeDetail> findByPetTypeId(Integer petTypeId) {
		return repository.findByPetTypeId(petTypeId);
	}

	@Transactional
	public PetTypeDetail save(PetTypeDetail detail) {
		return repository.save(detail);
	}

	
}
