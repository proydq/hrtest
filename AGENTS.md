# Repository Guidelines

## Project Structure & Module Organization

```
repo-root/
├─ backend/              # Spring Boot services (controller/service/repo/domain/dto)
│  └─ src/main/resources/db/migration  # Flyway SQL (no physical FKs)
├─ frontend/             # Vue 3 + Vite + Element Plus + Pinia
│  └─ src/{api,views,components,store,router,utils}
├─ docs/                 # ER, flows, deployment, API
├─ scripts/              # lint, assemble, perf, seed
└─ agent.md              # HRMS agents plan (source of truth)
```

## Build, Test, and Development Commands

- Backend dev: `mvn -f backend spring-boot:run` (use `mvnw` if wrapper exists).
- Backend test: `mvn -f backend clean test` (JUnit 5). Coverage via Surefire/JaCoCo.
- Backend format: `mvn -f backend spotless:apply` (Checkstyle/Spotless, if configured).
- Frontend dev: `npm ci && npm run dev` (Vite on `http://localhost:5173`).
- Frontend test: `npm run test` (Vitest) and `npm run test:e2e` (Playwright/Cypress).
- Lint: `npm run lint` (ESLint) and `npm run format` (Prettier).

## Coding Style & Naming Conventions

- Java: 4‑space indent, `PascalCase` classes, `camelCase` fields/methods; packages `com.company.hrms.*`.
- TypeScript/Vue: 2‑space indent, `<script setup>` + Composition API; files `kebab-case.vue`.
- REST: nouns, plural, kebab‑case paths (e.g., `/api/v1/employees`). DTO/VO suffixes required.
- Errors: unified handler; return `ResponseEntity<T>` or paged `ResponsePageDataEntity<T>`.

## Testing Guidelines

- Frameworks: JUnit 5 (backend), Vitest + Playwright/Cypress (frontend), contract tests from OpenAPI.
- Coverage: backend line ≥ 70% (critical modules ≥ 85%).
- Naming: `*Test.java`, `*.spec.ts`. Place fixtures under `src/test/resources` and `frontend/tests/`.
- Performance: provide scripts for payroll calc and attendance rollups per agent.md.

## Commit & Pull Request Guidelines

- Commits: Conventional Commits (`feat:`, `fix:`, `docs:`, `refactor:`, `test:`). Scope by module (e.g., `feat(attendance): add rule editor`).
- PRs: clear description, linked issues, screenshots for UI, API/DB changes highlighted (include Flyway scripts), and update `CHANGELOG.md` when releasing.

## Security & Configuration Tips

- Envs: `application-*.yml` and `.env.*` per `dev/test/stage/prod`; never commit secrets.
- AuthZ: JWT + RBAC; mask/export watermarks for sensitive data; full audit (create/update/approve/export).
