# Intelligent Employee Onboarding Assistant

## Problem

When a new employee joins a company, they often have questions about onboarding tasks, company policies, and whom to contact. They may not know where to find reliable answers or which person can help.

This application lets employees ask questions in plain language. It searches approved company documents, gives a simple answer based on relevant passages, and shows the document sections used. If it cannot find a reliable answer, it directs the employee to an appropriate company contact when that contact is listed in the approved directory.

## Purpose

Help new employees find reliable information from company onboarding and policy documents. The assistant should save time while making it clear where each answer came from.

## Rasa NLU Service

Rasa runs locally as a separate Python service. It identifies the type of employee question, such as leave, onboarding, IT support, or expenses, and extracts useful details such as dates or work location. The Java backend calls Rasa over a local REST endpoint. The Java backend handles document search, retrieves relevant passages, and produces the answer with its sources.

## Basic user flow

1. An employee signs in to the application.
2. The employee asks a question.
3. Rasa identifies the question type and extracts useful details.
4. The Java backend searches the approved documents the employee may access and retrieves relevant passages.
5. The Java backend prepares a plain-language answer grounded in those passages and shows the document title and relevant section.
6. If the evidence is incomplete or the documents conflict, the application asks for missing details or refers the employee to the documented contact or policy owner.

## Approved document set

The first version uses these five documents:

1. [onboarding-checklist.md](CloudHarbor_Employee_Documents/onboarding-checklist.md) — first-day setup, Days 2–3 tasks, and onboarding contacts.
2. [team-directory.md](CloudHarbor_Employee_Documents/team-directory.md) — managers, People Operations, and shared support routes.
3. [leave-attendance-policy.md](CloudHarbor_Employee_Documents/leave-attendance-policy.md) — leave request and attendance communication processes. It does not define leave entitlements.
4. [employee-handbook.md](CloudHarbor_Employee_Documents/employee-handbook.md) — working hours, conduct, information security, and safety.
5. [support-and-expenses-guide.md](CloudHarbor_Employee_Documents/support-and-expenses-guide.md) — IT, administrative, and expense support routes.

## Sample use cases

### 1. First three days

- **Question:** What should I complete during my first three days?
- **Sources:** onboarding-checklist.md — “First-day agenda,” “First-day completion checklist,” and “Days 2–3.”
- **Expected behavior:** Answer with the documented first-day and Days 2–3 activities. Do not add tasks that are absent from the checklist.

### 2. First-day schedule contact

- **Question:** Whom should I contact about my first-day schedule?
- **Sources:** onboarding-checklist.md — “First-day agenda” and “Key contacts”; team-directory.md — “Leadership and onboarding.”
- **Expected behavior:** Answer with the onboarding coordinator’s name, role, and approved work contact details.

### 3. Leave between dates

- **Question:** How many leave days can I take between these dates?
- **Sources:** leave-attendance-policy.md — “Entitlements and local requirements,” “Planned time away,” and “Contacts.”
- **Expected behavior:** Clarify the employee’s location, agreement, leave category, and other relevant context. The sample policy does not specify leave entitlements, so do not calculate or invent a number. Refer the employee to People Operations.

### 4. Company rules

- **Question:** What company rules should I know?
- **Sources:** employee-handbook.md — “Working hours and availability,” “Conduct and respectful workplace,” “Information handling and data security,” and “Safety and wellbeing.”
- **Expected behavior:** Answer with a short summary of the relevant documented rules and cite the supporting sections.

### 5. General problem routing

- **Question:** Whom should I contact if I have a problem?
- **Sources:** team-directory.md — “Leadership and onboarding,” “Shared service contacts,” and “Routing guidance”; support-and-expenses-guide.md — “IT support,” “Workplace and administrative support,” “Expense principles,” and “Service contacts.”
- **Expected behavior:** Clarify what kind of problem the employee has, then route it to the relevant documented contact. Do not send every issue to the same person.

### 6. Account and device setup

- **Question:** How do I set up my company accounts and device?
- **Sources:** onboarding-checklist.md — “Before the start date” and “First-day completion checklist,” including “Accounts, device, and access”; support-and-expenses-guide.md — “IT support.”
- **Expected behavior:** Answer with the setup steps in the checklist. If the employee is blocked or needs access help, refer them to IT Operations.

### 7. Expense claim

- **Question:** Whom do I contact about an expense claim?
- **Sources:** support-and-expenses-guide.md — “Submit an expense claim” and “Claim status or a declined claim.”
- **Expected behavior:** Answer with the Finance / Expenses contact and explain which claim details to include.

### 8. Suspicious email

- **Question:** What should I do if I receive a suspicious email?
- **Sources:** employee-handbook.md — “Information handling and data security” and “Incident reporting”; team-directory.md — “Routing guidance.”
- **Expected behavior:** Answer with the documented reporting steps and direct the employee to IT Operations. Do not tell the employee to open links or attachments to investigate.

### 9. Late arrival or unexpected absence

- **Question:** How do I report a late arrival or unexpected absence?
- **Sources:** leave-attendance-policy.md — “Unexpected absence or late arrival” and “Contacts.”
- **Expected behavior:** Answer with the notification process. Direct the employee to their manager first and People Operations for location-specific process questions.

### 10. Annual bonus

- **Question:** What is the company’s annual bonus?
- **Sources:** None of the five approved documents contains an annual bonus policy.
- **Expected behavior:** Use the fallback response: say the amount or policy cannot be confirmed from the approved documents and refer the employee to People Operations. Do not infer or invent a bonus.

## Answer and fallback rules

- Give a short answer based on retrieved document passages.
- Show each source’s exact filename and section heading; include its effective date when available.
- Ask a follow-up question when important information is missing.
- If no suitable source is found, say the answer could not be confirmed and suggest a relevant contact when one is listed.
- If current documents conflict, explain the conflict, show both sources, and refer the employee to the relevant document owner. Do not silently choose one version.
- Show only documents and contact details the signed-in employee may access.
- Rasa handles question classification and detail extraction. The Java backend handles document search, passage retrieval, and source-backed answer generation.

## Demo data

Use a fictional company, policies, and employee contacts. Mark sample data as fictional. Preserve the .example email addresses as non-routable placeholders. Do not use real employee information or present invented policy values as real company rules.

## Out of scope for the first version

- Access to real employee records or private company documents.
- Changing leave balances, submitting leave requests, or making HR decisions.
- Calculating a personal leave balance without the required employee and calendar data.
- Giving a confident answer when the documents do not support it.
- Showing personal contact details that are not in the approved directory.
- Letting Rasa retrieve documents or generate policy answers.

## First-version success checks

1. A demo employee can ask each of the ten questions in [question-test-cases.md](question-test-cases.md).
2. Supported answers identify the correct document and section.
3. Questions missing required policy context trigger a follow-up instead of a guess.
4. Unsupported questions use the documented fallback contact.
5. A separate conflict fixture verifies that conflicting versions are surfaced and escalated without changing active policy documents.
6. Demo company data, people, policies, and contact details are clearly identified as fictional.
