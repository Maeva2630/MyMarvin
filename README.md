# MyMarvin

> **Epitech Tek2 — DevOps (Jenkins, JCasC, Groovy Job DSL, Docker)**  
> Automated, reproducible Jenkins instance configured entirely as code using Jenkins Configuration as Code (`JCasC`), Groovy Job DSL, and Docker Compose.

---

## Overview

**MyMarvin** deploys a ready-to-use Jenkins server with zero manual UI configuration:
- **Containerized Jenkins**: Custom `Dockerfile` installing required plugins (JCasC, Role-Based Authorization Strategy, Job DSL, Git, etc.).
- **Configuration as Code (`my_marvin.yml`)**: Automatically provisions users, role-based access control (RBAC) permissions, and system settings on startup.
- **Automated Job Provisioning (`job_dsl.groovy`)**: Dynamically creates folders and seed jobs that can clone and build arbitrary GitHub repositories.
- **Secret Management**: User credentials are injected via environment variables (`.env`) rather than hardcoded in YAML.

---

## Quick Start

### Prerequisites
- Docker & Docker Compose

### Setup & Run
1. Copy the environment template and set your desired passwords:
```bash
cp .env.example .env
```

2. Build and start the Jenkins container:
```bash
docker compose up --build -d
```

3. Open Jenkins in your browser at `http://localhost:8080`.

---

## Project Structure

```text
.
├── Dockerfile            # Custom Jenkins image with plugins
├── docker-compose.yaml   # Service definition & JCasC volume mounts
├── my_marvin.yml         # Jenkins Configuration as Code (users, RBAC, seed job)
├── job_dsl.groovy        # Groovy Job DSL scripts for dynamic pipeline creation
├── .env.example          # Environment variable template for user passwords
└── bonus/                # Additional configuration experiments
```

---

## Credits

Built as an Epitech Tek2 DevOps project by **Maëva Arroniz** ([@Maeva2630](https://github.com/Maeva2630)) and **Julie Vincent**.
