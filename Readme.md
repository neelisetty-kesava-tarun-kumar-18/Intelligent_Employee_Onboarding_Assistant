# Intelligent Employee Onboarding Assistant

A project to help new employees find answers to onboarding questions using company-provided documents and showing the sources used.

## Project status

This project is being built in small steps. The Spring Boot backend has been created, and its health endpoint is working.

The document search, source-based answers, Rasa integration, and employee contact suggestions are planned features. They are not implemented yet.

## Current feature

The backend provides a health endpoint:

```text
GET /api/health
```

A successful response looks like:

```json
{
  "service": "onboarding-assistant",
  "status": "ok"
}
```

## Technology

- Java 25
- Spring Boot 4.2.1
- Maven
- Spring Web MVC

## Run the backend

You need a compatible JDK installed. Open a terminal in the `backend` folder and run:

```powershell
.\mvnw.cmd spring-boot:run
```

When the application starts, open this URL in your browser:

```text
http://localhost:8080/api/health
```

You should receive a JSON response with the service name and `"status": "ok"`.

## Project structure

```text
onboarding-assistant/
  pom.xml
  src/
    main/
      java/
        com/
          cloudharbor/
            onboarding_assistant/
              OnboardingAssistantApplication.java
              health/
                HealthController.java
```

## Planned work

- Read approved onboarding documents
- Find relevant information for an employee's question
- Return an answer with its document source
- Explain when the documents do not contain an answer
- Suggest the appropriate company contact when needed
- Add a local Rasa service to identify question intent
- Add a simple employee-facing interface

## Sample company documents

The sample company documents are fictional and are for learning and demonstration. Replace them with approved documents before using this project in a real organization.

## Learning project

This project is intended for learning Java, Spring Boot, Maven, and the design of a document-grounded onboarding assistant.
