# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build Commands

This project supports both Maven and Gradle builds:

### Maven (Primary)
- **Build**: `./mvnw package` or `./mvnw clean package`
- **Run application**: `./mvnw spring-boot:run`
- **Run tests**: `./mvnw test`
- **Build container**: `./mvnw spring-boot:build-image`
- **Compile CSS**: `./mvnw package -P css` (when modifying SCSS files)
- **Format code**: `./mvnw spring-javaformat:apply`
- **Check code style**: `./mvnw spring-javaformat:validate`

### Gradle (Alternative)
- **Build**: `./gradlew build`
- **Run application**: `./gradlew bootRun`
- **Run tests**: `./gradlew test`
- **Format code**: `./gradlew format`
- **Check code style**: `./gradlew checkFormat`

### Database Profiles
- **Default (H2)**: No profile needed
- **MySQL**: `-Dspring.profiles.active=mysql`
- **PostgreSQL**: `-Dspring.profiles.active=postgres`

## Architecture Overview

Spring PetClinic is a Spring Boot web application demonstrating Spring MVC with Thymeleaf templates.

### Core Structure
- **Main Class**: `PetClinicApplication.java` - Standard Spring Boot entry point
- **Package Structure**:
  - `owner` - Owner and Pet management (entities, controllers, repositories)
  - `vet` - Veterinarian management (entities, controllers, repositories)
  - `system` - System configuration (caching, web config, welcome page)
  - `model` - Base entity classes and common domain objects

### Key Patterns
- **Entity Hierarchy**: `BaseEntity` → `NamedEntity` → domain entities
- **Repository Pattern**: Spring Data JPA repositories for data access
- **MVC Controllers**: Spring MVC with Thymeleaf view resolution
- **Caching**: JCache implementation with Caffeine for veterinarian data
- **Validation**: Bean Validation (JSR-303) with custom validators

### Database Configuration
- Uses H2 in-memory database by default
- Supports MySQL and PostgreSQL with Spring profiles
- Test containers integration for database testing

### Frontend Stack
- **Templates**: Thymeleaf with Bootstrap 5.3.6
- **CSS**: SCSS compilation with Bootstrap integration
- **Static Resources**: Served from `src/main/resources/static`

### Test Structure
- Integration tests using `@SpringBootTest`
- Test-specific main classes: `PetClinicIntegrationTests`, `MySqlTestApplication`, `PostgresIntegrationTests`
- Testcontainers for database integration testing

## Git Workflow Requirements

**MANDATORY**: For ALL code changes, fixes, and features, Claude MUST follow this workflow:

### 1. Branch Creation
- **ALWAYS** create a new branch before making any changes
- **NEVER** commit directly to the main branch
- Use descriptive branch naming conventions:
  - `feature/description-of-feature` (e.g., `feature/add-pet-vaccination-tracking`)
  - `fix/description-of-fix` (e.g., `fix/owner-search-validation-error`)
  - `refactor/description-of-refactor` (e.g., `refactor/extract-pet-service-logic`)
  - `docs/description-of-docs` (e.g., `docs/update-api-documentation`)

### 2. Commit Message Standards
Follow conventional commit format for ALL commits:
```
<type>(<scope>): <description>

[optional body]

[optional footer(s)]
```

**Types**: feat, fix, docs, style, refactor, test, chore
**Examples**:
- `feat(owners): add advanced search functionality with filters`
- `fix(pets): resolve validation error on pet registration form`
- `refactor(vets): extract specialty service into separate component`
- `docs: update CHANGELOG.md with new pet management features`

### 3. Documentation Requirements
- **ALWAYS** update CHANGELOG.md before completing any feature or fix
- Follow semantic versioning principles
- Document all user-facing changes and technical improvements
- Include migration notes if database schema changes

## Documentation Standards

### CHANGELOG.md Maintenance
Every change MUST be documented in CHANGELOG.md with the following structure:

```markdown
## [Unreleased]

### Added
- New features and capabilities

### Changed
- Changes to existing functionality

### Fixed
- Bug fixes and error corrections

### Removed
- Deprecated or removed features

### Security
- Security-related changes
```

### Required Information for Each Entry
- **What**: Clear description of the change
- **Why**: Reason for the change (if not obvious)
- **Impact**: How it affects users or the system
- **Breaking Changes**: Any backwards compatibility issues

## Enforcement Rules

**These rules are NON-NEGOTIABLE and must be followed for every request:**

1. **No Direct Main Branch Changes**: All work must happen in feature branches
2. **Pre-commit Documentation**: CHANGELOG.md must be updated before any commit
3. **Descriptive Commits**: All commit messages must clearly explain what and why
4. **Testing Requirements**: Run tests and ensure they pass before finalizing changes
5. **Code Formatting**: Apply code formatting rules before committing
6. **Complete Workflow**: Branch → Changes → Documentation → Testing → Commit

### Workflow Checklist
Before completing any task, verify:
- [ ] New branch created with descriptive name
- [ ] All changes implemented and tested
- [ ] CHANGELOG.md updated with appropriate entry
- [ ] Code formatted according to project standards
- [ ] Tests passing
- [ ] Commit message follows conventional format
- [ ] Ready for potential merge to main branch