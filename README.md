# CyberTrace — Digital Evidence Platform

A Java application for managing simulated cybercrime cases and verifying digital evidence integrity.

**Status:** Portfolio implementation in development.

## Planned implementation
- Java and Spring Boot MVC with REST APIs and H2 persistence.
- Five cybercrime categories.
- SHA-256 hashing and comparison for uploaded evidence.
- Case analytics and export for Power BI.

## Design
Browser → Spring MVC / REST controllers → case and evidence services → H2 database.

SHA-256 can detect differences between file contents and a previously recorded trusted digest; it does not by itself establish chain of custody or authenticity.

## Setup
The intended local environment is Java 17+ and Maven. Runnable setup instructions and test results will be added with the implementation.

Use synthetic cases only. Do not upload sensitive or real investigative evidence.
