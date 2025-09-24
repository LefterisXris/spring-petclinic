# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added
- New REST endpoint `/api/stats` that returns basic clinic statistics
  - Returns total number of pets, owners, and veterinarians in JSON format
  - Implemented `ClinicStatsController` for handling statistics requests
  - Created `ClinicStats` DTO for structured response format
  - Added `PetRepository` interface for pet entity operations
  - Extended `VetRepository` with count method for statistics
