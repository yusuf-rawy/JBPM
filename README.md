# Purchase Request Approval - jBPM Project

This is a minimal, GitHub-ready jBPM/KIE project targeting:

- jBPM: 7.40.0.Final
- Java: 8
- Packaging: kjar
- External integrations: none

The goal is to make the project easy to import into **jBPM Business Central** using:

`Import Project -> Git repository URL`

## What the workflow does

Process ID:

`com.example.purchase.PurchaseRequestApproval`

Flow:

1. Start
2. Initialize Demo Data
3. Submit Purchase Request - User Task
4. Manager Review - User Task
5. Normalize Manager Decision - Script Task
6. Manager Decision - Exclusive Gateway
   - Rejected -> Set Rejected Status -> Notify Rejection -> Rejected End
   - Approved -> Amount Check
7. Amount Check - Exclusive Gateway
   - amount <= 5000 -> Set Approved Status -> Notify Approval -> Approved End
   - amount > 5000 -> Finance Review
8. Finance Review - User Task
9. Normalize Finance Decision - Script Task
10. Finance Decision - Exclusive Gateway
    - Approved -> Set Approved Status -> Notify Approval -> Approved End
    - Rejected -> Set Rejected Status -> Notify Rejection -> Rejected End

## Main process variables

- `purchaseRequest` : `com.example.purchase.PurchaseRequest`
- `managerApproved` : `java.lang.Boolean`
- `financeApproved` : `java.lang.Boolean`
- `amount` : `java.lang.Double`
- `status` : `java.lang.String`

## User task assignment

The BPMN currently assigns all user tasks to actor:

`admin`

This is intentional to make local testing easier. If your Business Central username is different, edit the ActorId values in the process designer after import, or replace `admin` in the BPMN file with your username.

## Files

```text
purchase-request-approval/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    └── main/
        ├── java/
        │   └── com/example/purchase/PurchaseRequest.java
        └── resources/
            ├── META-INF/kmodule.xml
            └── com/example/purchase/Purchase_Request_Approval.bpmn2
```

## How to upload to GitHub

From the extracted project folder:

```bash
git init
git add .
git commit -m "Initial jBPM purchase request workflow"
git branch -M main
git remote add origin YOUR_GITHUB_REPO_URL
git push -u origin main
```

Then in jBPM Business Central:

```text
Design -> Projects -> Import Project -> paste GitHub repo URL
```

Then:

```text
Build -> Deploy
```

## If Build fails

Do not change many things at once. First identify the layer:

1. Maven/POM error: dependency or plugin issue.
2. BPMN validation error: gateway condition, variable name, or task issue.
3. Script compilation error: Java code inside Script Task.
4. Runtime task visibility problem: ActorId does not match your Business Central user.

Send the first real error message, not just the final `Build failed` line.

## Notes

- No REST calls.
- No external database code.
- No email server.
- No custom Work Item Handler.
- No parallel gateway.

This keeps the project deliberately stable for first import/build/deploy testing.
