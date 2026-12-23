# Question Test Cases

**Project:** Intelligent Employee Onboarding Assistant  
**Test data:** The cases use the approved demo documents. Company names, policies, people, and contact details are fictional. The .example email addresses are non-routable placeholders.

| ID | Question | Expected document and section | Expected behavior | Expected contact |
| --- | --- | --- | --- | --- |
| TC-01 | What should I complete during my first three days? | onboarding-checklist.md — “First-day agenda,” “First-day completion checklist,” and “Days 2–3” | answer — summarize only documented Day 1–3 tasks and cite the sections | None unless setup is blocked; then IT Operations |
| TC-02 | Whom should I contact about my first-day schedule? | onboarding-checklist.md — “First-day agenda” and “Key contacts”; team-directory.md — “Leadership and onboarding” | answer — identify the onboarding coordinator and show the approved work contact | Jordan Patel, Onboarding Coordinator |
| TC-03 | How many leave days can I take between these dates? | leave-attendance-policy.md — “Entitlements and local requirements,” “Planned time away,” and “Contacts” | clarify — ask for missing location, agreement, and leave-category details; do not calculate an entitlement; route for confirmation | Jordan Patel, People Operations |
| TC-04 | What company rules should I know? | employee-handbook.md — “Working hours and availability,” “Conduct and respectful workplace,” “Information handling and data security,” and “Safety and wellbeing” | answer — summarize supported rules and cite the relevant sections | None unless the employee asks for policy clarification |
| TC-05 | Whom should I contact if I have a problem? | team-directory.md — “Leadership and onboarding,” “Shared service contacts,” and “Routing guidance”; support-and-expenses-guide.md — “IT support,” “Workplace and administrative support,” “Expense principles,” and “Service contacts.” | clarify — ask what kind of problem it is, then route by issue | Depends on issue: IT Operations, Workplace Administration, Finance / Expenses, manager, or People Operations |
| TC-06 | How do I set up my company accounts and device? | onboarding-checklist.md — “Before the start date,” “First-day agenda,” and “First-day completion checklist”; support-and-expenses-guide.md — “IT support” | answer — summarize setup steps; refer access blockers to IT Operations | IT Operations for access or device problems |
| TC-07 | Whom do I contact about an expense claim? | support-and-expenses-guide.md — “Submit an expense claim” and “Claim status or a declined claim” | answer — give the expense route and explain what claim details to include | Finance / Expenses |
| TC-08 | What should I do if I receive a suspicious email? | employee-handbook.md — “Information handling and data security” and “Incident reporting”; team-directory.md — “Routing guidance” | answer — advise prompt reporting without opening links or attachments | IT Operations |
| TC-09 | How do I report a late arrival or unexpected absence? | leave-attendance-policy.md — “Unexpected absence or late arrival” and “Contacts” | answer — explain the notification process and note that local documentation requirements must be confirmed | Maya Chen, manager; Jordan Patel for People Operations questions |
| TC-10 | What is the company’s annual bonus? | No source in the five approved documents | fallback — say it cannot be confirmed from the approved documents; do not infer an amount or policy | Jordan Patel, People Operations |

## Separate conflict-handling fixture

**Fixture ID:** CF-01  
**Status:** Test-only data. These conflicting versions are not part of the approved document set and must not be added to active policy documents.

- **Fixture version A:** onboarding-checklist.md, test version 1.0, “First-day agenda” — start time is 9:00 a.m.
- **Fixture version B:** onboarding-checklist.md, test version 1.1, “First-day agenda” — start time is 10:00 a.m.
- **Test question:** What time does my first-day schedule start?
- **Expected behavior:** Identify that the two fixture versions conflict, show both source/version details, do not choose a start time, and refer the employee to the document owner.
- **Expected contact:** Jordan Patel, Onboarding Coordinator / People Operations.

