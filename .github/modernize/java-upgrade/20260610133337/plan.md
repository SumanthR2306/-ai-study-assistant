# Upgrade Plan: ai-study-assistant (20260610133337)

- **Generated**: 2026-06-10 13:34:00
- **HEAD Branch**: appmod/java-upgrade-20260608142543
- **HEAD Commit ID**: N/A

## Available Tools

**JDKs**
- JDK 21.0.11: C:\Program Files\Java\jdk-21.0.11\bin (available, current project target)
- JDK 21.0.10: C:\Users\suman\AppData\Local\jdks\jdk-21.0.10\bin (available)

**Build Tools**
- Maven 3.9.16: C:\Program Files\Apache\Maven\bin (available)
- Maven Wrapper: 3.6.3 → **<TO_BE_UPGRADED>** to 3.9.16+ (upgrade recommended for modern Java 21 builds and reproducibility)

## Guidelines

> Note: You can add any specific guidelines or constraints for the upgrade process here if needed, bullet points are preferred.

## Options

- Working branch: appmod/java-upgrade-20260610133337
- Run tests before and after the upgrade: true

## Upgrade Goals

- Java 21 (latest LTS runtime)

## Technology Stack

| Technology/Dependency | Current | Min Compatible | Why Incompatible |
| --------------------- | ------- | -------------- | ---------------- |
| Java | 21 | 21 | User requested latest LTS; already targeted |
| Spring Boot | 3.3.5 | 3.3.5 | Compatible with Java 21 |
| Maven Wrapper | 3.6.3 | 3.9.0 | 3.6.x is EOL; upgrade recommended for reproducible modern builds |
| maven-compiler-plugin | 3.13.0 (managed) | 3.11.0 | Current managed plugin is compatible with Java 21 |

## Derived Upgrades

- Maven Wrapper upgrade from 3.6.3 to 3.9.16 is recommended to keep the build environment aligned with supported modern Maven releases.

## Impact Analysis

### Dependency Changes

| File | Dependency | Current | Action | Target | Reason |
|------|-----------|---------|--------|--------|--------|
| .mvn/wrapper/maven-wrapper.properties | apache-maven distributionUrl | 3.6.3 | upgrade | 3.9.16 | Modern Maven wrapper version for Java 21 build reproducibility |

### Source Code Changes

| File | Location | Current | Required Change | Reason |
|------|----------|---------|----------------|--------|
| (none) | | | | No source code changes required; project already targets Java 21 |

### Configuration Changes

| File | Property/Setting | Current | Required Change | Reason |
|------|------------------|---------|-----------------|--------|
| .mvn/wrapper/maven-wrapper.properties | distributionUrl | 3.6.3 | 3.9.16 | Upgrade Maven wrapper to a supported modern release |

### CI/CD Changes

| File | Location | Current | Required Change |
|------|----------|---------|----------------|
| (none detected) | | | No CI/CD files with hardcoded Java runtime versions were found in the project root |

### Risks & Warnings

- **Wrapper compatibility**: The project already targets Java 21, but the existing Maven wrapper is 3.6.3 and is EOL. Upgrading the wrapper distribution to 3.9.16 mitigates future build instability and aligns the build with the installed modern Maven toolchain.
- **Project state mismatch**: `java.version` is already 21. The main risk is not a code downgrade, but ensuring the local build environment and wrapper both use Java 21 successfully.

## Upgrade Steps

- Step 1: Verify Java 21 runtime and Maven environment
  - **Rationale**: Confirm the requested target runtime is installed and the build environment can use it before changing any repository files.
  - **Changes to Make**: No repository changes required; verify installed JDK and Maven.
  - **Verification**: `powershell -Command "$env:JAVA_HOME='C:\Program Files\Java\jdk-21.0.11'; $env:PATH='${env:JAVA_HOME}\bin;${env:PATH}'; & java -version; & javac -version; & '.\mvnw.cmd' -version"`

- Step 2: Baseline compile and test on Java 21
  - **Rationale**: Validate the current project state against the target runtime and identify any existing compile/test issues before applying toolchain upgrades.
  - **Changes to Make**: None.
  - **Verification**: `powershell -Command "$env:JAVA_HOME='C:\Program Files\Java\jdk-21.0.11'; $env:PATH='${env:JAVA_HOME}\bin;${env:PATH}'; & '.\mvnw.cmd' clean test-compile -q && & '.\mvnw.cmd' clean test -q"`

- Step 3: Upgrade Maven wrapper distribution to 3.9.16
  - **Rationale**: Align the project's reproducible build environment with a supported modern Maven version for Java 21.
  - **Changes to Make**: Update `.mvn/wrapper/maven-wrapper.properties` distributionUrl to Maven 3.9.16.
  - **Verification**: `powershell -Command "$env:JAVA_HOME='C:\Program Files\Java\jdk-21.0.11'; $env:PATH='${env:JAVA_HOME}\bin;${env:PATH}'; & '.\mvnw.cmd' -version"`

- Step 4: Final validation with Maven wrapper and Java 21
  - **Rationale**: Confirm the project builds and all tests pass after ensuring the runtime and wrapper are aligned.
  - **Changes to Make**: Validate final state of wrapper and project build.
  - **Verification**: `powershell -Command "$env:JAVA_HOME='C:\Program Files\Java\jdk-21.0.11'; $env:PATH='${env:JAVA_HOME}\bin;${env:PATH}'; & '.\mvnw.cmd' clean test -q"`
