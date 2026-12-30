# CyberTrace | OSINT & Digital Evidence Integrity

[![Java validation](https://github.com/fatimalira-dev/cybertrace/actions/workflows/ci.yml/badge.svg)](https://github.com/fatimalira-dev/cybertrace/actions)

An educational full-stack Java application for recording simulated cybercrime cases and checking whether a sample file matches a previously recorded SHA-256 digest.

## Architecture
```mermaid
flowchart LR
 A[Browser interface] --> B[Spring Boot REST API]
 B --> C[H2 database]
 B --> D[SHA-256 digest]
 B --> E[Analytics CSV]
 A --> F[Local OSINT worksheet]
 F --> G[JSON investigation report]
 G --> A
```

## Features
- Five case categories: phishing, malware, fraud, unauthorized access and data breach.
- Create and list cases; register evidence hashes and compare uploaded files.
- Category analytics and CSV export suitable for importing into Power BI.
- Six REST endpoints and two relational tables.

## OSINT investigation worksheet

The browser interface includes a case-linked worksheet for manually documenting public-source observations, confidence and source references. Local URL parsing extracts the hostname, scheme and port and highlights basic review indicators. Reports can be exported as JSON and registered through the existing SHA-256 evidence workflow. No external lookups, automated collection, reputation verdicts or persistent OSINT storage are provided. An automated Chromium workflow now covers case validation, URL review indicators, JSON export and report integrity verification. See the Actions tab for the latest test result.

## Run locally
Requirements: Java 17 and Maven.
```sh
mvn clean verify
mvn spring-boot:run
```
Open http://localhost:8080. Create a case, upload a harmless sample text file, list evidence to obtain its ID, and verify the same file. Change the file and verify again to see a mismatch.

## OSINT demo

1. Create a simulated phishing case.
2. Enter its case ID in the OSINT worksheet and use `http://example.org:8081/sample` as a fictional training indicator.
3. Record a source reference, observations and confidence. Generate the report and review the HTTP and non-default port indicators.
4. Download the JSON report and register it in the evidence section. Verify the same file to confirm its digest matches.

## Validation
The initial GitHub Actions run passed Java compilation and the known SHA-256 digest test. Additional integration tests cover case creation, evidence registration, matching and modified files, analytics and invalid input. The [end-to-end browser run #5](https://github.com/fatimalira-dev/cybertrace/actions/runs/52704007548) passed, including case creation, file registration, hash verification and screenshot capture. Download the cybertrace-screenshot artifact from that run to view the actual interface.

## Scope
Local educational prototype: H2 is in-memory, data resets on restart, and uploaded contents are not retained. No authentication, production chain-of-custody controls or actual Power BI report is included. SHA-256 comparison alone does not establish authenticity.
