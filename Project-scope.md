# Intelligent Employee Onboarding Assistant

## Problem

When a new employee joins a company, they often have questions about onboarding tasks, company policies, and whom to contact. They may not know where to find reliable answers or which person can help.

This application lets employees ask questions in plain language. It searches approved company documents, gives a simple answer based on relevant passages, and shows the document sections used. If it cannot find a reliable answer, it directs the employee to an appropriate company contact when that contact is listed in the approved directory.

## Purpose

Help new employees find reliable information from company onboarding and policy documents. The assistant should save time while making it clear where each answer came from.

## Rasa NLU Service

Rasa runs locally as a separate Python service. It identifies the type of employee question, such as leave, onboarding, IT support, or expenses, and extracts useful details such as dates or work location. The Java backend calls Rasa over a local REST endpoint. Document retrieval and source-backed answer generation are handled by the Java application.

## Basic user flow

1. An employee signs in to the application.
2. The employee asks a question.
3. The application searches documents the employee is allowed to access.
4. It gives a plain-language answer and shows the document title and relevant section.
5. If it cannot answer reliably, it asks for missing details or recommends an appropriate contact.

## Sample use cases

### 1. Initial onboarding tasks

- **Question:** What should I complete during my first three days?
- **Possible sources:** Onboarding Checklist, Day-One Induction Guide, Welcome Kit, or Joining Instructions.
- **Expected answer:** Summarize the tasks listed in the relevant document and cite its title and section. For example, if the fictional checklist lists joining forms, account setup, and meeting the team, the answer may summarize those items.

### 2. Finding the right contact

- **Question:** Whom should I contact about my first-day schedule?
- **Possible sources:** Team Directory, Onboarding Guide, or Organizational Chart.
- **Expected answer:** Use the employee’s team or profile to find the listed manager, team lead, or onboarding coordinator. Show their name, role, and approved work contact details when available.

### 3. Leave policy

- **Question:** How many leave days can I take between these dates?
- **Possible source:** Leave and Attendance Policy.
- **Expected answer:** Check the policy’s rules and ask for any details needed to apply them, such as employee type, location, schedule, or leave category. Show the exact policy section used.
- **Important rule:** Do not hardcode leave amounts or guess. If the documents do not clearly answer the question, direct the employee to HR.

### 4. Company rules and guidelines

- **Question:** What company rules should I know?
- **Possible sources:** Employee Handbook or Code of Conduct.
- **Expected answer:** Summarize relevant rules that are actually stated in the documents, such as attendance, data security, respectful conduct, or safety. Cite the source sections.

### 5. Issue escalation and support

- **Question:** Whom should I contact if I have a problem?
- **Possible sources:** IT Helpdesk Guide, Admin Support Guide, Team Directory, or HR Contact Directory.
- **Expected answer:** Route the employee according to the issue. For example, an access problem should point to the IT helpdesk; a work assignment question should point to the manager or team lead. Show the contact’s role and approved work contact method.

## Answer and fallback rules

- Give a short answer based on the retrieved document passages.
- Show the document title and section, page, or heading used as evidence.
- Ask a follow-up question when important information is missing.
- If no suitable source is found, say that the answer could not be confirmed and suggest a relevant contact if one is listed.
- If documents conflict, explain that they disagree, show both sources, and refer the employee to HR or the appropriate owner.
- Show only documents and contact details the signed-in employee is permitted to access.

## Demo data

Use a fictional company, fictional policies, and fictional employee contacts. Label all sample data as fictional. Do not use real employee information or present invented policy values as real company rules.
