# Intelligent Employee Onboarding Assistant

A learning project to help new employees find answers to onboarding questions using company-provided documents and see which documents are available to the assistant.

## Project status

The Spring Boot backend is running and has two endpoints:

- `/api/health` confirms that the backend is running.
- `/api/documents` returns the names of the five approved sample documents.

The backend does not yet search document contents or answer employee questions. Source citations, unanswered-question handling, contact suggestions, Rasa integration, and the employee-facing interface are planned work.

## Current features

### Health endpoint

```text
GET /api/health
```

Example response:

```json
{
  "service": "onboarding-assistant",
  "status": "ok"
}
```

### Document list endpoint

```text
GET /api/documents
```

Example response:

```json
[
  "employee-handbook.md",
  "leave-attendance-policy.md",
  "onboarding-checklist.md",
  "support-and-expenses-guide.md",
  "team-directory.md"
]
```

This endpoint lists document filenames. It does not read or search their contents yet.

## Technology

- Java 25
- Spring Boot 4.2.1
- Maven
- Spring Web MVC

## Run the backend

You need a compatible JDK installed. Open a terminal in the repository’s top-level folder and run:

```powershell
cd onboarding-assistant
.\mvnw.cmd spring-boot:run
```

After the application starts, open either endpoint in your browser:

```text
http://localhost:8080/api/health
http://localhost:8080/api/documents
```

## Project structure

```text
Intelligent_Employee_Onboarding_Assistant/
├── Project-scope.md
├── Readme.md
├── question-test-cases.md
├── sample-data/
│   └── test-fixtures/
│       └── conflicts/
│           ├── onboarding-checklist-v1.md
│           └── onboarding-checklist-v2.md
└── onboarding-assistant/
    ├── pom.xml
    ├── mvnw
    ├── mvnw.cmd
    └── src/
        └── main/
            ├── java/
            │   └── com/cloudharbor/onboarding_assistant/
            │       ├── OnboardingAssistantApplication.java
            │       ├── health/
            │       │   └── HealthController.java
            │       └── documents/
            │           └── DocumentController.java
            └── resources/
                ├── application.properties
                └── company-documents/
                    ├── employee-handbook.md
                    ├── leave-attendance-policy.md
                    ├── onboarding-checklist.md
                    ├── support-and-expenses-guide.md
                    └── team-directory.md
```

The conflict fixture documents are test-only examples. They are not part of the active company document set.

## Planned work

- Read and search the approved onboarding document contents
- Answer employee questions using information found in those documents
- Show the source document for each answer
- Explain when the documents do not contain an answer
- Suggest the appropriate company contact when needed
- Add a local Rasa service to identify question intent
- Add a simple employee-facing interface

## Sample company documents

The company, policies, names, and contact details in the sample documents are fictional and for learning and demonstration. Replace them with approved company information before any real use.

## Learning project

This project is intended for learning Java, Spring Boot, Maven, and how to build an onboarding assistant that uses company documents.

Backend folder: onboarding-assistant