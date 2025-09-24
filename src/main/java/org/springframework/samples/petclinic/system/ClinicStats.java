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

/**
 * Simple data transfer object representing clinic statistics.
 */
public class ClinicStats {

	private long totalPets;

	private long totalOwners;

	private long totalVets;

	public ClinicStats() {
	}

	public ClinicStats(long totalPets, long totalOwners, long totalVets) {
		this.totalPets = totalPets;
		this.totalOwners = totalOwners;
		this.totalVets = totalVets;
	}

	public long getTotalPets() {
		return totalPets;
	}

	public void setTotalPets(long totalPets) {
		this.totalPets = totalPets;
	}

	public long getTotalOwners() {
		return totalOwners;
	}

	public void setTotalOwners(long totalOwners) {
		this.totalOwners = totalOwners;
	}

	public long getTotalVets() {
		return totalVets;
	}

	public void setTotalVets(long totalVets) {
		this.totalVets = totalVets;
	}

}