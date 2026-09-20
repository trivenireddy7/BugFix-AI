# BugFix AI

BugFix AI is a developer dashboard for submitting stack traces and receiving a root-cause explanation, suggested fix, code sample, and documentation reference.

## Run locally

Prerequisites: Java 17+, Node 20+, and optionally MySQL 8. Maven is supplied through the included Maven Wrapper.

1. Copy `.env.example` values into your environment. The backend defaults to an in-memory H2 database, so it starts with no setup. To use MySQL, create `bugfix_ai`, set `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, and `DB_DRIVER=com.mysql.cj.jdbc.Driver`.
2. In `backend`, run `./mvnw spring-boot:run` on macOS/Linux or `./mvnw.cmd spring-boot:run` on Windows.
3. In `frontend`, run `npm install` then `npm run dev`.
4. Open `http://localhost:5173` and choose **Continue with GitHub**. It provisions a local demo profile when credentials are absent.

## GitHub OAuth

Create a GitHub OAuth App with callback URL `http://localhost:8080/login/oauth2/code/github`, then set `GITHUB_CLIENT_ID` and `GITHUB_CLIENT_SECRET`. The server is wired for Spring Security OAuth at `/oauth2/authorization/github`; connect that URL to the login action for a production deployment.

## AI integration

`AiAnalysisService` calls an OpenAI-compatible Chat Completions endpoint when `OPENAI_API_KEY` is set; use `AI_BASE_URL` for a compatible provider. It otherwise uses a deterministic local analyzer, keeping the project demonstrable without a paid key. The API key never reaches the Vite client.

## API

`POST /api/auth/demo` provisions a sample profile. Analysis APIs use `X-User-Id` in local demo mode: `POST /api/analyses`, `GET /api/analyses`, `GET /api/analyses/{id}`, and `DELETE /api/analyses/{id}`. Uploads accept title, errorText, and/or file; valid extensions are txt, log, java, js, py, json, zip, at 5 MB maximum.

For production, replace the demo header identity bridge with a principal-based lookup and make `/api/analyses/**` authenticated in `SecurityConfig`.
