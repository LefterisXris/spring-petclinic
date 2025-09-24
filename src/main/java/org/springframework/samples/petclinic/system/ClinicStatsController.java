/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.system;

import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.samples.petclinic.owner.PetRepository;
import org.springframework.samples.petclinic.vet.VetRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for clinic statistics.
 */
@RestController
public class ClinicStatsController {

	private final OwnerRepository ownerRepository;

	private final PetRepository petRepository;

	private final VetRepository vetRepository;

	public ClinicStatsController(OwnerRepository ownerRepository, PetRepository petRepository,
			VetRepository vetRepository) {
		this.ownerRepository = ownerRepository;
		this.petRepository = petRepository;
		this.vetRepository = vetRepository;
	}

	/**
	 * Returns basic clinic statistics including total counts of pets, owners, and
	 * veterinarians.
	 * @return clinic statistics as JSON
	 */
	@GetMapping("/api/stats")
	public ClinicStats getClinicStats() {
		long totalPets = petRepository.count();
		long totalOwners = ownerRepository.count();
		long totalVets = vetRepository.count();

		return new ClinicStats(totalPets, totalOwners, totalVets);
	}

}