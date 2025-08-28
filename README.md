# HRMS Quickstart

[![CI](https://github.com/<owner>/<repo>/actions/workflows/ci.yml/badge.svg)](https://github.com/<owner>/<repo>/actions/workflows/ci.yml)
[![Docker Build & Push](https://github.com/<owner>/<repo>/actions/workflows/docker.yml/badge.svg)](https://github.com/<owner>/<repo>/actions/workflows/docker.yml)
[![Release Please](https://github.com/<owner>/<repo>/actions/workflows/release.yml/badge.svg)](https://github.com/<owner>/<repo>/actions/workflows/release.yml)

Run the minimal, runnable stack (Spring Boot backend + Vite/Vue frontend).

## Prerequisites

- Java 17+ and Maven (`mvn -v`)
- Node.js 18+ and npm (`node -v`, `npm -v`)

## Start Backend

- PowerShell: `mvn -f backend spring-boot:run`
- Health check: `http://localhost:8080/api/v1/health`

### API (MVP)

- List orgs: `GET /api/v1/organizations?q=&page=0&size=20`
- Create org: `POST /api/v1/organizations` with `{ "name": "Sales", "parentId": 1 }`
- List employees: `GET /api/v1/employees?q=&page=0&size=20`
- Create employee: `POST /api/v1/employees` with
  `{ "orgId":1, "firstName":"Jane", "lastName":"Doe", "email":"jane@example.com", "hireDate":"2024-01-01", "status":"ACTIVE" }`

## Start Frontend

- Install deps: `npm --prefix frontend ci` (or `npm --prefix frontend install`)
- Dev server: `npm --prefix frontend run dev`
- Open: `http://localhost:5173` and click “Check Health”
  - Use the Organizations/Employees sections to list and create sample data.

## Notes

- Vite proxy forwards `/api/*` to `http://localhost:8080`.
- Update env/config in `backend/src/main/resources/application.yml` and `frontend/vite.config.ts`.
- See `AGENTS.md` for repo conventions, testing, and PR standards.

## Docker

- Build images: `docker compose build`
- Start stack: `docker compose up -d`
- Frontend: http://localhost:5173
- Backend health: http://localhost:8080/api/v1/health

## CI

- CI builds run on GitHub Actions:
  - `CI`: builds/tests backend (Maven) and builds frontend (Vite).
  - `Docker Build & Push`: builds and pushes images to GHCR on `main` or tags (or manual dispatch).
- Images publish to `ghcr.io/<owner>/<repo>/{backend,frontend}` using `GITHUB_TOKEN`.

## Releases & Changelog

- Conventional Commits drive automated releases via Release Please (`.github/workflows/release.yml`).
- Merge PRs into `main` with `feat:`, `fix:`, etc. The bot will open/update a release PR, update `CHANGELOG.md`, and create a tag and GitHub Release when merged.
- Replace `<owner>/<repo>` in the badges above after pushing to GitHub.
