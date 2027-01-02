# Phase 02 Project — Library Management System

We'll build this project incrementally, following your official 16-stage roadmap. I'll act as your engineering mentor: you'll make the design decisions, explain your reasoning, and produce the deliverables. I'll review your work before we move to the next exercise.

Current stage: Stage 01 — Requirements\
Current exercise: Project Exercise 01 — Problem Definition\
Status: Not started

No Java code yet. For now, we're defining what the system must do, whom it serves, and which rules it must follow.

## Stage 01 preview — Requirements

The goal of this stage is to establish what the system should do before deciding how to implement it.

Project Exercise 01 — Problem Definition

Describe the problem, intended users, system goals, scope, constraints, and important business rules. We will finalize the late-fee policy here.

Deliverable: `docs/requirements/problem-definition.md`

Project Exercise 02 — Use Cases

Identify the interactions staff and members need to perform, including the normal flow and relevant alternative or invalid scenarios.

Deliverable: `docs/requirements/use-cases.md`

### Completion criteria

Before Stage 01 is complete, we'll have:

- A clear problem statement and project objective.
- Defined users and their responsibilities.
- Agreed features and explicit exclusions.
- Documented rules for availability, borrowing, returns, due dates, and late fees.
- A reviewed problem-definition document committed to Git.
- A use-case document completed and committed after Exercise 02.

We'll create the folders and files only as we need them, rather than building the entire proposed directory structure upfront.

## Exercise 01 — Part A: Define the problem

Before we write the document, let's make sure the requirements are precise. Here is our working definition based on your project brief.

## Working problem definition

The library needs a reliable way to manage its books and other library items, maintain member records, and track borrowing and return transactions. Manual or disconnected records can make it difficult to determine an item's current availability, identify overdue items, calculate late fees, and review borrowing history.

The proposed Library Management System will centralize these records so library staff can manage library operations and members can find items, check availability, and monitor their own borrowing obligations.

This is our starting draft, not the final document. We still need to agree on the business rules.

### Part B: Decide the late-fee policy

I recommend starting with a simple, predictable rule for our first version.

### Proposed rule: Fixed daily late fee

Suggested starting policy — awaiting your approval

# ₱5 per day

- No late fee if the item is returned on or before its due date.
- The first overdue day is the day after the due date.
- Each overdue calendar day incurs ₱5 per item.
- For returned items, calculate the fee using the actual return date.
- For items still borrowed, calculate the current outstanding fee using today's date.
- No borrowing fee, grace period, or fee cap in the initial version.

For example, if an item is due on October 20 and returned on October 23, the overdue days are October 21, 22, and 23. The late fee is \\(3 \times ₱5 = ₱15\\).

One important design distinction: the late fee belongs to the borrowing transaction, while the item's current availability belongs to the item itself. Returning an item updates its current status, but it must not erase the transaction's borrowing and return history.

### Your first design decision

Do you want to adopt the proposed ₱5 per calendar day, starting the day after the due date, with no grace period or cap, or would you prefer a different policy?

Once we settle this rule, we'll review the remaining requirements together, finalize `problem-definition.md`, and prepare its Git commit using your existing `commit-guide.md` conventions. We won't move to Exercise 02 until Exercise 01 is reviewed and complete.

Great. We'll adopt the simple fixed daily late-fee rule for the first version of the Library Management System.

## Decision recorded — Late-fee policy

Approved business rule

# ₱5 per overdue calendar day

- Start: The calendar day after the due date.
- End: The actual return date for returned items; today for items still borrowed.
- Grace period: None.
- Fee cap: None.
- Borrowing fee: None; only late fees apply.

For example, an item due on October 20 and returned on October 23 incurs a ₱15 late fee. An item returned on its due date incurs ₱0.

This gives us a simple rule to implement and test later. We'll also preserve the original due date and actual return date in each borrowing transaction so the historical fee can be reviewed.

## Exercise 01 — Part C: Confirm the borrowing rules

The late-fee rule is settled. Next, we need to decide how borrowing works so the problem definition describes a consistent system.

Design question 2: How long should a member be allowed to borrow an item?

I suggest 14 calendar days for the initial version. For example, an item borrowed on October 1 would be due on October 15.

1\. Standard borrowing period

7 calendar days

14 calendar days (recommended for our first version)

30 calendar days

Another period — I'll specify it

2\. Should members be allowed to renew borrowed items?

No renewals for now — keep the rules simple

Yes, allow renewals

Confirm borrowing rules

We'll use your decisions to finalize the requirements, then review the complete `problem-definition.md` and its commit before beginning Exercise 02 — Use Cases.

## Stage 01 — Exercise 01: Requirements review

Your borrowing rules are now agreed upon. We'll keep the first version intentionally simple, so you can focus on applying the Phase 02 OOP concepts rather than managing complicated library policies.

### Decisions confirmed so far

Borrowing period

14 calendar days per borrowing transaction.

Renewals

Not allowed in the initial version.

Late fee

₱5 per overdue calendar day, starting the day after the due date. No grace period or fee cap.

Transaction history

Preserve the member, item, borrowing date, due date, and actual return date. Returning an item must not erase its borrowing record.

One detail we'll document explicitly: a borrowing transaction's due date is fixed when the item is borrowed. Because renewals are not allowed, the initial version won't change that date through a renewal operation.

## Part C — Decide what can be borrowed

Next, we need to define which library items members can borrow. This affects how we design `Book`, `Magazine`, and eventually the borrowing transaction.

My recommendation for the initial version is:

- Books and magazines can both be borrowed.
- Each physical library item can have only one active borrowing transaction at a time.
- An item can be borrowed again after it has been returned.
- An overdue item remains borrowed until it is actually returned. Overdue is a condition of the borrowing transaction, not a separate physical-item status.

For example, if a book is due on October 20 but is still with a member on October 23, the book is borrowed and overdue, not available. Its late fee is ₱15 as of October 23.

Your next design decision: Should both books and magazines be borrowable under the same 14-day period and ₱5 daily late-fee rule, or should magazines have different borrowing rules?

I'd recommend using the same rules for both in the first version to keep the design manageable. We will remain in Exercise 01 until the requirements are settled and documented.

Good. We'll apply the same borrowing rules to books and magazines in the initial version. That keeps the business rules consistent while still letting us practice inheritance and polymorphism later.

## Exercise 01 — Part D: Item and borrowing rules

The following decisions are now confirmed:

| Rule                   | Decision                                                                               |
| ---------------------- | -------------------------------------------------------------------------------------- |
| Borrowable items       | Books and magazines                                                                    |
| Loan period            | 14 calendar days                                                                       |
| Late fee               | ₱5 per overdue calendar day                                                            |
| Renewals               | Not allowed                                                                            |
| Simultaneous borrowing | One active transaction per physical item                                               |
| Re-borrowing           | Allowed after the item is returned                                                     |
| Overdue items          | Remain borrowed until actually returned                                                |
| Fee calculation        | Based on the transaction's due date and return date, or today's date if still borrowed |

Important distinction: “Overdue” is not the same as “returned late.” An item can be overdue while still borrowed. Once returned, its transaction retains the dates needed to calculate the final late fee.

## Part E — Define borrowing limits

We have one rule about each item: it can have only one active borrowing transaction at a time. But we haven't decided how many different items one member can borrow simultaneously.

Consider this example: a member borrows one book on Monday and wants to borrow two magazines on Tuesday. Should the system allow it?

My recommendation is to allow members to borrow multiple items, with no maximum borrowing limit in the initial version. This avoids introducing extra rules before we need them.

Which borrowing policy should we use?

No maximum per member in the initial version (recommended)

Maximum of 3 active items per member

Maximum of 5 active items per member

I'll define another limit

Confirm borrowing limit

After this, we'll review member registration and record management, item search and availability, overdue tracking, and what staff and members are allowed to view. Then we'll consolidate the decisions into the problem-definition document for your review and Git commit—without moving to Exercise 02 yet.

## Stage 01 — Exercise 01: Requirements review continues

Confirmed. Members can borrow multiple items, with no maximum number of active borrowings per member in the initial version. Each individual physical item can still have only one active borrowing transaction at a time.

Let's keep reviewing the requirements before drafting the final problem definition.

### Part F — Registration and record management

My recommendation is to keep registration and record management straightforward.

- Members: Staff can register members and update their basic information.
- Library items: Staff can add books and magazines and update their catalog information.
- Unique identification: Each member and each physical library item needs a unique identifier so records cannot be confused when titles or names are similar.
- Historical records: Staff can review past borrowing transactions, including returned items and their final late fees.
- Current records: Staff can see which items are available, borrowed, or overdue, without confusing an item's current status with its borrowing history.

A key design point: two physical copies of the same book title should be treated as two separately identifiable items if the library owns both. That lets the system track each copy's availability and borrowing history accurately.

### Part G — What happens when a record is no longer active?

We need one more rule to protect record accuracy.

Suppose a member leaves the library, or a book is damaged and removed from circulation. If we permanently delete the record, we could lose information needed to understand historical borrowing transactions.

I recommend the following approach:

- Staff can mark a member as inactive instead of permanently deleting the member's record.
- Staff can mark a library item as retired when it is no longer available for borrowing.
- Inactive members cannot start new borrowing transactions.
- Retired items cannot be borrowed again.
- Existing and historical transactions remain available for review.

This introduces a useful distinction between a record's existence and whether it can participate in new transactions.

Your decision: Should we use this deactivate/retire approach to preserve historical records, rather than allowing staff to permanently delete members and items that have borrowing history?

Confirmed. We'll use the deactivate/retire approach to protect historical borrowing records.

## Exercise 01 — Part G decision

- Members: Staff can mark a member inactive. Inactive members cannot borrow new items, but their records and borrowing history remain available.
- Library items: Staff can retire an item. Retired items cannot be borrowed again, but their records and transaction history remain available.
- Record integrity: Deactivating a member or retiring an item does not erase past borrowing transactions.

One important boundary for the initial version: we should prevent a member from becoming inactive or an item from being retired while it still has an active borrowing transaction. Staff must resolve the outstanding borrowing first. This keeps the system's records consistent and avoids creating transactions that cannot be properly completed.

## Part H — Search, visibility, and overdue information

Let's establish what staff and members can see. My recommendation is to keep their permissions separate.

### Library staff

- Search the catalog by title and identify each item's type.
- View current item availability and overdue borrowings.
- Register and manage members and catalog items.
- Record borrowing and return transactions.
- Review transaction history and late fees.

### Library members

- Search by title and identify whether an item is a book or magazine.
- Check whether an item is available.
- View their own borrowed items, due dates, and days remaining.
- View their own applicable late fees.
- They cannot change catalog records or borrowing transactions.

For due-date information, let's use these rules:

- Before the due date, show how many calendar days remain.
- On the due date, show that the item is due today.
- After the due date, show how many days overdue it is.
- After the item is returned, show its return date and final late fee instead of treating it as a current borrowing.

Design question: Do you agree with these visibility and due-date rules? If so, we'll review the remaining scope and constraints, then consolidate everything into the proposed `problem-definition.md` for your review. We will stay in Exercise 01 until you approve the document and its commit.

Excellent. The visibility rules and due-date behavior are now confirmed for the initial version.

## Exercise 01 — Part H decision

Members can see their own borrowing information and late fees, while staff can review borrowing records across the library. Members cannot modify catalog records or transactions.

Due-date information will be presented according to the transaction's current state:

- Not yet due: Display calendar days remaining.
- Due today: Display “Due today.”
- Overdue: Display calendar days overdue and the current late fee.
- Returned: Display the actual return date and final late fee.

We'll calculate the number of days using calendar dates, not elapsed hours. This makes the policy consistent even if an item is borrowed or returned at different times of day.

## Part I — Final scope and constraints

Before I assemble the problem-definition document, let's settle the last few project boundaries.

My recommendations for the initial version are:

| Area             | Proposed scope                                                                                    |
| ---------------- | ------------------------------------------------------------------------------------------------- |
| User interaction | Console-based Java application                                                                    |
| Storage          | In-memory records while the application runs; no database or file persistence yet                 |
| Authentication   | No login system in the initial version; staff and member actions will be separated conceptually   |
| Search           | Search catalog items by title; display item type and availability                                 |
| Item types       | Books and magazines                                                                               |
| Borrowing        | Record borrowing and return dates; 14-calendar-day loan period; no renewals                       |
| Late fees        | ₱5 per overdue calendar day, no grace period or cap                                               |
| Exclusions       | Online reservations, payments, notifications, multiple library branches, and database integration |

Using in-memory records means data will be lost when the application closes. That's acceptable for a first learning project, but we'll explicitly document it as a limitation rather than implying that records are permanently stored.

### Confirm the final scope

1\. Application interface

Console-based Java application (recommended)

Desktop graphical interface

Web application

2\. Data storage

In-memory only; data resets when the application closes (recommended)

Save records to files so they survive restarts

Use a database

3\. User authentication

No login system yet; keep staff and member permissions distinct in the design (recommended)

Implement login and separate access permissions

Confirm scope and prepare draft

Once you've confirmed these choices, I'll consolidate our agreed decisions into the complete `problem-definition.md` draft for your review. We'll check it against the requirements we've established, revise anything necessary, and then prepare the Git commit using your `commit-guide.md` conventions. We will not begin Exercise 02 until this deliverable is approved and committed.

I'll consolidate the decisions into a reviewable `problem-definition.md` draft. This is the document content for your repository—not a claim that I've created or saved a file on your computer.

The draft will capture the system's purpose, users, scope, business rules, record-integrity constraints, and limitations. We'll review it before considering Exercise 01 complete.

# Library Management System — Problem Definition

**Phase:** 02 — Object-Oriented Programming\
**Project:** Library Management System\
**Exercise:** Stage 01, Project Exercise 01 — Problem Definition\
**Status:** Draft for review

## 1. Problem Statement

Libraries need an organized and reliable way to maintain catalog records, manage members, and track borrowing and return transactions. Without consistent records, library staff may have difficulty determining item availability, identifying overdue borrowings, calculating late fees, and reviewing transaction history.

The Library Management System will provide a centralized, console-based Java application for managing library items, member records, and borrowing transactions. It will also allow members to search the catalog, check item availability, and review their own borrowing obligations.

The system will prioritize accurate records, clear business rules, and maintainable object-oriented design.

## 2. Project Objectives

The project aims to:

1. Maintain accurate records of library items and registered members.
2. Allow staff to manage books, magazines, and member records.
3. Record borrowing and return transactions with the required dates and relationships.
4. Track item availability and identify overdue borrowings.
5. Calculate late fees consistently according to the defined policy.
6. Allow members to search for items and review their own borrowing information.
7. Preserve historical transaction records when members become inactive or items are retired.
8. Apply object-oriented programming principles, including encapsulation, inheritance, polymorphism, abstraction, and interfaces.

## 3. Intended Users

### 3.1 Library Staff

Library staff are responsible for managing library operations. They should be able to:

- Add and update books and magazines.
- Register members and update member information.
- Mark members as inactive when necessary.
- Retire library items that are no longer available for circulation.
- Search the catalog and review item availability.
- Record borrowing and return transactions.
- Identify overdue items and review applicable late fees.
- Review current and historical borrowing transactions.

### 3.2 Library Members

Library members should be able to:

- Search for library items by title.
- Identify an item's type, such as a book or magazine.
- Check whether an item is available for borrowing.
- View their own currently borrowed items and due dates.
- See the number of calendar days remaining before an item is due.
- Identify overdue items and the number of days they are overdue.
- View applicable late fees for their own borrowing transactions.

Members must not modify catalog records, member records, or borrowing transactions.

## 4. Project Scope

### 4.1 Included Features

The initial version will support:

- Catalog management for books and magazines.
- Member registration and record management.
- Unique identification of members and physical library items.
- Catalog search by title.
- Item availability tracking.
- Borrowing and return transaction recording.
- Due-date calculation.
- Overdue identification.
- Late-fee calculation.
- Current borrowing information and historical transaction review.
- Member deactivation and item retirement while preserving historical records.
- Conceptual separation of staff and member permissions.

### 4.2 Excluded Features

The following are outside the scope of the initial version:

- Database integration.
- Persistent file storage.
- User login and authentication.
- Online reservations.
- Online payments or late-fee payment processing.
- Notifications and reminders.
- Multiple library branches.
- Borrowing renewals.
- Different borrowing periods or late-fee rules for different item types.
- A maximum number of simultaneously borrowed items per member.

These features may be considered in future versions if the project requirements expand.

## 5. Functional Requirements

### 5.1 Catalog Management

The system must allow staff to add and update books and magazines.

Each physical library item must have a unique identifier. Multiple physical copies of the same title must be represented as separate items so that each copy can have its own availability and borrowing history.

The system must support searching for items by title and displaying their type and current availability.

### 5.2 Member Management

The system must allow staff to register members and update their basic information.

Each member must have a unique identifier.

Staff must be able to mark a member as inactive. Inactive members cannot start new borrowing transactions, but their records and historical transactions must remain available for review.

### 5.3 Borrowing and Returns

The system must record each borrowing transaction with the following information:

- The member who borrowed the item.
- The physical library item borrowed.
- The borrowing date.
- The due date.
- The actual return date, once the item is returned.

Books and magazines will follow the same borrowing rules.

Each physical item can have only one active borrowing transaction at a time. An item may be borrowed again after it has been returned.

Members may borrow multiple items simultaneously, with no maximum borrowing limit in the initial version.

The system must preserve historical transactions after an item is returned. Returning an item must not erase its previous borrowing record.

### 5.4 Availability and Overdue Tracking

The system must distinguish an item's current availability from the status of its borrowing transactions.

An item may be:

- **Available:** Eligible to be borrowed, provided the relevant rules are satisfied.
- **Borrowed:** Currently associated with an active borrowing transaction.
- **Retired:** No longer available for borrowing.

An active borrowing transaction may be overdue while the item remains borrowed. Overdue status must not be treated as proof that the item has been returned.

Staff must be able to review overdue borrowings. Members must be able to view the overdue information associated with their own transactions.

### 5.5 Due-Date Information

The system must display due-date information based on calendar dates:

- Before the due date, show the number of calendar days remaining.
- On the due date, indicate that the item is due today.
- After the due date, show the number of calendar days overdue.
- After return, retain the actual return date and final late fee for historical review.

### 5.6 Late-Fee Calculation

The system must calculate late fees according to the business rules in Section 6.

Staff must be able to review applicable late fees for borrowing transactions. Members must be able to view the fees associated with their own transactions.

The initial version will calculate and display fees; it will not process payments.

## 6. Business Rules

### 6.1 Borrowing Period

1. The standard borrowing period is 14 calendar days.
2. The due date is calculated by adding 14 calendar days to the borrowing date.
3. Renewals are not allowed in the initial version.
4. Books and magazines follow the same borrowing period.

### 6.2 Late-Fee Policy

1. The late fee is **₱5 per overdue calendar day per item**.
2. No late fee applies when an item is returned on or before its due date.
3. The first overdue day is the calendar day after the due date.
4. For a returned item, the final late fee is based on the actual return date.
5. For an item that remains borrowed, the current outstanding late fee is calculated through the current calendar date.
6. There is no grace period and no maximum fee cap.
7. No separate borrowing fee applies.

**Example:** If an item is due on October 20 and returned on October 23, it is three calendar days overdue. The late fee is 3 × ₱5 = ₱15.

### 6.3 Item Availability

1. A physical item can have only one active borrowing transaction at a time.
2. An item remains borrowed until its return is recorded.
3. An overdue item is still considered borrowed.
4. A returned item may become available for another borrowing transaction unless it has been retired.
5. Retired items cannot be borrowed again.
6. Each physical copy must be tracked separately.

### 6.4 Member Borrowing Limits

1. Members may borrow multiple items simultaneously.
2. No maximum number of active borrowings per member is enforced in the initial version.
3. Inactive members cannot start new borrowing transactions.

### 6.5 Record Preservation

1. Each member and physical library item must have a unique identifier.
2. Historical borrowing transactions must remain available after an item is returned.
3. Members with borrowing history must be marked inactive rather than permanently deleted.
4. Items with borrowing history must be retired rather than permanently deleted.
5. A member cannot be marked inactive while they have an active borrowing transaction.
6. An item cannot be retired while it has an active borrowing transaction.
7. Outstanding borrowing transactions must be resolved before deactivation or retirement.
8. Transaction history must retain the member, item, borrowing date, due date, and actual return date when applicable.

## 7. Data and Record Accuracy

The system must maintain a clear distinction between current item information and historical borrowing information.

An item's current availability reflects whether it can be borrowed now. A borrowing transaction records a particular borrowing event and its dates, including the actual return date when applicable.

Returning an item updates its current borrowing state but does not erase the transaction. Historical records must remain reviewable even when the associated member is inactive or the item is retired.

Late fees must be derived consistently from the transaction's due date and applicable end date.

## 8. Technical Constraints

1. The application will be developed in Java.
2. The user interface will be console-based.
3. Records will be stored in memory only.
4. Records will be lost when the application closes.
5. No database or persistent file storage will be implemented in the initial version.
6. No authentication system will be implemented initially.
7. Staff and member permissions will be separated conceptually in the design.
8. The project will be developed incrementally, following the official Phase 02 Object-Oriented Programming roadmap.

## 9. Assumptions and Limitations

- The initial system is intended as a learning project, not a production-ready library platform.
- Library staff are assumed to perform authorized administrative actions.
- Member and staff permissions are design concepts rather than security-enforced accounts in the initial version.
- The system uses calendar dates for loan periods, overdue days, and late fees.
- No renewals, borrowing limits per member, or fee caps will be enforced.
- In-memory storage means records will not survive application restarts.
- Only books and magazines are supported in the initial version.

## 10. Expected Outcome

The completed project should demonstrate a working console-based Library Management System that can maintain library catalog and member records, record borrowing and returns, determine availability and overdue status, calculate late fees, and preserve transaction history while the application is running.

The project should also demonstrate the practical application of object-oriented design principles through clearly defined class responsibilities, appropriate relationships, and maintainable code.

---

**End of draft — Stage 01, Project Exercise 01: Problem Definition**

## Your review checklist

Before we finalize this document, please check these three details in particular:

1. Due-date calculation: Borrowing date plus 14 calendar days. For example, borrowing on October 1 means the due date is October 15.
2. Deactivation and retirement: Neither is allowed while the member or item has an active borrowing transaction.
3. Storage limitation: All records are lost when the application closes; persistent storage is outside the initial scope.

If the draft looks correct, tell me that you approve it, or point out anything you'd like to change. After approval, we'll inspect `commit-guide.md` for your exact commit conventions, then prepare the Exercise 01 Git commit. We will not begin Exercise 02 yet.

Great. We'll treat the `problem-definition.md` draft as approved, with the agreed borrowing period, late-fee policy, item rules, record-preservation requirements, and technical constraints.

Our next step is to finalize the deliverable in your repository and prepare its commit. I'll keep us on Stage 01 — Exercise 01; we won't begin Use Cases yet.

## Finalization checklist

- Define the problem and project objectives.
- Identify staff and member responsibilities.
- Agree on the 14-day borrowing period and ₱5 daily late fee.
- Define availability, overdue status, and transaction history.
- Agree on deactivation and retirement rules.
- Confirm console interface, in-memory storage, and no login initially.
- Review and approve the problem-definition draft.
- Save the approved document in the repository.
- Review the changes and commit them.
- Verify Git status and commit history.

## Git workflow — Save and commit Exercise 01

From your repository root:

`C:\Users\ejlqr\Desktop\engineering-apprenticeship`

### 1. Create the file

Create the directory and open the new Markdown file in Git Bash:

```
cd ~/Desktop/engineering-apprenticeship

mkdir -p projects/phase-02-object-oriented-programming/library-management-system/docs/requirements

code projects/phase-02-object-oriented-programming/library-management-system/docs/requirements/problem-definition.md
```

Paste the approved draft into the file and save it with `Ctrl + S`.

### 2. Review your changes

```
git status
git diff --check
git diff -- projects/phase-02-object-oriented-programming/library-management-system/docs/requirements/problem-definition.md
```

Because this is a new, untracked file, `git diff` won't show its contents until you stage it. That's normal.

### 3. Stage and commit

Once you've reviewed the saved file, use this commit message, following your documentation commit convention:

```
git add projects/phase-02-object-oriented-programming/library-management-system/docs/requirements/problem-definition.md

git diff --cached --check

git diff --cached

git commit -m "docs(02-library-management-system): add problem definition"
```

### 4. Verify the commit

```
git status
git log -1 --oneline
```

Ideally, `git status` should show a clean working tree, and the latest commit should display your problem-definition commit.

I haven't executed these commands or modified your local repository. Once you've completed the steps, share the terminal output if you'd like me to review it.

Stage 01 progress: Exercise 01's requirements are approved. We'll mark it complete once the document is saved and the commit is verified. We will not start Exercise 02 until that is done.

# Stage 01 — Requirements

## Exercise 02: Use Cases

We'll continue the Library Management System project using the requirements we already established in Exercise 01.

Our goal: identify what each type of user needs to do with the system, without designing Java classes or writing code yet.

### Roadmap preview

Exercise 01 — Problem Definition

Approved and pushed to `origin/main`

Exercise 02 — Use Cases

Current exercise: identify actors and their goals

Next: Domain Modeling

We'll move forward only after Exercise 02 is reviewed and completed.

## Lesson 1: What is a use case?

A use case describes a goal a user wants to accomplish by interacting with a system.

For example:

- Actor: Staff member
- Goal: Register a new library member
- Use case: Register Member

An actor is a person or external role interacting with the system. A use case describes the goal, not the internal code that implements it.

## Your first task: Identify the actors and use cases

From our approved problem definition, we have two actors:

- Staff — manages library records and borrowing transactions.
- Member — searches the catalog and checks their own borrowing information.

Here are two examples to help you distinguish goals from implementation details:

| Actor  | Goal / use case               |
| ------ | ----------------------------- |
| Staff  | Register a new member         |
| Member | View currently borrowed items |

Notice that “create a `Member` object” is not a use case. That's an implementation detail we'll consider later when we design the Java classes.

### Exercise 02A — Your turn

Without worrying about perfect wording, identify three additional use cases for Staff and three for Members.

Use this template in your reply:

Staff

1. ...
2. ...
3. ...

Member

1. ...
2. ...
3. ...

Use only features included in Exercise 01. I'll review your six answers, explain any corrections, and help you build the complete use-case list before we create `docs/requirements/use-cases.md`.

Remember: you're designing the system, not coding it yet.\

Good start! You're thinking about what each user needs to accomplish. Let's review your answers as your mentor, then refine them using the requirements we approved in Exercise 01.

## Exercise 02A — Review

### Staff

1\. Create new item in the library

Correct. Let's make it more specific: Add Library Item. Staff can add books and magazines.

2\. Manage items

This is valid but too broad for a clear use-case list. Based on our requirements, it could mean:

- Update item details
- Search the catalog and check availability
- Retire a library item

3\. Manage schedules/fee

We haven't defined a scheduling feature. Fees are in scope, though. Consider two separate goals:

- Record a borrowing or return
- Review overdue borrowings and late fees

### Member

1\. Borrow book

Borrowing is a valid goal, but in our current design, staff record borrowing and returns. Members can search the catalog and view their borrowing information. We haven't given members permission to borrow items directly through the system.

2\. Create user

Member registration is a staff responsibility. Members cannot create their own accounts, and the initial system has no login or authentication.

3\. Pay fees

Payment processing is explicitly excluded from the initial project. Members can view their late fees, but they cannot pay through the system.

## Lesson: A use case must match the system's scope

The important distinction is between what a person might do in a real library and what this particular software will support.

For example, a member may physically borrow a book from the library, but in our current requirements, the software records that transaction through the staff workflow. We should not add a member-facing borrowing feature unless we deliberately revise the requirements.

## Exercise 02B — Refine your member use cases

Let's practice making the member goals specific. Choose three use cases that belong to the Member actor and fit our approved requirements.

Member use case 1Choose a use case

Member use case 2Choose a use case

Member use case 3Choose a use case

Submit answers

Choose the three that best match the approved requirements. After reviewing those, we'll do the same for Staff and build the use-case document together.

Good work on Exercise 02B! You correctly identified two member use cases. Let's review the third against our approved project scope.

## Exercise 02B — Review

1\. Search the library catalog

Correct

Members can search by title and see the item type and availability.

2\. View currently borrowed items

Correct

Members can view their borrowed items and relevant due-date information.

3\. Process a fee payment

Out of scope

Payment processing is excluded from the initial version. Members can view their late fees, but the system won't accept or process payments.

### Your next step

Replace use case 3 with Check due dates and overdue fees.

This is a valid member goal because members should be able to see:

- Days remaining until an item's due date.
- Whether an item is overdue and how many days late it is.
- The current late fee, or the final fee after the item is returned.

One important distinction: calculating and displaying a fee is not the same as processing a payment.

Exercise 02B status: 2 of 3 confirmed. Once you confirm the replacement, we'll move on to the Staff use cases.

Excellent! All three Member use cases are now correct and match our approved requirements.

## Exercise 02B — Passed

Member use cases · 3 of 3 confirmed

UC-M01: Search Library Catalog

Search by title and see item type and availability.

UC-M02: View Currently Borrowed Items

See the member's active borrowings and their details.

UC-M03: Check Due Dates and Overdue Fees

See days remaining, overdue days, and applicable late fees.

## Exercise 02C — Staff use cases

Now let's refine the Staff side. Staff have broader responsibilities because they manage library records and borrowing transactions.

Select five use cases that fit our approved requirements.

Staff use case 1Choose a use case

Staff use case 2Choose a use case

Staff use case 3Choose a use case

Staff use case 4Choose a use case

Staff use case 5Choose a use case

Submit Staff use cases

Mentor tip: Choose goals that the system supports, not features that sound useful but were excluded from the initial scope. I'll review your choices and explain any mistakes before we draft `use-cases.md`.

Good effort! You selected three valid Staff use cases, and two that we need to correct based on the approved requirements. Let's review them.

## Exercise 02C — Staff use cases review

1\. Add library items

Correct

Staff can add books and magazines to the catalog.

2\. Update library item details

Correct

Staff can update existing item records.

3\. Register and update members

Correct

Staff can register members and update their records.

4\. Process online fee payments

Out of scope

Our initial system calculates and displays late fees, but payment processing is excluded.

5\. Create member login accounts

Out of scope

Login and authentication are excluded from this version.

You have 3 of 5 correct. The two incorrect choices are useful examples of why we must follow the requirements rather than add features just because a real library might use them.

## Exercise 02C — Revision

Replace use cases 4 and 5 with two supported Staff goals.

Replacement for use case 4Retire library items

Replacement for use case 5Mark members inactive

Submit revisions

After these are confirmed, we'll consolidate the complete use-case list, review any remaining Staff responsibilities, and prepare the requirements document together. We won't move to domain modeling until this exercise is complete.

Good revision! All five use cases are valid and within the approved project scope. ✅

However, we still need to account for two important Staff responsibilities: recording borrowing and returns, and reviewing overdue borrowings and late fees. We'll include those in the full list rather than leave them out.

## Exercise 02C — Passed

## Staff use cases confirmed

Add library items

Update library item details

Register and update members

Retire library items

Mark members inactive

## Exercise 02D — Consolidate the use-case list

Before creating `docs/requirements/use-cases.md`, let's make sure our list covers the entire system.

Here is the proposed consolidated list based on Exercise 01 and your approved answers.

### Staff

| ID     | Use case                                |
| ------ | --------------------------------------- |
| UC-S01 | Add library items                       |
| UC-S02 | Update library item details             |
| UC-S03 | Register and update members             |
| UC-S04 | Retire library items                    |
| UC-S05 | Mark members inactive                   |
| UC-S06 | Record borrowing and returns            |
| UC-S07 | Review overdue borrowings and late fees |
| UC-S08 | Search catalog and check availability   |

### Member

| ID     | Use case                         |
| ------ | -------------------------------- |
| UC-M01 | Search library catalog           |
| UC-M02 | View currently borrowed items    |
| UC-M03 | Check due dates and overdue fees |

### Your design-review task

One important detail: our requirements say that staff cannot mark a member inactive or retire an item while it has an active borrowing transaction. The transaction must be resolved first.

Do you agree that this consolidated list covers the main goals for both actors, or do you think any use case is missing or needs changing?

Once you confirm, we'll draft the use-case document and review it before you commit it to Git.

My recommendation is: let members borrow books and magazines in real life, but have staff record and manage the borrowing transactions in the initial version of our software. We can add member-initiated borrowing later if the project needs it.

Here's why I recommend that approach for your Java apprenticeship project.

## Option comparison

### Option A — Staff-managed borrowing

Recommended

Staff records when a member borrows or returns an item. Members search the catalog and view their own borrowing information.

Advantages: simpler initial scope, clear responsibilities, and a good way to practice encapsulation, interfaces, polymorphism, and class relationships.

### Option B — Members initiate borrowing in the software

Members can request or complete a borrowing action through the system themselves.

Trade-offs: we'd need to define member identification, borrowing eligibility, item availability checks, and how to prevent two members from borrowing the same physical copy. Login and authentication are currently excluded, so we'd need another carefully defined way to identify members—or revise the scope.

## Recommended design for version 1

Let's distinguish the real-world activity from the software use case:

- Member: borrows and returns physical library items through the library's normal process; can search the catalog and view their own borrowing records and fees in the software.
- Staff: records borrowing and returns, manages member and item records, and reviews overdue transactions and fees.
- System: tracks item availability, calculates due dates and late fees, and preserves transaction history.

This keeps the first version achievable without preventing us from extending it later.

## How this affects our use-case list

For the current version, keep these use cases:

| Actor  | Use case                                |
| ------ | --------------------------------------- |
| Staff  | Record borrowing and returns            |
| Staff  | Review overdue borrowings and late fees |
| Member | Search the library catalog              |
| Member | View currently borrowed items           |
| Member | Check due dates and overdue fees        |

We should not add “Borrow Item” as a member software use case yet, because it would contradict our current scope.

One question before we finalize Exercise 02: Are you happy to keep staff-managed borrowing for version 1, with the possibility of adding member-initiated borrowing in a future version?

Let's proceed with Exercise 02E — Document the Use Cases. We'll create `use-cases.md` in sections, review it, then you'll save and commit it to Git. We're still in Stage 01: Requirements; no Java code yet.

## Step 1 — Create the document structure

Create or open this file in VS Code:

`projects/phase-02-object-oriented-programming/library-management-system/docs/requirements/use-cases.md`

If the `requirements` folder already exists, you don't need to create it again.

## Step 2 — Add the first section

Here's the proposed opening section. Review it for accuracy before we move on to the individual use cases.

# Library Management System — Use Cases

## 1. Purpose

This document describes the goals that staff and members can accomplish through the Library Management System. It defines the system's actors, their permitted use cases, and the boundaries of Version 1.

The system is a console-based Java application. It manages library item records, member records, borrowing and return transactions, item availability, due dates, and late fees. Version 1 stores data in memory, so records are not retained after the application closes.

## 2. Scope and Design Decisions

- Staff manage library records and record borrowing and return transactions.
- Members can search the catalog and view their own borrowing information and late fees.
- Books and magazines follow the same borrowing rules.
- Each physical library item has a unique identifier.
- Borrowing lasts 14 calendar days.
- The late fee is ₱5 per overdue calendar day per item.
- The system does not include login/authentication, database or file persistence, online reservations, payment processing, or member-initiated borrowing.
- Member-initiated borrowing may be considered for a future version.

## 3. Actors

### 3.1 Staff

Staff members maintain library and member records, record borrowing and returns, search the catalog, check item availability, and review overdue transactions and late fees.

### 3.2 Member

Members search the library catalog and view their own active borrowings, due dates, overdue days, and applicable late fees. Members cannot modify library records or borrowing transactions through the system.

## 4. Use-Case List

The following use cases define the main interactions supported in Version 1.

### Staff Use Cases

| ID     | Use Case                                | Description                                                  |
| ------ | --------------------------------------- | ------------------------------------------------------------ |
| UC-S01 | Add Library Items                       | Add books and magazines to the catalog.                      |
| UC-S02 | Update Library Item Details             | Update information for existing library items.               |
| UC-S03 | Register and Update Members             | Create member records and update their information.          |
| UC-S04 | Retire Library Items                    | Mark items as retired so they cannot be borrowed again.      |
| UC-S05 | Mark Members Inactive                   | Mark a member as inactive so they cannot borrow items.       |
| UC-S06 | Record Borrowing and Returns            | Record when a member borrows an item or returns it.          |
| UC-S07 | Review Overdue Borrowings and Late Fees | Review overdue transactions and their current or final fees. |
| UC-S08 | Search Catalog and Check Availability   | Search library items and check whether they are available.   |

### Member Use Cases

| ID     | Use Case                         | Description                                                       |
| ------ | -------------------------------- | ----------------------------------------------------------------- |
| UC-M01 | Search Library Catalog           | Search items by title and view their type and availability.       |
| UC-M02 | View Currently Borrowed Items    | View the member's active borrowing transactions and item details. |
| UC-M03 | Check Due Dates and Overdue Fees | View days remaining, overdue days, and applicable late fees.      |

## Step 3 — Review before saving

Please check these three points:

1. Actor permissions: Staff record borrowing and returns; members only view their own borrowing information.
2. Version 1 scope: No login, online payments, or member-initiated borrowing.
3. Data retention: Records are held in memory and lost when the application closes.

If these are accurate, reply “Approve Step 1”. Then we'll add the remaining sections for use-case constraints, shared business rules, and future enhancements before you commit the complete document.

Step 1 approved! ✅ The purpose, scope, actors, and 11 use cases are accepted as our baseline.

## Exercise 02E — Step 2: Constraints and business rules

Next, we'll document the rules that apply across those use cases. These rules matter because they will guide our later domain model and Java class design.

Append the following section to the bottom of `use-cases.md`, after the use-case tables.

## 5. Use-Case Constraints and Business Rules

### 5.1 Library Item Rules

- Each physical library item must have a unique identifier.
- Books and magazines follow the same borrowing rules.
- An item can have only one active borrowing transaction at a time.
- An item is unavailable while it has an active borrowing transaction, including when that transaction is overdue.
- A retired item cannot be borrowed.
- Staff must resolve any active borrowing transaction before retiring its item.
- Retiring an item preserves its historical records; it does not erase transaction history.

### 5.2 Member Rules

- Each member must have a unique identifier.
- An inactive member cannot borrow items.
- Staff must resolve a member's active borrowing transactions before marking that member inactive.
- Member records and historical transactions must be preserved when a member becomes inactive.

### 5.3 Borrowing and Return Rules

- Staff record borrowing and return transactions.
- The standard borrowing period is 14 calendar days from the borrowing date.
- The due date is the borrowing date plus 14 calendar days.
- Renewals are not supported in Version 1.
- Members may borrow multiple items; no maximum borrowing limit is enforced in Version 1.
- A returned item may be borrowed again if it has not been retired.
- Each transaction must retain its member, item, borrowing date, due date, and actual return date when returned.

### 5.4 Due Dates and Late Fees

- The late fee is ₱5 per overdue calendar day, per item.
- There is no grace period and no fee cap.
- An item becomes overdue on the day after its due date.
- Before the due date, the system shows the number of days remaining.
- On the due date, the system shows "Due today."
- After the due date, the system shows the number of overdue days and the current late fee.
- For a returned item, the final late fee is calculated through the actual return date.
- For an item that has not been returned, the current late fee is calculated through the current calendar date.
- The system calculates and displays late fees but does not process payments.

### 5.5 Record Integrity

- Historical borrowing and return transactions must be preserved.
- Retiring an item or marking a member inactive must not delete their historical transactions.
- Item status and transaction status are distinct: an item can be currently borrowed even when its transaction is overdue.
- Version 1 stores records in memory only. All records are lost when the application closes.

### Your review task

Before approving Step 2, consider this rule:

A member has an item due on October 20 and returns it on October 23. The system charges for October 21, 22, and 23: 3 overdue days × ₱5 = ₱15.

Does the rule set correctly represent the behavior we agreed on, including charging through the actual return date and preserving transaction history?

Reply “Approve Step 2” if everything is correct, or point out any rule you'd like to revise. We won't move to the final section until you've reviewed it.

Step 2 approved! ✅ The business rules and constraints are now confirmed.

We've documented item availability, member eligibility, borrowing periods, late fees, and historical record preservation. These rules will guide our later class design and testing.

## Exercise 02E — Step 3: Final notes and future enhancements

Append this final section to the bottom of `use-cases.md`.

## 6. Future Enhancements

The following features are excluded from Version 1 but may be considered in future versions:

- Member-initiated borrowing through the system.
- Login and authentication.
- Database or file-based persistence.
- Online reservations.
- Fee payment processing.
- Maximum borrowing limits and renewal rules.
- Notifications for upcoming due dates and overdue items.
- Support for multiple library branches.

These enhancements are not part of the current implementation requirements. Adding them would require reviewing and updating the requirements and design before implementation.

## 7. Completion Criteria

The use-case requirements document is complete when:

- The Staff and Member actors and their responsibilities are clearly defined.
- All 11 use cases have unique identifiers and concise descriptions.
- The use cases match the approved Version 1 scope.
- The business rules and constraints are documented.
- Excluded features and possible future enhancements are identified.
- The document is reviewed, saved, and committed to the project repository.

### Final review

Please confirm these three things:

1. The future enhancements are clearly marked as excluded from Version 1.
2. The completion criteria reflect what we need before moving to the next project stage.
3. No additional use cases or business rules need to be added.

Reply “Approve Step 3” if you're satisfied. After that, we'll consolidate the sections into one complete document, save it, review the Git diff, and commit it before advancing to Stage 02 — Domain Modeling.

Step 3 approved! ✅ That completes the content review for Exercise 02 — Use Cases.

Before moving on, we need to consolidate the three approved sections into one complete file and commit it to Git, just as we did for Exercise 01.

## Step 4 — Consolidate and save `use-cases.md`

Your destination file is:

`projects/phase-02-object-oriented-programming/library-management-system/docs/requirements/use-cases.md`

Make sure the file contains all three approved sections:

- Step 1: Purpose, scope, actors, and 11 use cases.
- Step 2: Constraints, business rules, and record integrity.
- Step 3: Future enhancements and completion criteria.

You can keep the three sections in the same Markdown file, in that order. Don't create separate files for each step.

## Step 5 — Review and commit

From Git Bash, run these commands from your repository root:

```
cd ~/Desktop/engineering-apprenticeship

git status
git diff --check
```

If the file is new and untracked, stage it before reviewing the complete diff:

```
git add projects/phase-02-object-oriented-programming/library-management-system/docs/requirements/use-cases.md

git diff --cached --check
git diff --cached
```

Read the staged diff and confirm that all approved sections are present. Then commit:

```
git commit -m "docs(02-library-management-system): define use cases"
git push origin main
```

Finally, verify:

```
git status
git log -1 --oneline
```

## Current project progress

Exercise 01 — Problem Definition

Approved and pushed · Commit `a1161a7`

Exercise 02 — Use Cases

Content approved · Save and Git verification pending

Stage 02 — Domain Modeling

Not started; we'll begin after Exercise 02 is committed and verified.

Your next action: save the complete file, then share the output of `git status` and `git log -1 --oneline`. I'll verify the result before we proceed.

Excellent! ✅ Your latest commit confirms that Exercise 02 has been committed and pushed to `origin/main`.

## Exercise 02 — Use Cases

Commit and push verified

Commit: `be5de5e`

`docs(02-library-management-system): define use cases`

Completed

- Purpose, scope, and actors documented.
- All 11 use cases defined.
- Business rules and constraints documented.
- Future enhancements identified.
- Commit exists on both `main` and `origin/main`.

One detail: your output verifies the commit and remote tracking, but doesn't confirm whether your working tree is clean. You can check that with `git status` when convenient.

## Project roadmap progress

Stage 01 — Requirements

Exercises 01 and 02 completed

### 2/2

Stage 02 — Domain Modeling

Next: identify the important domain concepts and their relationships.

## Next: Stage 02 — Domain Modeling

We'll begin by identifying the real-world concepts our library system needs to represent, such as library items, members, and borrowing transactions.

We'll start with concepts, not Java classes. I'll guide you through the reasoning, and we'll review your answers before creating `docs/design/domain-model.md`.

Ready to begin Stage 02, Exercise 03 — Identify Domain Concepts?

# Stage 02 — Domain Modeling

## Exercise 03: Identify Domain Concepts

Welcome to Stage 02 of your Library Management System project! We've completed the requirements and use cases, so now we'll identify the important concepts our software needs to represent.

Remember our apprenticeship rule: you do the thinking; I'll guide you, review your answers, and explain mistakes before we move forward. No Java code yet.

## 1. Roadmap preview

Stage 01 — Requirements

Completed · Exercises 01–02

Stage 02 — Domain Modeling

Current stage · Exercise 03

1. Identify domain concepts — today's task
2. Determine the information each concept needs
3. Identify relationships between concepts
4. Review and document the domain model

## 2. Lesson: What is a domain concept?

A domain concept is an important thing, person, event, or idea in the real-world problem our software solves.

For example, consider this requirement:

> A library member borrows a book, and the system records the borrowing date and due date.

Possible domain concepts include:

- Member — the person borrowing an item.
- Book — a type of library item.
- Borrowing transaction — the record of an item being borrowed.

Notice that a borrowing transaction is not a physical object, but it is still an important concept because the system must track it.

Also, don't confuse a domain concept with a programming detail. A `for` loop or an array is an implementation choice, not a core library domain concept.

## 3. Exercise 03A — Identify the concepts

Based on our approved requirements, think about what the system must keep track of.

Here are three questions to guide you:

1. What things does the library manage in its catalog?
2. What information must the library keep about people who use the library?
3. What record must exist to track which person borrowed which item, when it was borrowed, and when it should be returned?

Your task: list the domain concepts you think we need for Version 1. Aim for around 5–8 concepts to start.

Use this format:

1. Concept name — why the system needs it.
2. Concept name — why the system needs it.
3. Continue with your ideas.

Don't worry about getting everything right on your first attempt. I'll review your choices and help you distinguish essential domain concepts from attributes, statuses, and implementation details.

Absolutely. Let's slow down and work through the reasoning together. You don't need to guess the right answers — I want you to learn how to discover domain concepts from requirements so you can do it independently in future projects.

## 1. The technique: Find the important nouns

A useful starting point is to read a requirement and ask:

- Who is involved?
- What thing is being managed?
- What event or activity must be recorded?
- What information must the system remember?

Let's use a requirement from your library project.

Example requirement

"A library member borrows a book. The system records the borrowing date, due date, and return date."

Step 1: Find the nouns

Member · Book · Borrowing date · Due date · Return date

Step 2: Ask what each noun represents

- Member: a person the library keeps a record of.
- Book: an item the library manages.
- Borrowing date, due date, return date: information about a borrowing event.

Step 3: Identify the concepts

- Member — the system needs to identify who borrowed an item.
- Library Item — the system needs to identify which physical item was borrowed.
- Borrowing Transaction — the system needs to record the borrowing event and its dates.

Notice something important: the dates are attributes of a borrowing transaction, not necessarily separate domain concepts. Finding nouns is a starting point, not a rule that every noun must become a concept.

## 2. Use these four questions for your project

A. Who does the system keep records about?

Think about the people involved in the library. What information does the system need to remember about them?

B. What does the library manage?

Think about the things in the catalog. What must the system identify and track availability for?

C. What activities must the system remember?

If an item is borrowed and returned, what record would let staff know who borrowed it, which item was involved, and when it was due?

D. What must the system calculate or track?

Think about what happens when an item is returned late. What information must be tracked, and what value must be calculated?

## 3. Your turn — one concept at a time

Let's start with question A only. We won't tackle all four at once.

Imagine a new person joins the library. Staff registers that person, and later the system must show the person's borrowing history.

## Exercise 03A — Question 1

What would you call the concept representing that person, and why does the system need it?

Concept name

Purpose

Submit answer

Tip: Your concept name should describe what the thing is, while its purpose explains why the system needs to represent it. Don't worry about technical terms or perfect wording yet.

Correct! ✅ You've identified the right concept and its purpose.

## Exercise 03A — Question 2 Review

### Library Item

Correct

Your purpose: “The system needs to identify the items inside the library and their status.”

Exactly! `Library Item` is a good general concept because it can represent both books and magazines.

A stronger explanation:

The system needs to uniquely identify each physical library item, track its details and availability, and determine whether it can be borrowed.

### Mentor insight

Remember our example of two copies of Clean Code? Each physical copy needs its own unique ID. Even if both copies share the same title and author, their availability can differ.

Also, availability is information about the item, not necessarily a separate domain concept. We'll examine attributes and statuses in a later exercise.

## Question 3 — What records the borrowing event?

Imagine this sequence:

1. Member `M001` borrows library item `I015`.
2. The borrowing date is October 10.
3. The due date is October 24.
4. The item is returned on October 27.

Later, staff need to know who borrowed the item, which item was borrowed, and whether it was returned late.

Your turn: What domain concept should represent this event, and why does the system need it?

Use this format:

- Concept name: ...
- Purpose: The system needs this concept because ...

Hint: The member and library item already exist as concepts. We need something that connects them and records the dates of the event.
First, your corrected answer is right:

- Concept name: Borrowing Transaction
- Purpose: The system needs to record the borrowing event and its dates.

And I want you to pay attention to something: you arrived at the correct answer after we broke the problem down together. That's progress.

About what you shared: I think you've identified a real learning gap, and we should adjust our apprenticeship to address it rather than simply push you through the exercises.

You're not expected to invent good software designs from nothing. Software engineers build their reasoning from requirements, examples, established patterns, and practice. Experience gives you more patterns to recognize; it doesn't magically make ideas appear.

Right now, you're learning Java and also learning how to think about software problems. Those are two different skills, and we're asking you to develop both. It's completely reasonable to need more guidance on the second one.

## 1. Let's give you a method you can reuse

Instead of staring at a blank page and trying to invent concepts, use this process every time you start a software project.

## 1

Understand the problem

Ask: What is the software supposed to help people do?

Our example: A library needs to track books, members, and borrowing.

## 2

Identify the actors

Ask: Who interacts with the system?

Our example: Staff and Member.

## 3

Identify the actions and events

Ask: What do people do, and what happens that the system must keep track of?

Our example: Register a member, add an item, borrow an item, return an item.

## 4

Identify the domain concepts

Ask: What things, people, and records must the software represent to support those actions?

Our example: Member, Library Item, Borrowing Transaction.

## 5

Explain why each concept exists

Use the sentence: “The system needs this concept because…”

If you can't explain its purpose, investigate it before deciding whether it belongs in your model.

This is a starting framework, not a rigid formula. Sometimes you discover a missing concept while examining the rules or relationships. That's normal.

## 2. Understand the difference between the terms

These ideas are related, but they answer different questions.

### Use case

What does a user want to accomplish?

Example: Record a book return.

### Actor

Who interacts with the system?

Example: Staff.

### Domain concept

What important thing or record does the system need to represent?

Example: Borrowing Transaction.

### Attribute

What information describes a concept?

Example: A transaction's borrowing date and due date.

You don't need to memorize every definition today. You need practice recognizing which question you're answering.

## 3. Let's use a worked example before asking you to think independently

Imagine a small expense-tracking application. A user records that they spent ₱150 on lunch on October 27.

Here's how an engineer might reason about it:

| Question                        | Reasoning                                                           |
| ------------------------------- | ------------------------------------------------------------------- |
| What does the user want to do?  | Record an expense.                                                  |
| Who does it?                    | User.                                                               |
| What must the system represent? | An Expense record.                                                  |
| Why?                            | To keep track of the amount, date, and description of each expense. |
| What information describes it?  | Amount, date, description.                                          |

Notice that the engineer didn't invent the concept out of thin air. The need to record a specific spending event suggested the concept.

Now apply the same reasoning to your library project. You've already identified three concepts:

- Member — identifies the person associated with a borrowing.
- Library Item — identifies the physical item and its status.
- Borrowing Transaction — records the borrowing event and its dates.

Those are three legitimate domain concepts. You're building a foundation.

## 4. Let's continue with guided practice

For now, I won't ask you to generate another concept entirely on your own. I'll give you a scenario and help you reason through it.

Imagine staff adds a magazine to the library. The system needs to record its title and item type. Later, staff retires that magazine, but the historical borrowing records must remain intact.

Which question would help you discover whether something is a domain concept?

Choose the strongest starting question.

A. What Java class name sounds good for the magazine?

B. What information and behavior must the system represent to manage this magazine throughout its lifecycle?

C. Which Java data structure should store all the magazines?

Check my answer

We'll build your confidence through this sequence: worked examples → guided reasoning → partially independent practice → independent practice. We won't rush you to the last step before you're ready.

And we'll continue using the actual requirements of your Library Management System as our reference, so you always have a concrete basis for your decisions.&#x20;

Correct! ✅ B is the strongest answer.

You chose to understand what the system needs to represent before deciding how to implement it. That's an important software-engineering habit.

## Why B is correct

> What information and behavior must the system represent to manage this magazine throughout its lifecycle?

Let's apply that question to our library project.

Scenario: A magazine is added

The system needs to identify the physical magazine, record its title and type, and track whether it's available, borrowed, or retired.

Our reasoning

These requirements point toward the existing domain concept Library Item. We don't need to invent a separate concept just because this particular item is a magazine.

What comes later

When we design Java classes, we'll decide how `LibraryItem`, `Book`, and `Magazine` should be represented. We don't need to settle that implementation question during this exercise.

## Next: Learn how to recognize a missing concept

Here's a useful clue: sometimes the business rules reveal concepts that a list of nouns doesn't make obvious.

Consider this rule from our requirements:

> The system charges ₱5 for each overdue calendar day, per item.

Rather than guessing a concept name, let's reason through what the system must do.

Imagine two members return their items late. The system needs to calculate each item's fee, and staff needs to review overdue transactions.

Which piece of information is most important for calculating the fee correctly?

The member's name only

The number of overdue days for each borrowing transaction

The total number of books in the library

Check my answer

Don't worry about finding a new domain concept yet. First, identify the information the system needs. We'll use that answer to decide what belongs in the domain model.

Exactly right. Your reasoning is correct: the `Borrowing Transaction` already contains the information needed to calculate the late fee.

You identified an important domain-modeling principle: don't create a separate concept when an existing concept can already represent the information and responsibility.

## Why your reasoning works

### Borrowing Transaction

Stores:

- Borrow date
- Due date
- Actual return date, if returned

### Calculated information

- Overdue days
- Late fee

For example, if the due date is October 20 and the item is returned on October 23, the transaction provides the dates needed to calculate a late fee of ₱15.

One important distinction: we might eventually create a `LateFeeCalculator` class or method, but that doesn't automatically mean `Late Fee` must be a separate domain concept. We'll make those design decisions later, when we reach class design.

## Exercise 03A — Review

You've now identified three core domain concepts:

| Concept                 | Purpose                                                                                            |
| ----------------------- | -------------------------------------------------------------------------------------------------- |
| `Member`                | Identifies a library member and connects them to their borrowing history.                          |
| `Library Item`          | Represents each physical book or magazine and its current status.                                  |
| `Borrowing Transaction` | Records a borrowing event, its dates, and information needed to determine overdue status and fees. |

These are good initial concepts for our system. We haven't finalized the entire domain model yet.

## Exercise 03B — Distinguish concepts from attributes

Let's practice one more skill before moving forward.

The system needs to identify each member. Each member has a unique ID, a name, and a status such as active or inactive.

Which option best describes `member ID`, `name`, and `status`?

Choose one answer.

A. Three separate domain concepts

B. Attributes that describe the `Member` concept

C. Three use cases that the member can perform

Submit answer

Take your time. The goal is to learn how to recognize the difference between the thing the system represents and the information that describes that thing.

Correct! B. Attributes that describe the `Member` concept.

You're applying the distinction correctly.

- Domain concept: `Member` — the person represented in the system.
- Attributes: `memberId`, `name`, and `status` — information that describes that member.
- Use cases: Actions such as `Register Member` or `Update Member Details`.

For example, imagine this member record:

| Attribute  | Example value |
| ---------- | ------------- |
| `memberId` | M001          |
| `name`     | Maria Santos  |
| `status`   | Active        |

These values describe one `Member`. They don't need to become three separate domain concepts.

## Exercise 03C — Identify another concept or attribute

Let's use a situation from your actual project.

A member borrows a book. The system records the borrowing date, due date, and actual return date. The system must also preserve this information after the book is returned.

Which is the best way to model this information at the domain-concept level?

A. Create separate domain concepts for borrow date, due date, and return date.

B. Treat `Borrowing Transaction` as a domain concept and its dates as attributes.

C. Store all dates as attributes of `Library Item`, because the book is being borrowed.

Submit answer

Hint: Ask yourself, what event must the system remember, and which information describes that event?

Correct! B. Treat `Borrowing Transaction` as a domain concept and its dates as attributes.

You're getting the hang of identifying concepts versus attributes. Let's look at why this matters for our Library Management System.

## Why B is the best choice

A `Borrowing Transaction` represents an event that the system must remember, even after the book is returned.

## Borrowing Transaction

Example record

Member

Maria Santos

Library item

Clean Code

Borrow date

October 1

Due date

October 15

Return date

October 18

The transaction preserves the borrowing history and supports a late-fee calculation.

Why not put all those dates in `Library Item`? Because the same physical book can be borrowed many times. If the book itself stored just one borrow date and one return date, a new borrowing could overwrite the previous transaction's history.

That's an important design insight: the item and the borrowing event are different concepts.

## Exercise 03 — Progress review

So far, we've identified these core concepts and their purposes:

| Domain concept          | What it represents                                 |
| ----------------------- | -------------------------------------------------- |
| `Member`                | A person registered in the library system          |
| `Library Item`          | A physical book or magazine managed by the library |
| `Borrowing Transaction` | A borrowing event and its historical dates         |

We've also learned that:

- IDs, names, and statuses are attributes.
- Transaction dates are attributes.
- Overdue days and late fees can be calculated from transaction dates.
- One physical item can have many borrowing transactions over time.

These are strong foundations. We still need to examine whether any additional concepts are necessary before finalizing the domain model.

## Next: Exercise 03D — Discover a missing concept

Consider this requirement from our project:

> Staff can register new members, update member details, and mark members inactive. The system must preserve borrowing history and must not allow a member to be marked inactive while they still have an active borrowing transaction.

Question: Based on this requirement, do we need a separate `Staff` domain concept just because staff members perform these actions, or can we represent the staff role without creating a `Staff` concept in our initial domain model?

Think about the distinction between an actor (who interacts with the system) and a domain concept (what the system needs to represent and track). You don't have to guess; explain your reasoning.

That's a good question. Let's pause the exercise for a moment because understanding domain will make the rest of our Library Management System project much easier.

## 1. What is a domain in software engineering?

A domain is the real-world area or problem that your software is designed to handle.

Think of it as the subject matter of your application.

For example:

[CERN Library's Renovation Works will start in September | SCE](https://images.openai.com/static-rsc-4/4rskGvbPgs-jU1__AwQR0hLwwcSRGswg22JCE7KClx0VfH5JzzvyGINxLFH2RFFcQ_ThqEjlm2CARrcXmrW-x-au1onL_RRMz_QTBt9XDa3FD4bg5fHdyy0TlR_USIWCiJR1GigJqoy1FOXfKA-w6Vjv2PiP4b-SDRESMJIjvhc?purpose=inline)

Library Management System

Domain: Library management

The system deals with members, books, borrowing, returns, and late fees.

[Young kitcheners are taking order from waiter](https://images.openai.com/static-rsc-4/WEpVcun9x1Fmz5v68pmPCJqocLDeqQnBDTZg2ENTxw4ZQmB2_LkvPIR80giRe9UvzUVf0ulgC8Xod_aD3vhcLOVqSuwgP1ULigyHl6wop5H3CVNGKLmfYZesGQfnu7vDopyYuJiF7sl17Gy1AhHvJeiIblVbpcb8yKc2kqehdw5pmUk0QNTcYj84oeyPc5TN?purpose=inline)

Restaurant Ordering System

Domain: Restaurant operations

The system deals with customers, menus, orders, and payments.

[Doctor talking with a senior patient at the hospital reception](https://images.openai.com/static-rsc-4/8XvdRZ4ofnkvURc6UuHlUgi-DB9tz6cHNXWGTNCazOkz08wQYSJowVO57O2xisVlLQjJzEO7LoBIq6yjkImBjNai4LMxFzvvfh1jClZdiKeBJtFAtrMu1Y0Y_VePoYbreedNjxPozH_bez21c3dW1KP0kl4qoT__Sbr8ijmEpiGL9uuwShFJmgYy4GUwT6aW?purpose=inline)

Hospital Management System

Domain: Healthcare operations

The system deals with patients, appointments, healthcare providers, and medical records.

The domain tells us what problem we're solving and what real-world rules we need to understand.

## 2. How does a domain connect to concepts?

Let's narrow this down using our library project.

## Domain

Library Management

Important things the system must represent

Member

Library Item

Borrowing Transaction

Attributes and rules

Member ID · Item status · Due date · 14-day borrowing period · ₱5 per overdue day

Here's the relationship:

- Domain: The area we're working in — library management.
- Domain concept: An important person, thing, or event in that area — `Member`, `Library Item`, `Borrowing Transaction`.
- Attribute: Information describing a concept — a member's name or a transaction's due date.
- Business rule: A rule the system must follow — borrowing lasts 14 calendar days.

These are different levels of thinking, and it's normal for them to feel confusing at first.

## 3. Why do we need domain modeling before writing Java?

Imagine we immediately started coding and created a `Book` class with a borrow date and return date.

Later, we discover that the same physical book can be borrowed 20 different times. Where would we preserve all 20 borrowing histories?

That question reveals a design problem. We need to represent the book itself separately from each borrowing transaction.

Domain modeling helps us understand the real-world problem first, so our Java classes reflect the problem instead of being invented randomly.

## Let's check your understanding

No coding needed. Just choose the best answer.

Our Library Management System has a domain of library management. Which option is a domain concept?

A. The entire library management problem

B. `Member`, which represents a person registered with the library

C. The member's name, such as Maria Santos

Submit answer

Once this distinction is clear, we'll return to our question about `Staff`. We'll keep building your understanding one small step at a time.

Not quite, but this is a useful mistake to learn from. Let's distinguish the two ideas.

A. The entire library management problem describes the domain, not a domain concept.

B. `Member` is the correct answer because it represents a specific person or entity the system needs to keep track of.

Think of it this way:

| Level          | Library example                  |
| -------------- | -------------------------------- |
| Domain         | Library management               |
| Domain concept | `Member`                         |
| Attribute      | Member's name                    |
| Business rule  | Borrowing lasts 14 calendar days |

Here's a simple analogy: if the domain is a whole library, a member is one of the important things within that domain, and the member's name describes that member.

The key distinction: The domain is the whole problem area; a domain concept is one important thing within that area.

Let's check the distinction once more with a different example.

A restaurant ordering system manages customers, food orders, and payments. Which one is the domain?

A. Customer

B. Customer's name

C. Restaurant operations and ordering

Submit answer

Take your time. We're building the foundation before continuing with the project.

Correct! C. Restaurant operations and ordering is the domain. ✅

You're getting the distinction now.

- Domain: Restaurant operations and ordering — the overall problem area.
- Domain concept: `Customer` — an important entity within that area.
- Attribute: Customer's name — information describing that entity.

## Let's return to our Library Management System

So far, we've identified three core domain concepts:

- `Member`
- `Library Item`
- `Borrowing Transaction`

Now let's revisit the question we paused earlier.

Staff members can register library members, update their information, and record borrowing and returns. Remember, our Version 1 does not include login or authentication, and staff actions are represented as use cases.

Do we need a separate `Staff` domain concept in our initial domain model?

My hint: just because someone interacts with the software doesn't automatically mean the software needs to store information about that person as a domain concept.

What do you think, and why?

Absolutely. Let's slow down and approach this differently. You don't need to figure everything out from intuition. There is a repeatable process you can follow to decide whether something should be a domain concept.

The confusion is understandable because `Staff` really is part of library management. The question isn't whether staff exists in the domain. The question is whether our software needs to represent staff as a concept.

## 1. Use this three-question method

Whenever you encounter a possible domain concept, ask these questions in order.

## 1

Does the system need to remember information about it?

For example, does it need to store a staff member's ID, name, or employment status?

## 2

Does it have its own identity or lifecycle?

For example, can a member be registered, updated, and marked inactive independently of other members?

## 3

Do the requirements need us to track or manage it?

For example, our requirements explicitly say that the system registers members and preserves borrowing history.

These are guiding questions, not rigid rules. A concept doesn't have to satisfy all three in every design. The important thing is whether representing it helps us meet the requirements.

## 2. Apply the method to our actual project

Let's compare two candidates.

## Candidate A: Member

Strong candidate

- The system stores member information.
- Each member has a unique ID.
- Members can be active or inactive.
- Borrowing transactions must be associated with the member who borrowed the item.

Conclusion: We clearly need a `Member` concept.

## Candidate B: Staff

Needs further justification

- Staff perform actions such as registering members.
- Version 1 does not require staff accounts or login.
- The requirements do not currently require storing staff IDs or names.
- Borrowing transactions do not currently need to record which staff member processed them.

Conclusion: For Version 1, we have no clear requirement that needs a `Staff` concept in the domain model.

See the difference? We aren't saying staff is unimportant. We're checking what the software actually needs to represent.

If a future requirement says, "Record which staff member processed each transaction," we would reconsider `Staff` because the system would now need to identify the staff member associated with that transaction.

## 3. A useful distinction: actor vs. domain concept

These terms answer different questions.

| Term           | Question it answers                      | Our example       |
| -------------- | ---------------------------------------- | ----------------- |
| Actor          | Who interacts with the system?           | Staff             |
| Domain concept | What must the system represent or track? | Member            |
| Attribute      | What information describes a concept?    | Member name       |
| Use case       | What does an actor do with the system?   | Register a member |

An actor can also be a domain concept. For example, if we add staff accounts and audit records, `Staff` may serve both roles. They simply aren't automatically the same thing.

## 4. Let's practice together

I'll give you a situation, and we'll reason through it one step at a time. Don't worry about making a final decision yet.

Our requirements say:

> Every physical book or magazine has a unique item ID. The system tracks its details, availability, and whether it has been retired. A retired item cannot be borrowed again, but its borrowing history must remain available.

Question 1: Does the system need to remember information about each physical library item?

Yes, it needs to track each item.

No, it only needs to know how many items exist.

I'm not sure yet.

Submit answer

We'll use your answer to work through Question 2 together. The goal is for you to understand why a concept belongs in the model, not just memorize a list of classes.

Correct! The system needs to track each physical library item individually. Let's look at why your answer is correct.

Our requirements say each item has a unique ID, its own availability, and a retired status. That means the system needs to distinguish one physical item from another.

For example, the library might own two physical copies of Clean Code:

| Information | Copy 1     | Copy 2     |
| ----------- | ---------- | ---------- |
| Item ID     | I001       | I002       |
| Title       | Clean Code | Clean Code |
| Status      | Available  | Borrowed   |

Even though the title is the same, the copies have different IDs and statuses.

Our conclusion: `Library Item` is a strong domain concept because the system must identify and manage each physical item separately.

## Question 2: Does it have its own identity or lifecycle?

Think about Copy 1. Over time, it might be:

Available → Borrowed → Available → Retired

It has its own identity (I001), and its status changes over time.

Does that give us a good reason to model `Library Item` as a domain concept?

Yes, because each item has its own ID and its status changes over time.

No, because all physical copies with the same title should be treated as one item.

I'm still unsure; I need another example.

Submit answer

Take your time. We're building the reasoning step by step.

Correct! Yes — `Library Item` should be a domain concept.

You gave the two important reasons:

- Each physical item has its own identity through its unique ID.
- Each item has a lifecycle: it can be available, borrowed, returned to availability, and eventually retired.

You're not just guessing anymore; you're using the requirements to justify a design decision.

## Question 3: Does the requirement need us to track or manage it?

Let's compare two examples from our project.

Example A — Library Item

The system must store each item's ID, title, type, and status. It must prevent retired items from being borrowed.

The system clearly needs to track and manage this.

Example B — Staff

Staff use the application to register members and record returns. But Version 1 doesn't need staff accounts, staff IDs, or staff details.

The system currently needs staff to perform actions, but doesn't need to track staff as data.

Now connect this to your earlier question about `Staff`.

Which candidate does the system clearly need to represent and manage as a domain concept under our current requirements?

A. `Library Item`, because the system must identify, track, and manage each physical item.

B. `Staff`, because staff members perform actions in the system.

C. Both are automatically required because both exist in the library domain.

Submit answer

After this, we'll apply the same reasoning to the remaining concepts and decide whether our initial domain model is complete enough to document.

Correct! A. `Library Item` is clearly a domain concept we need.

Your reasoning is now following a useful pattern:

1. The requirements say the system must track each physical item.
2. Each item has a unique ID and its own status.
3. The system must manage its lifecycle, including retirement.
4. Therefore, `Library Item` belongs in our domain model.

Notice that you justified your answer using the requirements, not just because books exist in a library. That's the habit we're building.

## Let's apply the same reasoning to `Staff`

Here is our current Version 1 requirement:

- Staff can register members and record borrowing and returns.
- The system does not have staff login or accounts.
- The system does not need to store staff names or IDs.
- The system does not need to record which staff member processed each transaction.

So, compare these statements:

- Statement 1: Staff interact with the system.
- Statement 2: The system must store and manage staff information.

In our current requirements, Statement 1 is true, but Statement 2 is not required.

My question for you: Based on that difference, would you include `Staff` as a domain concept in Version 1, or leave it out for now? Explain your answer in one sentence using the requirements as your reason.

Good reasoning! You've made the right decision for Version 1: we don't need `Staff` as a domain concept in our initial model.

Your explanation correctly identifies why `Library Item` belongs in the model. Let's sharpen the reasoning slightly so you can apply it to other concepts.

Your conclusion about `Staff` is based on these requirements:

- Staff can perform actions in the system.
- The system does not currently need to store staff information or identify which staff member performed an action.
- Therefore, we can treat `Staff` as an actor in our use cases without including it as a domain concept for Version 1.

One small correction: `Library Item` isn't the only domain concept we need. We've already identified `Member` and `Borrowing Transaction` too.

## Exercise 03A — Your initial domain concepts

1\. Member

Identifies a registered library member and connects them to their borrowing history.

2\. Library Item

Identifies and manages each physical book or magazine, including its status and lifecycle.

3\. Borrowing Transaction

Records which member borrowed which item, along with the borrowing, due, and return dates.

These are our three initial core domain concepts, not yet the final model. We'll check whether they cover the requirements before documenting the model.

## Next step — Exercise 03D: Check for missing concepts

We have one more important question to explore.

Our system must preserve borrowing history. A member can borrow multiple items, and the same physical item can be borrowed by different members at different times.

Why can't we simply store a `borrowed` status on `Member` and `Library Item` and rely on those two concepts alone?

Think about what happens when an item is returned and borrowed again. What information might we lose if we don't represent each borrowing event separately?

Take your time. This question will help us confirm why `Borrowing Transaction` is necessary before we finalize the domain model.

You're on the right track! Your idea of keeping records clearly and accurately is correct. Let's build on it together. You don't need to know the complete answer immediately.

## Let's walk through an example

Imagine the library has one physical copy of Clean Code, with item ID `I001`.

First borrowing

Member: Maria

- Borrowed: October 1
- Due date: October 15
- Returned: October 18
- Late fee: ₱15

Second borrowing

Member: John

- Borrowed: October 22
- Due date: November 5
- Returned: Not yet returned

Notice that the same physical item was borrowed twice, by two different members.

Now, let's think about the information the system needs to keep.

- Library Item tells us which physical book it is and its current status.
- Member tells us who the registered borrower is and their information.
- Borrowing Transaction records each separate borrowing event, including its dates and eventual late fee.

If we only updated the book's status from `Borrowed` to `Available` and back to `Borrowed`, what would happen to Maria's borrowing dates and her ₱15 late fee when John borrowed the book?

Choose the answer that makes the most sense to you.

A. The system would automatically preserve every borrowing event in the item's current status.

B. The system could lose or overwrite the earlier borrowing details unless it stored each borrowing event separately.

C. The system would no longer need to remember which member borrowed the book.

Check my reasoning

And don't worry about the phrase “borrowing history will repeat.” You're identifying the important idea: the same item can be borrowed repeatedly, so the system needs a separate record for each borrowing event. That's exactly what we're learning to recognize when identifying domain concepts.

Correct! ✅ Exercise 03D is complete.

Your explanation identifies the main reason we need a `Borrowing Transaction`: each time an item is borrowed, the system must preserve that specific event instead of overwriting an earlier record.

## Review: Our three core domain concepts

1\. Member

Represents a registered library member.

Identifies who is borrowing items and connects that person to their borrowing history.

2\. Library Item

Represents one physical book or magazine.

Tracks its identity, details, and current status, such as available, borrowed, or retired.

3\. Borrowing Transaction

Represents one borrowing event.

Records the member, item, borrow date, due date, return date, and information needed to determine the late fee.

These are our initial core concepts. We haven't finalized the domain model yet.

## Stage 02 roadmap — where we are now

Exercise 03A — Identify core concepts

Exercise 03B — Distinguish concepts from attributes

Exercise 03C — Assign borrowing dates to the correct concept

Exercise 03D — Explain why borrowing history needs separate records

Next: Exercise 04 — Identify concept attributes

Determine what information each concept needs to store.

## Exercise 04A — What information does a Member need?

Let's use a worked example before asking you to design anything independently.

Imagine a new member registers at the library. The system needs to identify that member, know whether they can borrow items, and connect them to their borrowing transactions.

Here are four possible pieces of information:

- A. Member ID
- B. Member name
- C. Membership status (active or inactive)
- D. The title of every book in the library

Which pieces of information should belong to the `Member` concept?

Select all that apply.

Member ID

Member name

Membership status

The title of every book in the library

Check my answer

Hint: Ask yourself, “Does this information describe one particular member, or does it describe something else in the library?” 

Excellent! Exercise 04A is correct — A, B, and C. You're applying the distinction between a concept and its attributes correctly.

## Why each choice is correct or incorrect

A. Member ID

Identifies a specific member. Two members might share the same name, but each member needs a unique ID.

Example: `M001`

B. Member name

Stores the member's name so staff can identify them easily.

Example: `Maria Santos`

C. Membership status

Records whether the member is active or inactive. This matters because inactive members cannot start new borrowing transactions under our requirements.

Example: `Active`

D. The title of every book in the library

This describes the library's items, not one particular member. The titles belong with the `Library Item` concept.

## The important distinction

A domain concept represents something important in the library system. An attribute describes that particular thing.

For example:

Concept

## Member

Attributes

memberId

name

status

One useful question to keep asking is: “Does this information describe one instance of this concept?”

For instance, `M001`, `Maria Santos`, and `Active` describe one member. They are not three separate domain concepts.

## Exercise 04B — Library Item attributes

Let's apply the same reasoning to our second concept.

Suppose the library has two physical copies of Clean Code. We need to distinguish them, know what kind of item each is, and track whether each copy can be borrowed.

Which pieces of information should belong to `Library Item`? Select all that apply.

Unique item ID (e.g., I001)

Title (e.g., Clean Code)

Item type (Book or Magazine)

Current item status (Available, Borrowed, or Retired)

Member's membership status (Active or Inactive)

Check my answer

Hint: Imagine looking at one physical copy of a book on a shelf. Which information tells you what that copy is and what its current condition is within the library system?

Correct! Exercise 04B: A, B, C, and D. You're consistently identifying which information belongs to each concept. Let's review why.

## Why your choices are correct

A. Unique item ID

Identifies each physical copy separately.

Example: `I001` and `I002` can represent two copies of Clean Code.

B. Title

Identifies the item's title, such as Clean Code or National Geographic.

C. Item type

Distinguishes books from magazines. Both can be represented by the broader `Library Item` concept.

D. Current item status

Tracks whether a physical item is `Available`, `Borrowed`, or `Retired`.

E. Member's membership status

This belongs to `Member`, not `Library Item`. It describes the member, not the physical item.

## A useful design insight

Notice that current status and borrowing history are different things.

- `Library Item` tells us the item's current status.
- `Borrowing Transaction` preserves the details of each borrowing event.

For example, item `I001` might currently be available, but it could have been borrowed ten times in the past. Its current status alone cannot tell us that history.

## Exercise 04C — Borrowing Transaction attributes

Now let's look at our third concept.

A borrowing transaction must preserve history and help the system calculate late fees. Remember our rule: the borrowing period is 14 calendar days, and the late fee is ₱5 per overdue calendar day.

Which pieces of information should belong to `Borrowing Transaction`? Select all that apply.

Member involved in the borrowing

Library item involved in the borrowing

Borrow date and due date

Actual return date

The member's home address

The item's current status

Check my answer

Hint: Ask yourself, “What must this specific borrowing record remember so that we can identify who borrowed what, when it was due, and whether it was returned late?”

Take your time. We're still doing domain modeling—no Java code yet.

Excellent! Exercise 04C is correct — A, B, C, and D. You're now identifying the attributes of all three core domain concepts. Let's review why each choice belongs there.

## Why your choices are correct

A. Member involved in the borrowing

The transaction must identify who borrowed the item. For example, Maria is the member associated with this transaction.

B. Library item involved in the borrowing

The transaction must identify the exact physical copy borrowed, not just the title.

C. Borrow date and due date

These dates tell us when the borrowing began and when the item should be returned. Our rule sets the due date to 14 calendar days after the borrow date.

D. Actual return date

This records when the item was actually returned. If it hasn't been returned yet, the return date remains unset.

E. Member's home address

This is information about a member, not a borrowing event. Our current requirements don't require storing a home address.

F. Item's current status

This belongs to `Library Item`. The transaction records what happened during one borrowing event; the item records its current status.

## One important distinction: attributes versus relationships

You chose the right information, but there's a subtle modeling detail worth learning now.

A transaction's member and library item are not ordinary text attributes like a name or date. They are relationships to other domain concepts.

### Borrowing Transaction

Information describing the event

- Borrow date
- Due date
- Actual return date

Connected to

Member

Who borrowed it

Library Item

What was borrowed

We can describe the member and item as information associated with a transaction, but later, when we draw our domain model, we'll show these as relationships rather than treating them as plain attributes.

Also, we don't necessarily need to store a separate late-fee attribute. We can calculate the fee from the due date and the actual return date—or today's date for an active overdue transaction—using our ₱5-per-day rule.

## Stage 02 progress

Exercise 03 — Identify core concepts

Exercise 04A — Member attributes

Exercise 04B — Library Item attributes

Exercise 04C — Borrowing Transaction attributes

Next: Exercise 04D — Review our model

Check whether our three concepts and their information cover the requirements before documenting them.

## Exercise 04D — Are we missing anything?

Imagine a member borrows a book, returns it late, and owes ₱15. Staff needs to review the transaction and determine the fee.

We already have `Member`, `Library Item`, and `Borrowing Transaction`.

Question: Based on our current requirements, do we need to introduce a separate `Late Fee` domain concept, or can the system calculate the fee using information already associated with the borrowing transaction?

A. Create a separate `Late Fee` concept because every calculated value must be its own concept.

B. Calculate the fee using the transaction's dates and the late-fee rule; a separate domain concept isn't necessary for Version 1.

C. Store the fee only on `Library Item`, because the item was returned late.

Check my answer

Hint: Think back to your earlier insight: the system already knows the due date, the return date (or today's date), and the fee per overdue day. Does it need another concept to represent the fee, or does it already have enough information to calculate it?

Correct! Exercise 04D: B. You're applying an important software-design principle: don't introduce a separate concept unless the requirements give you a good reason to represent it.

## Why B is correct

Our library system already has the information needed to calculate a late fee:

- Due date: October 15
- Actual return date: October 18
- Late fee: ₱5 per overdue calendar day

The calculation is:

\\[ \text{Late Fee} = \text{Overdue Days} \times ₱5 \\]

\\[ 3 \times ₱5 = ₱15 \\]

We can calculate that fee from the `Borrowing Transaction` and our business rule. We don't need a separate `Late Fee` domain concept just to perform this calculation.

One important distinction: we could later create a `LateFeeCalculator` class to organize the calculation. That would be a design decision, not proof that `Late Fee` must be a separate domain concept.

## Stage 02 — Exercise 04 review

Member

`memberId`, `name`, `status`

Library Item

`itemId`, `title`, `itemType`, `status`

Borrowing Transaction

`member`, `libraryItem`, `borrowDate`, `dueDate`, `returnDate`

Late fee

Calculated using the transaction dates and the ₱5-per-day rule. It doesn't need to be a separate domain concept in Version 1.

These are our provisional concepts and information, not yet the final class design. In particular, `member` and `libraryItem` represent relationships, not simple attributes.

## Next: Exercise 05 — Identify relationships

Before we document the domain model, we need to understand how our concepts connect.

Our roadmap for this next step:

1. Identify how `Member` connects to `Borrowing Transaction`.
2. Identify how `Library Item` connects to `Borrowing Transaction`.
3. Determine whether each concept can be associated with one or many instances of another concept.
4. Review the relationships against our business rules.

Let's begin with a concrete example.

A member named Maria borrows three items during the same week. The system creates a separate borrowing record for each item.

Exercise 05A: How many `Borrowing Transaction` records should be associated with Maria's borrowing activity?

A. One transaction, because Maria is one member.

B. Three transactions, one for each item borrowed.

C. One transaction for the entire library, regardless of how many members borrow items.

Check my answer

Remember the rule we established earlier: each borrowing event needs its own record so that dates, returns, and late fees remain accurate.

Correct! Exercise 05A: B — three borrowing transactions, one for each item borrowed. ✅

You're applying the rule we established earlier: every borrowing event needs its own record.

## Why this relationship works

Imagine Maria borrows three items:

## Member: Maria

One registered member

Has borrowing history recorded through

Transaction 1

Clean Code

Transaction 2

Java Basics

Transaction 3

Magazine

Maria is represented by one `Member` concept, but her borrowing history can contain many `Borrowing Transaction` records.

In domain modeling, we describe this as a one-to-many relationship:

- One member can have many borrowing transactions.
- Each borrowing transaction belongs to one member.

This relationship preserves each item's dates, return information, and late-fee calculation independently.

## Exercise 05B — What about Library Item?

Now let's reverse the perspective.

Suppose the physical copy `I001` of Clean Code is borrowed by Maria, returned, and then borrowed by John a week later.

Should the `Library Item` be associated with one or many `Borrowing Transaction` records over its lifetime?

A. One transaction only, because the physical item has one unique ID.

B. Many transactions over time, because the same physical item can be borrowed repeatedly.

C. No transactions, because the item already has its own status.

Check my answer

Hint: Remember that a unique item ID identifies the physical copy, not a single borrowing event. What happens to that same copy after it is returned and borrowed again?

Correct! Exercise 05B: B — one `Library Item` can be associated with many `Borrowing Transaction` records over time. ✅

You're now seeing both sides of the relationship.

## Why this is a one-to-many relationship

Consider physical item `I001`, a copy of Clean Code.

## Library Item: I001

Clean Code · One physical copy

Borrowing history over its lifetime

Transaction 1

Maria · Borrowed and returned

Transaction 2

John · Borrowed later

The item ID stays `I001` throughout. Each time the item is borrowed, the system creates a new transaction rather than overwriting the previous one.

So we have two one-to-many relationships:

- Member → Borrowing Transaction: one member can have many transactions.
- Library Item → Borrowing Transaction: one item can have many transactions over its lifetime.

An important restriction applies: the same physical item can have only one active borrowing transaction at a time. It cannot be borrowed again until the current transaction is returned and closed.

## Exercise 05C — Can a transaction involve multiple items?

Let's test one more important design decision.

Maria borrows three items at once. Our requirements say that each borrowing event needs its own dates and late-fee calculation.

Should we create:

A. One transaction containing all three items, with one shared due date and return date.

B. Three separate transactions, one per item, so each item has its own due date, return date, and late-fee calculation.

Check my answer

Hint: What if Maria returns two books on time but returns the magazine late? Which design lets the system track that accurately?

Once we finish this, we'll review the complete set of relationships before documenting the domain model.

Correct! Exercise 05C: B — create three separate borrowing transactions, one for each item. ✅

This matches our library system requirements, especially the rules for borrowing history, due dates, returns, and late fees.

## Why separate transactions are better

Suppose Maria borrows two books and one magazine on the same day.

Transaction 1 — Clean Code

Returned on time

Late fee: ₱0

Transaction 2 — Java Basics

Returned on time

Late fee: ₱0

Transaction 3 — Magazine

Returned 3 days late

Late fee: 3 × ₱5 = ₱15

If we used one transaction for all three items, a single return date would not accurately describe when each item was returned. We'd need extra complexity to handle the different dates and fees.

With separate transactions, each item has its own borrowing history. That's simpler and aligns with the requirements we've already established.

## Stage 02 — Exercise 05 review

We have identified these relationships:

| Relationship                         | Rule                                                                                       |
| ------------------------------------ | ------------------------------------------------------------------------------------------ |
| Member → Borrowing Transaction       | One member can have many transactions. Each transaction belongs to one member.             |
| Library Item → Borrowing Transaction | One item can have many transactions over its lifetime. Each transaction involves one item. |
| Borrowing Transaction → Library Item | Each transaction concerns exactly one physical item.                                       |
| Active borrowing                     | A physical item can have only one active borrowing transaction at a time.                  |

These rules describe the relationships between our three core concepts without introducing unnecessary concepts.

## Exercise 05D — Check your understanding

One final question before we document the domain model.

Suppose a member has never borrowed anything yet. Should the system still allow that member to exist in the system?

A. No. A member must have at least one borrowing transaction to be registered.

B. Yes. A member can exist without any borrowing transactions; borrowing is optional for that member.

C. No. Every member must borrow at least one item immediately after registration.

Check my answer

Hint: Our requirements let staff register a member before that member borrows anything. Think about what this means for the minimum number of transactions a member can have.

Correct! Exercise 05D: B — a member can exist without any borrowing transactions. ✅

Your answer matches our requirements: staff can register a member before that person borrows anything.

## What this means for the domain model

A relationship does not always mean that both sides must have an associated record immediately.

For our library system:

- A `Member` can have zero or many borrowing transactions.
- Every `Borrowing Transaction` must belong to exactly one member.
- Every `Borrowing Transaction` must involve exactly one library item.
- A `Library Item` can have zero or many borrowing transactions over its lifetime.

For example, a newly registered member might look like this:

Member: M003

Status: Active

Borrowing Transactions

None yet — and that's perfectly valid.

We describe the relationship from `Member` to `Borrowing Transaction` as one-to-zero-or-many. This is often written as `1` to `0..*` in a domain model.

The reverse relationship is different: every borrowing transaction must have a member. A transaction without a member would leave the system unable to identify who borrowed the item.

## Stage 02 roadmap update

Exercise 03 — Identify domain concepts

Completed: Member, Library Item, Borrowing Transaction.

Exercise 04 — Identify concept attributes

Completed: identified the key information for all three concepts and distinguished attributes from relationships and calculated values.

Exercise 05 — Identify relationships

Completed: established the relationships, borrowing-history rules, and optional borrowing for members.

Next: Exercise 06 — Document the domain model

We'll put our decisions into `docs/design/domain-model.md`, review it against the requirements, and only then mark Stage 02 complete.

## Before we document it

You've already done the important reasoning. We have three concepts, their main attributes, and their relationships. Next, we'll turn those decisions into a clear document—not Java classes yet.

One final check: Can a `Library Item` have zero borrowing transactions?

For example, a brand-new book has just been added to the catalog and has never been borrowed. Would it still be a valid library item?

Exactly right! ✅ A newly added book can exist in the library without ever having been borrowed.

This means:

- One `Library Item` can have zero or many borrowing transactions (`0..*`).
- Every borrowing transaction must involve exactly one library item.

For example, a newly registered book:

- Item ID: `I005`
- Title: `Clean Code`
- Type: `Book`
- Status: `Available`
- Borrowing transactions: `0`

It is a perfectly valid library item.

## Stage 02 — Domain Modeling

Exercises 03–05 completed

We've established our three core concepts, their attributes, and their relationships.

Our next step is Exercise 06 — Document the Domain Model.

We'll create:

`docs/design/domain-model.md`

The document will contain:

1. Domain overview
2. Core concepts and their purposes
3. Attributes of each concept
4. Relationships and cardinalities
5. Important business rules
6. Design decisions and exclusions

We'll draft it together, review each section, and you'll save and commit it when you're satisfied.

Let's begin with Section 1: Domain Overview.

I'll provide a draft based on the requirements we've already agreed on, and you can review it before we move forward.

Let's proceed with Stage 02 — Domain Modeling, Exercise 06: Document the Domain Model.

We'll build `docs/design/domain-model.md` section by section. I'll prepare each draft using the decisions we've already made, explain why it belongs in the document, and let you review it before we continue.

No Java code yet. We're documenting the real-world concepts and rules our software needs to represent.

## Section 1 — Domain Overview

The domain overview explains what real-world problem our software represents and identifies its main concepts.

Here is the proposed draft:

# Domain Model

## 1. Domain Overview

The Library Management System is designed to help library staff manage library items, registered members, and borrowing transactions.

The system focuses on maintaining accurate records of physical library items, including books and magazines, tracking their availability, and recording borrowing and return activities.

The domain consists of three core concepts:

- **Member** — Represents a registered person who can borrow library items.
- **Library Item** — Represents an individual physical book or magazine managed by the library.
- **Borrowing Transaction** — Represents one borrowing event involving a member and a specific library item.

These concepts work together to support catalog management, member management, borrowing records, return tracking, and overdue fee calculations.

## Why this section is important

Notice three decisions reflected in the draft:

1. Physical items: We manage individual copies, not just book titles. Two copies of the same book have separate identities.
2. Separate borrowing records: Every borrowing event is recorded independently to preserve history.
3. Three core concepts: We focus on the concepts required by our current Version 1 requirements rather than introducing unnecessary concepts.

## Your review

Before we move to Section 2, read the draft and tell me:

Does this accurately describe the purpose and scope of our Library Management System?

You can approve it or point out anything you think should be changed.

Approved! ✅ Section 1 — Domain Overview is accepted.

Next, we'll document the three core concepts and their attributes.

## Section 2 — Core Domain Concepts

Here is the proposed draft based on our completed exercises.

## 2. Core Domain Concepts

### 2.1 Member

Represents a person registered in the library system who is eligible to borrow library items.

**Attributes:**

- `memberId` — Unique identifier assigned to each member.
- `name` — Full name of the registered member.
- `status` — Indicates whether the member is active or inactive.

A member can exist in the system without having any borrowing transactions. An inactive member cannot start new borrowing transactions.

### 2.2 Library Item

Represents an individual physical book or magazine managed by the library.

**Attributes:**

- `itemId` — Unique identifier assigned to each physical library item.
- `title` — Title of the book or magazine.
- `itemType` — Identifies whether the item is a book or magazine.
- `status` — Indicates whether the item is available, borrowed, or retired.

Each physical copy has its own unique identifier, even when multiple copies share the same title.

### 2.3 Borrowing Transaction

Represents one borrowing event involving exactly one member and one physical library item.

**Information associated with the transaction:**

- `borrowDate` — Date the item was borrowed.
- `dueDate` — Date the item must be returned.
- `returnDate` — Actual date the item was returned; remains unset while the item is still borrowed.

Each borrowing transaction preserves its own history. A member borrowing multiple items creates a separate transaction for each item.

Late fees are calculated using the transaction's due date, return date (or current date for an active borrowing), and the applicable late-fee rule. A separate Late Fee domain concept is not required for Version 1.

## Important modeling distinction

Notice that I used "Information associated with the transaction" rather than simply "Attributes" for its member and library item.

That's intentional:

- `borrowDate`, `dueDate`, and `returnDate` describe the transaction itself.
- `Member` and `Library Item` are connected concepts.

We'll document those connections in the next section.

Your review: Does Section 2 accurately represent the three concepts and the information our system needs to maintain?

Take your time. We won't proceed to Section 3 until you approve this one.

Approved! ✅ Section 2 — Core Domain Concepts is accepted.

You've now documented all three core concepts and their important information.

## Section 3 — Relationships and Cardinalities

This section explains how our three concepts connect and how many records can be associated with one another.

Based on Exercises 05A–05D, here's the proposed draft.

## 3. Relationships and Cardinalities

### 3.1 Member and Borrowing Transaction

- One member can have zero or many borrowing transactions.
- Each borrowing transaction must belong to exactly one member.

**Cardinality:** Member `1` → Borrowing Transaction `0..*`

### 3.2 Library Item and Borrowing Transaction

- One library item can have zero or many borrowing transactions throughout its lifetime.
- Each borrowing transaction must involve exactly one library item.

**Cardinality:** Library Item `1` → Borrowing Transaction `0..*`

### 3.3 Borrowing Transaction Rules

- Each transaction represents the borrowing of exactly one physical library item.
- A member borrowing multiple items must have a separate transaction for each item.
- A physical library item can have only one active borrowing transaction at a time.
- A new borrowing transaction for an item can only be created after its previous active transaction has been returned and closed.

These relationships preserve borrowing history and allow each item to have its own due date, return date, and late-fee calculation.

## Understanding the relationships visually

Member

One member

1

0..\*

Borrowing Transaction

Each transaction belongs to one member and one item

0..\*

1

Library Item

One physical item

A quick way to remember:

- `1` means exactly one.
- `0..*` means zero or many.

For example, a newly registered member can have zero transactions. But a transaction cannot exist without a member.

## Your review

Before approving Section 3, consider this question:

Why do we say that a Library Item can have zero or many transactions, instead of exactly one transaction?

You can explain it in your own words. This is a review of your understanding, not another coding exercise.

Exactly! ✅ That's one important reason.

A newly registered library item has never been borrowed, so it starts with zero borrowing transactions.

There's another reason: the same physical item can be borrowed repeatedly throughout its lifetime.

For example:

1. Item `I001` is added — zero transactions.
2. Maria borrows it — transaction 1.
3. Maria returns it.
4. John borrows it — transaction 2.
5. John returns it.

The item now has two historical transactions, but it is still the same physical item with ID `I001`.

That's why the relationship is `0..*` — zero or many.

Section 3 approved

## Next: Section 4 — Business Rules

We'll document the rules that govern how our concepts behave together.

These include:

- 14-calendar-day borrowing period.
- ₱5 late fee per overdue calendar day per item.
- No renewals in Version 1.
- Only active members can borrow.
- Only available, non-retired items can be borrowed.
- An item cannot have multiple active borrowing transactions.
- Borrowing history must be preserved.

I'll draft this section using our previously agreed requirements, then we'll review it together.

Let's continue! We're now working on Section 4 — Business Rules of `docs/design/domain-model.md`.

These rules are important because they define the conditions that our domain concepts must follow. They will later guide our Java class design and application logic.

## Section 4 — Business Rules

Here is the proposed draft based on the requirements we previously approved.

## 4. Business Rules

### 4.1 Member Rules

- Every registered member must have a unique member ID.
- A member can have either an active or inactive status.
- Only active members can start new borrowing transactions.
- A member can borrow multiple library items.
- A member cannot be marked inactive while they have active borrowing transactions.

### 4.2 Library Item Rules

- Every physical library item must have a unique item ID.
- Each item must be identified as either a book or a magazine.
- An item can have one of the following statuses:
  - Available
  - Borrowed
  - Retired
- Only available items can be borrowed.
- An item cannot be retired while it has an active borrowing transaction.
- A retired item cannot be borrowed again.
- Multiple physical copies of the same title must have separate item IDs.

### 4.3 Borrowing Transaction Rules

- Each borrowing transaction must involve exactly one member and one physical library item.
- Each borrowing event must have its own transaction record.
- Each item can have only one active borrowing transaction at a time.
- A new transaction for an item can only be created after its previous active transaction has been returned.
- Renewals are not allowed in Version 1.
- Borrowing transactions must preserve historical records, even after an item is returned.

### 4.4 Borrowing Period and Late Fee Rules

- The standard borrowing period is 14 calendar days.
- The due date is calculated by adding 14 calendar days to the borrow date.
- An item becomes overdue starting the calendar day after its due date.
- The late fee is ₱5 per overdue calendar day, per item.
- There is no grace period and no maximum late-fee limit.
- For an active overdue transaction, the fee is calculated through the current calendar date.
- For a returned item, the final fee is calculated through its actual return date.
- No borrowing fee is charged; only late fees apply.

### 4.5 Record Integrity Rules

- Borrowing history must remain available after an item is returned.
- A returned transaction must retain its borrow date, due date, and actual return date.
- An item's current status must be maintained separately from its borrowing history.
- Members and library items must not be permanently deleted when doing so would compromise existing borrowing records.

## Let's review an important rule

I want to check one detail before we approve the entire section.

Imagine:

- A member borrowed a book.
- The book is now overdue.
- The member has not returned it yet.
- Staff wants to mark that member as inactive.

Should the system allow staff to mark the member inactive immediately?

A. Yes. The member can become inactive even with an unreturned item.

B. No. The active borrowing transaction must be resolved first.

C. Yes, but the system should delete the borrowing transaction.

Check my reasoning

Hint: Remember our earlier requirement: members cannot be deactivated while they have active borrowing transactions. An overdue transaction is still active until the item is actually returned.

After this check, we'll review the remaining details and approve Section 4.

Correct! B — the active borrowing transaction must be resolved first. ✅

Your answer matches our previously approved requirements.

## Why B is correct

An overdue item is still considered borrowed until staff records its actual return.

For example:

1. Maria borrows Clean Code.
2. Its due date passes.
3. The item becomes overdue, and late fees accumulate.
4. Maria still hasn't returned it.
5. Staff attempts to mark Maria inactive.

The system must reject that action because Maria still has an active borrowing transaction.

Member: Maria

Active

Borrowing transaction

Overdue

Can member be deactivated?

No

The item must be returned and the transaction closed first.

Notice the important distinction:

- Overdue describes the transaction's condition.
- Active means the borrowing transaction has not been closed by a recorded return.

An overdue transaction is still active.

## Section 4 review

Business rule review passed

The proposed Section 4 accurately reflects our agreed rules, including:

- Member eligibility and deactivation restrictions.
- Item availability and retirement restrictions.
- Separate borrowing transactions.
- 14-day borrowing period.
- ₱5 late fee per overdue day.
- Preservation of historical records.

Section 4 is approved. You can add the proposed draft to your `domain-model.md`.

## Next: Section 5 — Design Decisions and Scope Boundaries

We'll document why we made certain choices and what we intentionally excluded from Version 1.

This prevents future developers (including you) from confusing planned features with requirements that the current system must implement.

I'll prepare the next draft for your review.

Let's continue with Stage 02 — Domain Modeling, Exercise 06: Document the Domain Model.

We've approved Sections 1–4. Now we'll document the decisions behind our model and clearly define what Version 1 will and won't include.

## Section 5 — Design Decisions and Scope Boundaries

## 5. Design Decisions and Scope Boundaries

### 5.1 Design Decisions

The following decisions guide the design of Version 1:

- **Console-based application:** The system will run in a Java console environment.
- **In-memory storage:** Records will be stored in memory. Data will not persist after the application closes.
- **Staff-managed borrowing:** Library staff will record borrowing and return transactions. Members will not initiate borrowing transactions through the system.
- **Separate user responsibilities:** Staff and members have different intended responsibilities. However, Version 1 will not implement login or authentication.
- **Shared borrowing rules:** Books and magazines will follow the same borrowing period and late-fee rules.
- **One transaction per physical item:** Each borrowed physical item will have its own borrowing transaction, even when a member borrows multiple items in one visit.
- **Calculated late fees:** Late fees will be calculated from transaction dates and the applicable fee rule rather than stored as a separate domain concept.
- **No staff domain concept:** Staff will be treated as an actor rather than a domain concept because Version 1 does not require staff accounts or records identifying which staff member processed a transaction.

### 5.2 Excluded from Version 1

The following features are outside the initial project scope and may be considered for future versions:

- Database integration and permanent file storage.
- Login, authentication, and role-based access enforcement.
- Member-initiated borrowing and online reservations.
- Payment processing.
- Notifications and reminders.
- Borrowing renewals.
- Multiple library branches.
- Different borrowing rules for books and magazines.
- Maximum borrowing limits.
- Tracking which staff member processed each transaction.

These boundaries keep Version 1 focused on the core library operations: managing members and physical items, recording borrowing and returns, preserving transaction history, and calculating late fees.

### One important design clarification

There's one detail I want you to review carefully:

We have member use cases such as viewing currently borrowed items and checking overdue fees, but we also decided not to implement login or authentication.

That means Version 1 can describe these as intended member capabilities, but it cannot securely verify that someone viewing the information is the actual member.

This is acceptable as a scope limitation, provided we document it clearly.

Do you agree with this clarification and the rest of Section 5? We won't move to the final review until you've approved it.&#x20;

Section 5 approved

Great! That completes the five main sections of our domain model document.

## Next: Section 6 — Domain Model Completion Review

Before we mark Stage 02 complete, we'll perform a final review to ensure:

1. All three domain concepts are documented.
2. Their attributes and relationships are correct.
3. Cardinalities match the borrowing rules.
4. Business rules are consistent with the requirements.
5. Design decisions and Version 1 boundaries are clear.

We'll also check for contradictions, especially around member access without authentication.

Your next task: Review the complete `docs/design/domain-model.md` after adding Section 5. Tell me when you've finished, and we'll do the final review together.

Let's perform the final review of Stage 02 — Domain Modeling.

The goal isn't to add more features. It's to verify that our domain model accurately represents the requirements we've already agreed on.

## Final review checklist

| Review area      | What we need to verify                                               |
| ---------------- | -------------------------------------------------------------------- |
| Domain concepts  | Member, Library Item, Borrowing Transaction                          |
| Attributes       | IDs, names, statuses, titles, item types, and transaction dates      |
| Relationships    | Each transaction belongs to one member and one physical item         |
| Cardinalities    | One member/item can have zero or many transactions                   |
| Borrowing rules  | One active transaction per item; 14-day period                       |
| Late fees        | ₱5 per overdue calendar day, per item                                |
| Record integrity | Returned transactions remain in history                              |
| Scope boundaries | Console-based, in-memory, staff-managed borrowing, no authentication |

## Review result

Most of our model is consistent with the requirements. However, I found one improvement before we declare it complete.

### Missing attribute: `transactionId`

Our `Borrowing Transaction` currently records:

- `borrowDate`
- `dueDate`
- `returnDate`
- Associated `Member`
- Associated `Library Item`

But it doesn't have its own unique identifier.

Consider this scenario:

1. Maria borrows Book A.
2. Maria returns Book A.
3. Maria borrows Book A again.

Those are two separate transactions involving the same member and item. Giving each transaction a unique ID makes it easier to identify, retrieve, and maintain each historical record.

Recommended addition to Section 2.3:

\- `transactionId` — Unique identifier assigned to each borrowing transaction.

This doesn't change our relationships or business rules. It simply gives every borrowing event its own identity.

Do you approve adding `transactionId` to the Borrowing Transaction concept?

Approved

Good decision. Add this attribute to Section 2.3 — Borrowing Transaction:

```
- `transactionId` — Unique identifier assigned to each borrowing transaction.
```

### Final review result

With that addition, our domain model now accounts for:

- Three clearly defined domain concepts.
- Their attributes and unique identifiers.
- Member-to-transaction and item-to-transaction relationships.
- Correct cardinalities and borrowing constraints.
- Transaction history and late-fee calculations.
- Version 1 design decisions and scope boundaries.

Stage 02 — Domain Modeling complete

## Before committing

Update `docs/design/domain-model.md`, then save it.

Suggested commit:

```
git add projects/phase-02-object-oriented-programming/library-management-system/docs/design/domain-model.md

git commit -m "docs(library-domain): document domain model"

git push origin main
```

Once you've pushed it, share your latest commit output. Then we'll officially close Stage 02 and preview Stage 03 — Class Design, where we'll begin translating our domain concepts into Java class responsibilities—still without rushing into implementation.&#x20;

Congratulations! Stage 02 — Domain Modeling is complete. Now let's begin the next stage of your Library Management System project.

# Stage 03 — Class Design



Ready to begin

Design only — no Java code yet



## 1. Stage objective

Our goal is to translate the three domain concepts from `domain-model.md` into a clear Java class design.

By the end of this stage, you'll understand:

- Which Java classes the system needs.
- What responsibility belongs to each class.
- What data each class should own.
- What methods each class should provide.
- How classes should collaborate without taking on responsibilities that don't belong to them.

## 2. Stage roadmap

We'll work through four exercises:

1. Exercise 07 — Identify Classes

   Determine which domain concepts should become Java classes and whether additional supporting classes are necessary.
2. Exercise 08 — Define Class Responsibilities

   Decide what each class is responsible for. We'll document this in `docs/design/class-responsibilities.md`.
3. Exercise 09 — Define Class Data and Methods

   Identify fields, methods, and appropriate ownership. We'll document this in `docs/design/class-design.md`.
4. Exercise 10 — Review the Class Design

   Check responsibilities, encapsulation, relationships, and whether any class is doing too much.

Expected deliverables

```
docs/
└── design/
    ├── domain-model.md
    ├── class-responsibilities.md
    └── class-design.md
```

We will not write Java implementation code until the design is reviewed and Stage 03 is complete.

## 3. Exercise 07 — Identify Classes

Let's start with what we already know.

Our domain model contains three concepts:

| Domain concept        | What it represents          |
| --------------------- | --------------------------- |
| Member                | A registered library member |
| Library Item          | A physical book or magazine |
| Borrowing Transaction | One borrowing event         |

A common beginner mistake is assuming that every domain concept automatically becomes exactly one Java class, or that every feature needs its own class.

Instead, we'll examine what responsibilities the system needs.

### Worked example

Suppose we have a `Member` class.

It represents a registered member and owns information such as:

- Member ID
- Name
- Status

It makes sense for this concept to become a Java class because the system needs to create, identify, and manage individual member objects.

Now let's apply that reasoning.

### Your first exercise

Consider the following three responsibilities:

1. Store and manage library item information.
2. Record borrowing and return transactions.
3. Calculate late fees using borrowing dates and the late-fee rule.

Question: Which of these responsibilities do you think should belong to an existing class, and which might need a separate supporting class?

Don't worry about getting it perfect. Explain your reasoning, and we'll review your design together before moving forward.&#x20;

You're thinking in the right direction by connecting `Member` with borrowing transactions. Remember, however, that association and responsibility are different things.

A `Member` is associated with a `BorrowingTransaction` because each transaction records which member borrowed an item.

But that doesn't necessarily mean the `Member` class should be responsible for recording and managing the entire transaction.

Let's examine the three responsibilities one at a time.

### 1. Store and manage library item information

Which existing domain concept represents an individual physical book or magazine?

### 2. Record borrowing and return transactions

We know a borrowing transaction involves one member and one library item.

Should the `Member` class manage the transaction itself, or should `BorrowingTransaction` represent that event?

### 3. Calculate late fees

The calculation uses the transaction's due date, return date (or current date), and the ₱5 daily fee rule.

Should this calculation belong to `BorrowingTransaction`, or should we consider a separate supporting class?

Let's focus on responsibility 2 first: Who should own the borrowing transaction—the `Member` class or the `BorrowingTransaction` class? Why?

Exactly! Your reasoning is correct. Let's make it a little more precise:

The `BorrowingTransaction` class should own the borrowing and return records because it represents one specific borrowing event and is responsible for maintaining the information associated with that event.

For example, Maria can borrow the same book twice, but each borrowing event must have its own transaction record.

That is why we don't make `Member` responsible for managing the transaction details.

Responsibility 2 understood

### Now let's examine responsibility 1

Store and manage library item information.

Which class should own this responsibility?

A. `Member`

B. `LibraryItem`

C. `BorrowingTransaction`

Choose one and explain why.

Correct! B. `LibraryItem`.

Why? Because `LibraryItem` represents an individual physical book or magazine. It should own information that describes and identifies that item, such as:

- `itemId`
- `title`
- `itemType`
- `status`

For example, when staff updates a book's title or retires a physical copy, that responsibility belongs to `LibraryItem`, not `Member` or `BorrowingTransaction`.

Responsibility 1 understood

### Responsibility 3 — Calculate late fees

Now let's consider the final responsibility.

The late-fee calculation needs:

- Transaction's `dueDate`
- Transaction's `returnDate` (or current date if not returned)
- Daily fee of ₱5

Which design do you prefer?

A. Put the late-fee calculation inside `BorrowingTransaction`, because it already owns the dates needed for the calculation.

B. Create a separate supporting class, such as `LateFeeCalculator`, to handle the calculation.

There isn't necessarily one universally correct answer. Think about which design would make responsibilities clearer and easier to maintain.

Good choice! Option B — `LateFeeCalculator` is a reasonable design.

Let's understand why.

`BorrowingTransaction` is responsible for maintaining borrowing records, while `LateFeeCalculator` is responsible for calculating the fee.

This separates two responsibilities:

| Class                  | Responsibility                                                      |
| ---------------------- | ------------------------------------------------------------------- |
| `BorrowingTransaction` | Maintains borrowing dates and transaction records                   |
| `LateFeeCalculator`    | Calculates late fees using transaction dates and the daily fee rule |

For example:

- `BorrowingTransaction` knows the due date is October 20.
- `LateFeeCalculator` determines that the item was returned October 23.
- It calculates 3 overdue days × ₱5 = ₱15.

One important distinction: `LateFeeCalculator` is a supporting class, not a new core domain concept. We are introducing it to organize the system's responsibilities.

## Exercise 07 — First design draft

Our current proposed classes are:

| Class                  | Type       | Main responsibility                     |
| ---------------------- | ---------- | --------------------------------------- |
| `Member`               | Core       | Represents registered members           |
| `LibraryItem`          | Core       | Represents physical books and magazines |
| `BorrowingTransaction` | Core       | Represents individual borrowing events  |
| `LateFeeCalculator`    | Supporting | Calculates overdue fees                 |

### Concept check

Suppose we change the late-fee rule from ₱5 to ₱10 per overdue day.

Why might having a separate `LateFeeCalculator` make this change easier to maintain?

Explain in your own words.

Excellent! That's the main idea. Your reasoning is correct.

A separate `LateFeeCalculator` makes the system easier to maintain because changes to the late-fee calculation can be handled in one place without unnecessarily modifying the responsibilities of `Member`, `LibraryItem`, or `BorrowingTransaction`.

This is an example of separation of concerns: each class focuses on a specific responsibility.

One small clarification: changing the fee rule might still affect other parts of the system if they depend on the calculation, but keeping the calculation centralized reduces unnecessary changes.

Concept check passed

## Exercise 07 — Final class identification

Our proposed class list is:

| Class                  | Classification    |
| ---------------------- | ----------------- |
| `Member`               | Core domain class |
| `LibraryItem`          | Core domain class |
| `BorrowingTransaction` | Core domain class |
| `LateFeeCalculator`    | Supporting class  |

Before we finalize this exercise, one more design question:

Should `Book` and `Magazine` be separate classes that inherit from `LibraryItem`, or should we keep one `LibraryItem` class with an `itemType` attribute?

Remember, our current requirements say books and magazines follow exactly the same borrowing rules.

What would you choose, and why?

Good thinking. You're considering how the system might evolve, which is an important part of software design.

I agree with your conclusion: we don't need `Book` and `Magazine` subclasses yet based on the current requirements.

Let's clarify two points in your reasoning.

1. Late fees: Since books and magazines follow the same late-fee rules, inheritance isn't currently necessary for calculating fees.
2. Description or item-specific information: This could justify subclasses later if books and magazines eventually need different attributes or behavior.

For example:

| Book-specific information | Magazine-specific information |
| ------------------------- | ----------------------------- |
| Author                    | Issue number                  |
| ISBN                      | Publication date              |
| Publisher                 | Volume number                 |

These differences could eventually make separate subclasses useful.

## Exercise 07 — Proposed final design

## Core and supporting classes

Core domain class

Member

Represents registered library members.

Core domain class

LibraryItem

Represents physical books and magazines, distinguished by `itemType`.

Core domain class

BorrowingTransaction

Maintains individual borrowing and return records.

Supporting class

LateFeeCalculator

Calculates overdue fees.

Future possibility: Introduce `Book` and `Magazine` subclasses if their attributes or behaviors become meaningfully different.

### Final concept check

Why are we choosing one `LibraryItem` class for Version 1 instead of creating `Book` and `Magazine` subclasses immediately?

Explain using the idea of avoiding unnecessary complexity. After that, we'll finalize Exercise 07 and document our class identification.

Exactly! That's the correct reasoning.

We don't need separate `Book` and `Magazine` subclasses yet because both currently share the same attributes, borrowing behavior, and business rules.

Creating subclasses without meaningful differences would introduce unnecessary complexity.

This reflects an important software-design principle:

Don't add complexity until the requirements justify it.

Exercise 07 — Complete

## Exercise 07 — Finalized class list

| Class                  | Classification | Responsibility                          |
| ---------------------- | -------------- | --------------------------------------- |
| `Member`               | Core           | Represents registered members           |
| `LibraryItem`          | Core           | Represents physical books and magazines |
| `BorrowingTransaction` | Core           | Maintains borrowing and return records  |
| `LateFeeCalculator`    | Supporting     | Calculates late fees                    |

Future subclasses `Book` and `Magazine` remain possible if their requirements become meaningfully different.

## Commit guide

After documenting this decision in your project notes, use:

```
git add projects/phase-02-object-oriented-programming/library-management-system/

git commit -m "docs(library-design): identify core and supporting classes"

git push origin main
```

## Next: Exercise 08 — Define Class Responsibilities

We'll examine each class individually and decide:

- What information it owns.
- What actions it performs.
- What responsibilities it must not take over from other classes.

We'll create `docs/design/class-responsibilities.md`.

Before we start: Save and commit Exercise 07, then share your latest commit output. We'll review it before moving forward.&#x20;

Great! Let's begin Exercise 08 — Define Class Responsibilities.

Our goal is to create:

`docs/design/class-responsibilities.md`

We'll document each class's responsibilities and boundaries. We'll work through them one at a time so you understand why each responsibility belongs to a particular class.

## 1. Document introduction

Let's start with this section.

# Class Responsibilities

## 1. Purpose

This document defines the responsibilities of each class in the Library Management System.

Each class should have a clear purpose and should manage only the information and behavior related to that purpose.

The goal is to establish clear separation of responsibilities, reduce unnecessary dependencies, and make the system easier to maintain and extend.

## 2. Identified Classes

The system will initially contain the following classes:

| Class                  | Classification    |
| ---------------------- | ----------------- |
| `Member`               | Core domain class |
| `LibraryItem`          | Core domain class |
| `BorrowingTransaction` | Core domain class |
| `LateFeeCalculator`    | Supporting class  |

## 2. First class — `Member`

Let's use the same reasoning process for every class.

From our domain model, `Member` owns:

- `memberId`
- `name`
- `status`

It represents a registered person in the library system.

Its responsibilities should include managing its own member information and maintaining its active/inactive status.

However, it should not calculate late fees or manage the borrowing and return process.

### Your turn

Imagine staff wants to mark a member as inactive.

Which class should be responsible for managing that member's status?

A. `Member`

B. `BorrowingTransaction`

C. `LateFeeCalculator`

Choose one and explain why. We'll use your reasoning to write the first class-responsibility section.

Correct! A. `Member`.

Your reasoning is right: `Member` owns its member information, including its ID, name, and status. Therefore, managing its own status belongs to that class.

One important distinction: library staff may initiate the action to deactivate a member, but the `Member` object is responsible for maintaining its status.

This is an example of encapsulation: an object manages its own data rather than allowing unrelated classes to change it freely.

## Section 3.1 — Member

Here's our proposed documentation.

### 3.1 Member

**Purpose:**

Represents a registered person in the library system.

**Data owned:**

- `memberId`
- `name`
- `status`

**Responsibilities:**

- Maintain its unique member ID.
- Store and manage the member's name.
- Maintain the member's active or inactive status.
- Support status changes when permitted by the system's business rules.

**Responsibility boundaries:**

- Does not manage borrowing transactions.
- Does not calculate late fees.
- Does not manage library item information.

### Next: `LibraryItem`

Imagine staff wants to retire a physical book because it is damaged.

Which class should own the responsibility of maintaining that item's status?

A. `Member`

B. `LibraryItem`

C. `BorrowingTransaction`

Explain your choice.

Correct! B. `LibraryItem`.

The `LibraryItem` class owns its information and status, so it should be responsible for maintaining whether an item is:

- Available
- Borrowed
- Retired

Staff may request that an item be retired, but the item's status belongs to the `LibraryItem` object.

There's also an important business rule: an item cannot be retired while it has an active borrowing transaction.

## Section 3.2 — LibraryItem

Add this section to your document:

### 3.2 LibraryItem

**Purpose:**

Represents an individual physical book or magazine managed by the library.

**Data owned:**

- `itemId`
- `title`
- `itemType`
- `status`

**Responsibilities:**

- Maintain its unique item ID.
- Store and manage the item's title and type.
- Maintain the item's current status.
- Support status changes when permitted by the system's business rules.

**Responsibility boundaries:**

- Does not manage member information.
- Does not record borrowing transaction history.
- Does not calculate late fees.

## Next: `BorrowingTransaction`

Consider this scenario:

A member borrows a book on October 1. The due date is October 15, and the book is returned on October 18.

Which class should own and maintain these dates?

A. `Member`

B. `LibraryItem`

C. `BorrowingTransaction`

Why?

Exactly! C. `BorrowingTransaction`.

The transaction represents one specific borrowing event, so it owns the dates and preserves the history of that event.

For our example:

- `borrowDate` — October 1
- `dueDate` — October 15
- `returnDate` — October 18

If the same member borrows the same book again, a new transaction is created with its own dates.

## Section 3.3 — BorrowingTransaction

Add this section:

### 3.3 BorrowingTransaction

**Purpose:**

Represents one borrowing event involving exactly one member and one physical library item.

**Data owned:**

- `transactionId`
- `borrowDate`
- `dueDate`
- `returnDate`
- Associated `Member`
- Associated `LibraryItem`

**Responsibilities:**

- Maintain its unique transaction ID.
- Record the member and library item involved.
- Maintain the borrowing date and due date.
- Record the actual return date when the item is returned.
- Preserve borrowing history after an item is returned.
- Identify whether the transaction is still active or has been completed.

**Responsibility boundaries:**

- Does not manage member information.
- Does not manage library item details.
- Does not independently manage the library's late-fee policy.

## Next: `LateFeeCalculator`

Now consider this scenario:

A book is three days overdue. The daily late fee is ₱5.

The system needs to calculate:

\\[ 3 \times ₱5 = ₱15 \\]

Which class should own the calculation?

A. `BorrowingTransaction`

B. `LateFeeCalculator`

C. `LibraryItem`

Explain why you chose it.

Correct! B. `LateFeeCalculator`.

The `LateFeeCalculator` is responsible for calculating late fees. It uses the transaction's dates and the applicable late-fee rule.

This keeps the calculation separate from the classes that maintain member, item, and transaction information.

## Section 3.4 — LateFeeCalculator

Add this section:

### 3.4 LateFeeCalculator

**Purpose:**

Calculates late fees for overdue borrowing transactions.

**Data used:**

- Borrowing transaction's `dueDate`.
- Borrowing transaction's `returnDate`, or the current date if the transaction is still active.
- Daily late-fee rate of ₱5.

**Responsibilities:**

- Determine the number of overdue calendar days.
- Calculate the applicable late fee.
- Apply the ₱5 daily late-fee rule per item.
- Calculate fees through the current date for active overdue transactions.
- Calculate final fees through the actual return date for completed transactions.

**Responsibility boundaries:**

- Does not own borrowing transaction records.
- Does not manage member information.
- Does not manage library item information.
- Does not change transaction dates or item statuses.

## Exercise 08 — Responsibility review

We've now documented all four classes.

| Class                  | Main responsibility           |
| ---------------------- | ----------------------------- |
| `Member`               | Member information and status |
| `LibraryItem`          | Item information and status   |
| `BorrowingTransaction` | Borrowing and return records  |
| `LateFeeCalculator`    | Late-fee calculations         |

Before we finalize Exercise 08, let's test an important design principle.

### Concept check

Suppose `LateFeeCalculator` needs a member's name to calculate a late fee.

Should it directly manage or modify the `Member` object?

A. Yes, because the member is involved in the transaction.

B. No, because calculating late fees does not require managing member information.

Explain your answer.

Correct! B

`LateFeeCalculator` should calculate the final fee, using the member's discount as additional input.

Here's why:

1. `Member` provides information about the member's membership category.
2. `BorrowingTransaction` provides the borrowing and return dates.
3. `LateFeeCalculator` uses those inputs to calculate the final fee.

For example:

- Original late fee: ₱100
- Member discount: 50%
- Final late fee: ₱50

Notice that neither `Member` nor `BorrowingTransaction` needs to perform the calculation.

### Important design lesson

A class can use information from other classes without owning or modifying those classes.

This is an important part of designing maintainable software.

## Exercise 08 — Completed

Ready for approval

We've established these four class responsibilities:

| Class                  | Responsibility                |
| ---------------------- | ----------------------------- |
| `Member`               | Member information and status |
| `LibraryItem`          | Item information and status   |
| `BorrowingTransaction` | Borrowing and return records  |
| `LateFeeCalculator`    | Late-fee calculations         |

Next step: Exercise 09 — Review the domain model.

Before moving forward, have you documented Sections 3.1–3.4 in your `domain-model.md` file?

Excellent! Let's proceed.

# Stage 03 — Domain Modeling

## Exercise 09 — Review the Domain Model

We've documented the four main classes and their responsibilities. Now we need to verify that their relationships make sense before moving into actual Java class creation.

### Part 1 — Understanding relationships

Let's review the relationships in our Library Management System.

Proposed domain model

Member

Member information and status

Participates in

BorrowingTransaction

Borrowing and return records

Records the borrowing of

LibraryItem

Item information and status

LateFeeCalculator

Uses transaction information to calculate fees

Remember:

- One member can have multiple borrowing transactions.
- One library item can have multiple borrowing transactions over its lifetime.
- Each borrowing transaction belongs to one member and concerns one library item.
- The calculator uses transaction information but does not own transaction records.

### Part 2 — Concept check

Suppose a member borrows five different library items over several months.

How many `BorrowingTransaction` records should the system create?

A. One transaction because all five items belong to the same member.

B. Five transactions because each borrowed item should have its own borrowing record.

C. Two transactions because the member may borrow items on different dates.

Explain why you chose your answer.

Take your time. I want you to understand the relationship before we finalize the domain model.

Correct! B. Five separate `BorrowingTransaction` records.

Good job! Let's understand why.

Each borrowing transaction represents one specific borrowing event involving one library item.

For example, suppose Member `M001` borrows these items:

| Transaction ID | Member | Library Item        |
| -------------- | ------ | ------------------- |
| T001           | M001   | Clean Code          |
| T002           | M001   | Java Fundamentals   |
| T003           | M001   | National Geographic |
| T004           | M001   | Effective Java      |
| T005           | M001   | Software Design     |

Even though all five transactions belong to the same member, each item has its own:

- Borrowing date
- Due date
- Return date
- Transaction status
- Late fee (if applicable)

This is why we keep separate transaction records.

### Mentor insight

This design also makes it easier to:

- Track the borrowing history of each item.
- Calculate late fees independently.
- Identify which items are overdue.
- Preserve historical borrowing records.

## Exercise 09 — Part 3: Relationship understanding

One more question before we finalize the domain model.

Suppose a newly registered library item, `Clean Code`, has never been borrowed.

How many `BorrowingTransaction` records should it have?

A. Exactly one, because every library item must have a transaction.

B. Zero, because no borrowing has happened yet.

C. One empty transaction that will be completed later.

Explain your reasoning.

Correct! B — Zero transactions.

Exactly! A library item does not need a borrowing transaction just because it exists in the system.

A transaction is created only when an actual borrowing event happens.

### Why this matters

Consider these two situations:

Situation 1: Newly registered item

- Item: `Clean Code`
- Status: Available
- Borrowing transactions: 0

Situation 2: Previously borrowed item

- Item: `Clean Code`
- Status: Available
- Borrowing transactions: 2

The second item has two historical borrowing records, even though it is currently available.

This is why we preserve transaction history instead of deleting completed transactions.

### Important design concept

This relationship is called one-to-many:

- One `LibraryItem` can have zero or many `BorrowingTransaction` records.
- One `BorrowingTransaction` belongs to exactly one `LibraryItem`.

The same principle applies to `Member`: one member can have zero or many borrowing transactions.

## Exercise 09 — Completed

Ready for final review

You've demonstrated an understanding of:

1. Why each borrowed item gets its own transaction.
2. Why a library item can exist without a transaction.
3. Why historical transactions should be preserved.
4. How one-to-many relationships work.

### Next step: Exercise 10 — Domain Model Approval

Before we move to Stage 03 class creation, we'll consolidate the domain model into a final design.

Your next task: Open your `domain-model.md` and check whether it documents these relationships:

- `Member` → `BorrowingTransaction` (one-to-many)
- `LibraryItem` → `BorrowingTransaction` (one-to-many)
- `LateFeeCalculator` → uses `BorrowingTransaction` information for calculations

Have you already documented these three relationships?

Great! That means we've completed the main relationship decisions for our Library Management System.

Exercise 09 completed

## Exercise 10 — Final Domain Model Review

Before we begin creating Java classes, I want to review your actual domain model documentation.

Please paste the contents of your:

`docs/requirements/domain-model.md`

I'll review it against our decisions:

1. Four main classes and their responsibilities.
2. One-to-many relationships between `Member` and `BorrowingTransaction`.
3. One-to-many relationships between `LibraryItem` and `BorrowingTransaction`.
4. `LateFeeCalculator` as a separate supporting class.
5. Correct responsibility boundaries and preservation of transaction history.

I'll identify any design issues and explain the reasoning before approving the domain model.

We won't rush into coding. The goal is to make sure our design is solid before implementation.

Stage 03 — Domain Model Review
I've reviewed your complete domain-model.md.

First, excellent work. This is a substantial domain model, and you've gone beyond simply listing classes. You've documented business rules, relationships, constraints, and design decisions.

My assessment: Your domain model is very close to approval. I found a few things worth discussing before we finalize it.
1. Core domain concepts — Approved
Your three core domain concepts are appropriate:
Concept	Assessment
Member	Approved
LibraryItem	Approved
BorrowingTransaction	Approved

I also agree with your decision not to make Staff a domain concept in Version 1.

Staff is an actor interacting with the system. Since we're not maintaining staff accounts or staff records, a separate Staff class isn't currently necessary.
2. Relationships — Approved
Your cardinalities are correct.
- One Member can have zero or many borrowing transactions.
- One LibraryItem can have zero or many borrowing transactions.
- Each BorrowingTransaction belongs to exactly one member and one library item.
Your rule that each physical item can have only one active borrowing transaction is particularly important.

It prevents a library item from accidentally being borrowed by two members simultaneously.
3. Business rules — Approved
Your rules are consistent with our earlier decisions:
- 14-calendar-day borrowing period.
- ₱5 per overdue calendar day.
- No grace period.
- No maximum late fee.
- No renewals.
- Separate transaction records for each physical item.
- Preserve completed borrowing history.
I especially like this distinction:
An item's current status must be maintained separately from its borrowing history.

This is an important domain modeling decision.

For example, an item can currently be AVAILABLE while still having several historical borrowing transactions.

4. Three improvements before approval
These aren't major design failures. They're refinements that will make the model more complete.
Improvement A — Add transactionId
Your BorrowingTransaction currently has:
- borrowDate
- dueDate
- returnDate
However, it doesn't have a unique identifier.

I recommend adding:

- transactionId — Unique identifier assigned to each borrowing transaction.

Why?

Imagine a member has borrowed five items. Each transaction needs to be identifiable independently.

For example:
transactionId	memberId	itemId
T001	M001	I001
T002	M001	I002
T003	M001	I003

This will make it easier to retrieve, update, and manage individual transaction records.
Improvement B — Clarify LateFeeCalculator
There's one inconsistency between our design discussion and your documentation.

Earlier, we agreed to introduce LateFeeCalculator as a supporting class.

However, your current document says:
A separate Late Fee domain concept is not required for Version 1.

These statements aren't necessarily contradictory.

Here's the distinction:
- LateFee as a domain entity would represent a separately maintained record.
- LateFeeCalculator as a supporting class performs calculations using existing transaction information.
I recommend keeping LateFeeCalculator as a supporting class without introducing a separate LateFee entity.

Add this section after your existing Section 3.3:

3.4 LateFeeCalculator (Supporting Class)
- Calculates late fees using borrowing transaction dates.
- Applies the ₱5 daily late-fee rule.
- Calculates active overdue fees through the current date.
- Calculates completed transaction fees through the actual return date.
- Does not own or modify member, item, or transaction records.
This preserves our original design decision.
Improvement C — Maintain consistency between item status and transaction records
You already wrote:
An item's current status must be maintained separately from its borrowing history.

Good decision.

However, we should establish one additional rule:
- When a borrowing transaction is created, the item's status becomes BORROWED.
- When the item is returned, its status becomes AVAILABLE, unless it has been retired.
This ensures the item's current status remains consistent with its borrowing transactions.

5. One design decision worth keeping
I noticed you didn't include a status attribute in BorrowingTransaction.

That's perfectly reasonable.

We can determine whether a transaction is active or completed by checking returnDate:
if (returnDate == null) {
    // Transaction is active
} else {
    // Transaction is completed
}


This avoids maintaining two pieces of information that could contradict each other.

For example, a transaction shouldn't say COMPLETED while its returnDate is still empty.

I recommend keeping your current approach.

6. Your revision task
Before I approve the domain model, please make these three changes:
Domain model revision checklist
[ ] Add transactionId to BorrowingTransaction attributes.
[ ] Add Section 3.4 for LateFeeCalculator as a supporting class.
[ ] Add the item-status consistency rules to the business rules.
0 of 3 completed



Once you've updated the document, tell me "Revisions completed."

I'll perform the final review and, if everything is consistent, approve Stage 03's domain model.

Then we'll move toward creating our actual Java classes, where we'll apply the OOP concepts you've learned throughout Phase 02.

Excellent work. I've reviewed your updated Domain Model against the decisions we made during Stage 03.

Domain Model approved

You've successfully incorporated all three requested revisions:

1. `transactionId` — Each borrowing event now has its own unique identifier.
2. `LateFeeCalculator` — Its purpose, responsibilities, and boundaries are clearly defined. It calculates fees without owning transaction data.
3. Item status transitions — You've documented how an item's status changes during borrowing and returning.

### Review of your design

| Area                            | Evaluation                              |
| ------------------------------- | --------------------------------------- |
| Core domain concepts            | Clear and appropriate                   |
| Attributes                      | Complete for Version 1                  |
| Relationships and cardinalities | Correct                                 |
| Borrowing rules                 | Consistent with the agreed requirements |
| Late-fee responsibilities       | Well separated                          |
| Business rules                  | Clear and sufficiently detailed         |
| Scope boundaries                | Appropriate for a beginner OOP project  |

### One design detail to keep in mind

Your rule says:

- An item cannot be retired while it has an active borrowing transaction.
- When an item is returned, its status changes to `Available`, unless it has been retired.

These rules are compatible, although the retirement exception is currently redundant because your system doesn't allow an item to be retired while borrowed.

You don't need to change it. Just understand that the important status relationship is:

- `Available`: No active borrowing transaction exists.
- `Borrowed`: An active borrowing transaction exists.
- `Retired`: The item is no longer available for borrowing.

Also, good decision not to add a separate `status` attribute to `BorrowingTransaction`. We can determine whether a transaction is active by checking whether `returnDate` is unset.

## Next: Stage 03 — Class Design and Creation

Now we can move from identifying the domain concepts to translating them into Java classes.

We'll take this gradually:

1. Identify the Java classes we need.
2. Assign responsibilities to each class.
3. Identify attributes and data types.
4. Decide which relationships should appear in the Java code.
5. Begin implementing the classes one at a time.

Our first task will be identifying the classes—not writing code yet. I'll guide you through the reasoning so you can learn how to translate a domain model into an object-oriented design.

Your Stage 03 domain model is approved. We can now proceed to class design.

Let's begin Stage 03 — Class Design and Creation.

We'll work in small steps. I won't give you the complete implementation; you'll make the design decisions, and I'll review your reasoning before we move forward.
Stage 03 roadmap
Step	Task	Status
1	Identify the required Java classes	Current
2	Define each class's responsibilities	Pending
3	Identify attributes and data types	Pending
4	Define relationships between classes	Pending
5	Create the Java classes	Pending
6	Review the initial class design	Pending

Step 1 — Identify the required Java classes
Let's start with something familiar: your domain model already identifies the important concepts. We now need to translate those concepts into Java classes.

Here are our initial candidates:
Candidate class	Purpose
Member	Represents a registered library member.
LibraryItem	Represents an individual physical book or magazine.
BorrowingTransaction	Represents one borrowing event.
LateFeeCalculator	Calculates overdue fees using transaction dates.

Important design decision: Book and Magazine
You might be thinking:

"Shouldn't we create separate Book and Magazine classes?"

Remember inheritance from Topic 3.

We could design this:
          LibraryItem
           /      \
        Book    Magazine


However, let's look at our requirements:
- Books and magazines have the same borrowing period.
- They have the same late-fee rules.
- They follow the same availability rules.
- We haven't identified any unique attributes or behaviors for either type.
Creating separate subclasses right now might add complexity without providing a meaningful benefit.

Instead, we can represent both using LibraryItem and its itemType attribute.

For Version 1, that's our proposed design.

Your first design exercise
Before approving our initial class list, let's check your understanding.

Question 1: Why do you think BorrowingTransaction should be its own class instead of simply adding borrowDate, dueDate, and returnDate directly to Member?

Think about this scenario:

A member borrows three books. Each book has a different borrowing date, due date, and return date.

Explain how creating a separate BorrowingTransaction object helps us manage that situation.

Don't write Java code yet. Explain it in your own words, and I'll review your reasoning before we proceed.

Good! Your answer is correct, and you've identified an important OOP principle: a class should have a clear responsibility.

`Member` should hold information about the person, such as:

- `memberId`
- `name`
- `status`

Borrowing dates, however, describe a borrowing event, not the member themselves.

Let's take your reasoning one step further.

### Consider this scenario

A member named John borrows three books:

| Book   | Borrow date | Due date    |
| ------ | ----------- | ----------- |
| Book A | November 1  | November 15 |
| Book B | November 3  | November 17 |
| Book C | November 5  | November 19 |

If we put all these dates directly inside `Member`, what problem might we encounter when John borrows more books?

Follow-up question: How does creating a separate `BorrowingTransaction` object for each book solve that problem?

Try explaining it in your own words.

That's completely fine. This is actually an important skill we're trying to develop: learning how to reason about software design instead of guessing which class to create.

Let's slow down. I'll teach you a repeatable way to approach these questions.

## 1. Start with the responsibility of the class

Whenever you're deciding where information belongs, ask:

"What does this information describe?"

Let's apply that to our project.

| Information | What does it describe?  | Belongs to             |
| ----------- | ----------------------- | ---------------------- |
| Member ID   | A person                | `Member`               |
| Member name | A person                | `Member`               |
| Item title  | A physical library item | `LibraryItem`          |
| Borrow date | A borrowing event       | `BorrowingTransaction` |
| Due date    | A borrowing event       | `BorrowingTransaction` |
| Return date | A borrowing event       | `BorrowingTransaction` |

Notice something?

The dates don't describe John as a person. They describe what happened when John borrowed a particular book.

That's our first clue.

## 2. Think about what happens when the system grows

Imagine we store borrowing dates directly inside `Member`.

Initially, John borrows one book:

```
Member
├── memberId
├── name
├── borrowDate
├── dueDate
└── returnDate
```

Now John borrows another book.

We need another set of dates.

Then he borrows a third book.

We need another set.

The problem is that `Member` would need to keep adding borrowing-related information every time another borrowing event occurs.

This makes the `Member` class responsible for two different things:

1. Maintaining information about a person.
2. Maintaining the history of borrowing events.

We want to avoid mixing those responsibilities.

## 3. Introduce a separate object for each event

Instead, think of the relationship this way:

Member: John

One person, one member record.

Borrowing transactions

Transaction 001

Book A · November 1 · Due November 15

Transaction 002

Book B · November 3 · Due November 17

Transaction 003

Book C · November 5 · Due November 19

Each transaction is a separate record associated with John.

Now John can borrow 3, 10, or 100 books. We don't need to keep adding date fields to `Member`.

Each borrowing event gets its own `BorrowingTransaction` object.

## 4. Let's practice the reasoning together

I don't want you to memorize my explanation. I want you to learn how to arrive at the answer yourself.

Consider this question:

John returns Book A, but Books B and C are still borrowed.

Which information should change?

A. John's `Member` information.

B. Book A's `LibraryItem` information.

C. Book A's `BorrowingTransaction` information.

You can choose more than one if necessary.

Think about what actually happened: John returned a book. Which objects represent the person, the physical item, and the borrowing event?

Take your time. I'll guide you through your reasoning.

Good attempt! B is partially correct, but there's one more important object to consider.

Let's examine what happens when John returns Book A.

- `Member`: John is still the same member. His name, ID, and status haven't changed.
- `LibraryItem`: Book A's status changes from `Borrowed` to `Available`.
- `BorrowingTransaction`: Book A's transaction needs its `returnDate` recorded.

So the correct answer is B and C.

## Why both?

Think of them as two different records describing the same event:

| Object                 | What it records                             |
| ---------------------- | ------------------------------------------- |
| `LibraryItem`          | The book is now available.                  |
| `BorrowingTransaction` | The book was returned on a particular date. |

Here's the important distinction:

The LibraryItem tells us the item's current condition. The BorrowingTransaction tells us what happened to it.

This is why we separated these classes in our domain model.

## Your next reasoning exercise

Suppose John borrows Book A again next month.

Should the system:

A. Reuse the old `BorrowingTransaction` and overwrite its dates.

B. Create a new `BorrowingTransaction` while preserving the old one.

C. Add new borrowing dates directly to `Member`.

Which would you choose, and why?



Correct!

&#x20;B is the right choice.



And your answer demonstrates an important design principle: preserve historical records instead of overwriting them.

Let's understand why.

### Imagine John's borrowing history

John borrows Book A twice, on different occasions.

BorrowingTransaction 001

- Item: Book A
- Borrow date: November 1
- Due date: November 15
- Return date: November 12

  Completed

  BorrowingTransaction 002
- Item: Book A
- Borrow date: December 1
- Due date: December 15
- Return date: Not yet returned

  Active

If we reused the first transaction, we would overwrite its original dates and lose the history of John's first borrowing event.

By creating a new transaction, we preserve both events independently.

### What you've learned so far

You've reasoned through three important design principles:

1. Single responsibility: `Member` stores member information, not borrowing-event details.
2. Separate objects: Each borrowing event has its own `BorrowingTransaction`.
3. Historical preservation: Previous transactions should not be overwritten when an item is borrowed again.

These are exactly the kinds of decisions we want you to understand before writing Java code.

## One final question for Step 1

Based on our discussion, we have four proposed classes:

- `Member`
- `LibraryItem`
- `BorrowingTransaction`
- `LateFeeCalculator`

Do you agree that these four classes are sufficient for Version 1, without creating separate `Book` and `Magazine` classes? Why?

Use our earlier discussion about their shared borrowing rules to guide your answer.

Excellent! Your reasoning is correct.&#x20;

Step 1 approved



You identified the key reason: Books and magazines currently share the same requirements and behavior.

Both:

- Have borrowing transactions.
- Follow the same 14-day borrowing period.
- Follow the same ₱5-per-day late-fee calculation.
- Follow the same availability and return rules.

Creating separate `Book` and `Magazine` classes right now would add complexity without giving us additional functionality.

We can revisit inheritance if future requirements introduce different behaviors.

## Step 1 completed — Initial class identification

Our approved class list is:

| Class                  | Main responsibility                                    |
| ---------------------- | ------------------------------------------------------ |
| `Member`               | Maintain member information.                           |
| `LibraryItem`          | Maintain physical library-item information and status. |
| `BorrowingTransaction` | Record individual borrowing events.                    |
| `LateFeeCalculator`    | Calculate overdue fees.                                |

## Step 2 — Define class responsibilities

Now we'll examine each class individually.

Let's start with `Member`.

Consider this scenario:

A staff member registers a new library member. Later, that member borrows a book, returns it, and eventually becomes inactive.

Which of these responsibilities should belong to the `Member` class?

1. Store the member's ID and name.
2. Determine whether the member is active or inactive.
3. Calculate the late fee for borrowed books.
4. Record the borrowing and return dates.
5. Determine whether the member is eligible to start a new borrowing transaction.

Your task: Identify which responsibilities belong to `Member` and explain why.

Hint: Ask yourself whether each responsibility concerns the member's own information or belongs to another object we've already identified.
Correct! You selected 1, 2, and 5. All three belong to the Member class.

Let's review each one:
#	Responsibility	Evaluation
1	Store member ID and name	Member
2	Maintain active/inactive status	Member
3	Calculate late fees	Not Member
4	Record borrowing and return dates	Not Member
5	Determine borrowing eligibility	Member

Why are 3 and 4 excluded?
- 3 — Calculate late fees: This belongs to LateFeeCalculator.
- 4 — Record borrowing and return dates: This belongs to BorrowingTransaction.
Notice how you're separating responsibilities instead of putting everything into one class. That's an important OOP design skill.
Next: LibraryItem
Consider these possible responsibilities:
1. Store the item's ID and title.
2. Identify whether it is a book or magazine.
3. Maintain its availability status.
4. Calculate the member's overdue fee.
5. Determine whether the item can currently be borrowed.
6. Record the member's borrowing history.
Which numbers belong to LibraryItem?

Try answering using the same reasoning method.

Excellent! All four of your selected responsibilities are correct.&#x20;

4/4 correct



Let's review your answers:

| # | Responsibility                             | Belongs to             |
| - | ------------------------------------------ | ---------------------- |
| 1 | Store item ID and title                    | `LibraryItem`          |
| 2 | Identify book or magazine                  | `LibraryItem`          |
| 3 | Maintain availability status               | `LibraryItem`          |
| 4 | Calculate overdue fee                      | `LateFeeCalculator`    |
| 5 | Determine whether the item can be borrowed | `LibraryItem`          |
| 6 | Record borrowing history                   | `BorrowingTransaction` |

### Important distinction

You correctly selected number 5.

Why does checking borrowing eligibility belong to `LibraryItem`?

Because the item itself has a status:

- `Available` — can be borrowed.
- `Borrowed` — cannot be borrowed again.
- `Retired` — cannot be borrowed.

The `LibraryItem` can provide a method that checks whether its current status allows borrowing.

For example, later we might implement:

```
public boolean isAvailable() {
    return status == ItemStatus.AVAILABLE;
}
```

This is just an illustration, not an implementation task yet.

## Step 2 — Next class: `BorrowingTransaction`

Let's examine its responsibilities.

A borrowing transaction represents one borrowing event involving one member and one physical library item.

Which responsibilities should belong to `BorrowingTransaction`?

1. Store the transaction ID.
2. Store the borrow date.
3. Store the due date.
4. Store the return date.
5. Calculate the late fee.
6. Identify which member is involved.
7. Identify which library item is involved.
8. Change the library item's availability status.

Choose the numbers that belong to `BorrowingTransaction`.

Hint: Remember our distinction between recording what happened and calculating something based on that record.

Good work! You selected 1, 2, 3, 4, 6, 7, and 8.

You're almost entirely correct. Let's review one important distinction.
#	Responsibility	Evaluation
1	Store transaction ID	Correct
2	Store borrow date	Correct
3	Store due date	Correct
4	Store return date	Correct
5	Calculate late fee	Not this class
6	Identify the member involved	Correct
7	Identify the library item involved	Correct
8	Change the library item's availability status	Not its responsibility in our current design

Why is number 8 different?
BorrowingTransaction records the borrowing event. LibraryItem maintains its own current availability status.

For example:

When Book A is borrowed:
- BorrowingTransaction records the borrow date and due date.
- LibraryItem changes its status to BORROWED.
When Book A is returned:
- BorrowingTransaction records the return date.
- LibraryItem changes its status to AVAILABLE.
These changes happen as part of the same operation, but that doesn't mean one class should own both responsibilities.

We'll eventually decide which class or service coordinates those operations.
Step 2 — Final class: LateFeeCalculator
Let's test your understanding of this class.

Which responsibilities belong to LateFeeCalculator?
1. Store the member's name.
2. Determine the number of overdue calendar days.
3. Calculate the late fee using the ₱5 daily rate.
4. Store borrowing transaction records.
5. Use the due date and return date (or current date) for calculations.
6. Change the library item's status.
7. Return the calculated late-fee amount.
Choose the appropriate numbers and explain one of your choices.

Remember: LateFeeCalculator uses transaction information; it doesn't own that information.

Perfect! All four of your selected responsibilities are correct. 
4/4 correct

Let's review:
#	Responsibility	Belongs to
1	Store member's name	Not LateFeeCalculator
2	Determine overdue calendar days	Correct
3	Calculate late fee using ₱5 daily rate	Correct
4	Store transaction records	Not LateFeeCalculator
5	Use due date and return date/current date	Correct
6	Change item status	Not LateFeeCalculator
7	Return calculated late-fee amount	Correct

Your explanation should reflect this distinction:

LateFeeCalculator uses information from BorrowingTransaction to calculate a fee, but it doesn't own or modify the transaction.
Step 2 completed — Class responsibilities
Approved
Here's our agreed responsibility summary:
Class	Main responsibilities
Member	Member information, membership status, borrowing eligibility
LibraryItem	Item information, item type, availability, borrowing eligibility
BorrowingTransaction	Transaction ID, member, item, borrow date, due date, return date
LateFeeCalculator	Determine overdue days and calculate late fees

One important design decision remains for later: coordinating a borrowing or return operation so that the transaction and item status stay consistent. We won't assign that responsibility prematurely.

Step 3 — Identify attributes and Java data types
Now we move closer to writing Java code.

Let's start with Member.

Our domain model identifies three attributes:
Attribute	Meaning
memberId	Unique member identifier
name	Member's full name
status	Active or inactive

Your exercise
What Java data type would you choose for each attribute?

Choose from these familiar types:
- String
- int
- boolean
- double
For example, think about whether an ID is always used for mathematical calculations or simply for identification.

Give your answer in this format:
memberId =
name =
status =


Don't worry about getting everything right immediately. We'll reason through each choice together.

Good! Your choices are mostly correct. Let's review them individually.
Attribute	Your answer	Evaluation
memberId	int	Acceptable
name	String	Correct
status	boolean	Let's reconsider

1. memberId — int
An integer works if we use numeric IDs, such as 1001, 1002, and 1003.

However, IDs are identifiers, not quantities. We might eventually want IDs like MEM-001.

For Version 1, int is acceptable.
2. name — String
Correct. Names contain text, so String is appropriate.
3. status — boolean
This is a reasonable choice because there are only two possible states:
- true = Active
- false = Inactive
However, consider this:

When another developer reads member.isActive(), the meaning is clear. But if they see member.status, a boolean might be less descriptive.

Java also provides an enum type, which can explicitly represent named states.

For example:
enum MemberStatus {
    ACTIVE,
    INACTIVE
}


We can discuss whether to use this when implementing the class.
One question before we finalize
If we use boolean, what does false mean?

Would you be comfortable understanding false as inactive every time you read the code, or would you prefer the explicit ACTIVE and INACTIVE values?

Explain your preference.

That's the right learning attitude. I'll guide you toward good design decisions, explain why we choose them, and gradually help you make those decisions independently.

For our project, we'll use Java `enum` for `Member.status`, rather than `boolean`.

## Why `enum` is better here

Compare these two approaches:

Option A — Boolean

```
boolean active = true;
```

What does `true` mean? We need to remember that it means active.

Option B — Enum

```
MemberStatus status = MemberStatus.ACTIVE;
```

The meaning is explicit. Anyone reading the code can immediately understand the member's status.

We'll define:

```
enum MemberStatus {
    ACTIVE,
    INACTIVE
}
```

This also helps prevent accidentally assigning arbitrary text such as `"actve"` or `"disabled"`.

### Our approved Member attributes

| Attribute  | Java type      | Reason                                  |
| ---------- | -------------- | --------------------------------------- |
| `memberId` | `int`          | Numeric identifier for Version 1        |
| `name`     | `String`       | Stores the member's name                |
| `status`   | `MemberStatus` | Explicitly represents membership states |

Member attributes approved

## Next: LibraryItem attributes

Our domain model identifies four attributes:

| Attribute  | Meaning                         |
| ---------- | ------------------------------- |
| `itemId`   | Unique physical item identifier |
| `title`    | Book or magazine title          |
| `itemType` | Book or magazine                |
| `status`   | Available, borrowed, or retired |

Let's apply the same reasoning.

Your exercise: Choose the Java type for each attribute.

Available choices:

- `int`
- `String`
- `enum`

Use this format:

```
itemId =
title =
itemType =
status =
```

Remember: We can create separate enums for `itemType` and `status`, just as we did for `MemberStatus`.

Excellent! All four choices are correct. 
4/4 correct

You've also made a good design decision by choosing String for itemId.

Let's review why.
1. Review your choices
Attribute	Your answer	Evaluation
itemId	String	Correct
title	String	Correct
itemType	enum	Correct
status	enum	Correct

Why use String for itemId?
Consider these possible identifiers:
BK-001
BK-002
MG-001
MG-002


These are identifiers, not values we need to perform mathematical calculations on.

Using String gives us flexibility.
2. Define our enums
For item type:
enum ItemType {
    BOOK,
    MAGAZINE
}


For item status:
enum ItemStatus {
    AVAILABLE,
    BORROWED,
    RETIRED
}


Notice that we're using uppercase enum constants, which follows Java naming conventions.
Approved LibraryItem attributes
Attribute	Java type
itemId	String
title	String
itemType	ItemType
status	ItemStatus

LibraryItem attributes approved

3. Next: BorrowingTransaction attributes
Our domain model identifies these attributes:
Attribute	Meaning
transactionId	Unique transaction identifier
borrowDate	Date the item was borrowed
dueDate	Date the item must be returned
returnDate	Actual return date; unset while active

For this exercise, let's introduce one useful Java type: LocalDate.

LocalDate represents a calendar date without a time component.

For example:
LocalDate borrowDate = LocalDate.of(2026, 11, 3);


This is appropriate because our library rules use calendar days.
Your exercise
Choose the Java type for each attribute.

Available choices:
- String
- int
- LocalDate
Use this format:
transactionId =
borrowDate =
dueDate =
returnDate =


Hint: Think about which attributes identify a transaction and which represent actual calendar dates. Also consider how we can represent a return date that hasn't happened yet.

Good work! Your first three answers are correct. For returnDate, choose LocalDate, not int.

Let's review each one.
Attribute	Java type	Evaluation
transactionId	String	Correct
borrowDate	LocalDate	Correct
dueDate	LocalDate	Correct
returnDate	LocalDate	Correct

Why is returnDate also LocalDate?
Because it represents a calendar date, just like borrowDate and dueDate.

But there's an additional consideration: what happens if the item hasn't been returned yet?

Java allows an object reference to have the value null.

For example:
LocalDate returnDate = null;


This means no return date has been recorded yet.

Our design will use this rule:
- returnDate == null → Transaction is still active.
- returnDate != null → Transaction has been completed.
This is why we don't need another transaction status enum.
Approved BorrowingTransaction attributes
Attribute	Java type
transactionId	String
borrowDate	LocalDate
dueDate	LocalDate
returnDate	LocalDate (nullable)

BorrowingTransaction attributes approved

Next: Relationships between classes
Before we write Java code, we need to decide how our objects will reference one another.

For example, a borrowing transaction must know:
- Which member borrowed the item.
- Which physical library item was borrowed.
Your next question:

Should BorrowingTransaction store the member's entire information (member ID, name, status), or should it hold a reference to a Member object?

A. Store the member's individual attributes again.

B. Hold a reference to the existing Member object.

Think about avoiding duplicated information. Why might one choice be better?

Correct! B is the better design.&#x20;

Correct



You've identified an important OOP principle: reuse existing objects instead of duplicating their information.

## Why should we hold a `Member` reference?

Imagine John is registered in our system:

```
Member
├── memberId: "MEM-001"
├── name: "John"
└── status: ACTIVE
```

John borrows Book A. Instead of copying John's information into the transaction, we keep a reference to his existing `Member` object.

Conceptually:

```
BorrowingTransaction
├── transactionId
├── member ────────────> Member object (John)
├── libraryItem ──────> LibraryItem object (Book A)
├── borrowDate
├── dueDate
└── returnDate
```

Later, if John's name changes, we don't need to update every transaction containing a copied version of his name.

The transactions refer to the same member object.

## Approved relationship

Our `BorrowingTransaction` will have:

```
private Member member;
private LibraryItem libraryItem;
```

These are object references, not copies of the member or item information.

## Next exercise — Understanding cardinality in Java

Remember our domain model:

- One member can have zero or many borrowing transactions.
- Each borrowing transaction belongs to exactly one member.

Imagine John borrows three books.

Which design better represents this relationship?

A. The `Member` class stores only one `BorrowingTransaction` reference.

B. The `Member` class stores a collection of `BorrowingTransaction` objects.

C. Each `BorrowingTransaction` stores a collection of members.

Think about which option represents one member having multiple borrowing transactions.

Exactly right!&#x20;

Correct



B is the correct design because one member can have multiple borrowing transactions.

## Why use a collection?

Imagine John borrows three books. His `Member` object needs to be associated with all three transactions.

Conceptually:

```
Member (John)
    |
    | 1
    |
    | 0..*
    |
BorrowingTransaction
    ├── Transaction 001
    ├── Transaction 002
    └── Transaction 003
```

In Java, we can represent this using `List`.

For example:

```
private List<BorrowingTransaction> borrowingTransactions;
```

`List` allows us to store multiple transaction objects.

### An important design distinction

Our relationship works in both directions conceptually:

- `BorrowingTransaction` references one `Member`.
- `Member` can have many `BorrowingTransaction` objects.

However, we don't necessarily need to store both references in our implementation. Maintaining duplicate relationships can introduce synchronization problems.

We'll decide whether `Member` needs its own transaction list when we design the application services.

## Step 3 progress

Approved so far

We've identified:

- `Member` attributes and types.
- `LibraryItem` attributes and types.
- `BorrowingTransaction` attributes and types.
- References from `BorrowingTransaction` to `Member` and `LibraryItem`.
- One-to-many member-to-transaction relationship.

## Next question: LibraryItem relationship

Our domain model also says:

- One `LibraryItem` can have zero or many borrowing transactions throughout its lifetime.
- Each transaction involves exactly one `LibraryItem`.

If we wanted to retrieve the complete borrowing history of a particular book, what would be a suitable Java collection type to hold its transactions?

A. `String`

B. `List<BorrowingTransaction>`

C. `LocalDate`

Explain briefly why you chose your answer.

Correct! B — `List<BorrowingTransaction>` is the appropriate choice.&#x20;

Correct



Your reasoning is developing well. A single physical book can be borrowed many times throughout its lifetime, and each borrowing event must have its own transaction record.

For example:

```
LibraryItem: Book A
    |
    ├── Transaction 001
    ├── Transaction 002
    └── Transaction 003
```

In Java, this could be represented as:

```
private List<BorrowingTransaction> borrowingHistory;
```

### One important design consideration

Although this relationship makes sense, we don't necessarily need to store transaction lists in both `Member` and `LibraryItem`.

Our `BorrowingTransaction` already references both objects. We can retrieve borrowing history by searching the transaction collection maintained by the application.

We'll make that decision when we design the application structure.

## Step 3 — Progress

We've established the following:

| Class                  | Attributes / relationships                                                      |
| ---------------------- | ------------------------------------------------------------------------------- |
| `Member`               | `memberId`, `name`, `status`                                                    |
| `LibraryItem`          | `itemId`, `title`, `itemType`, `status`                                         |
| `BorrowingTransaction` | `transactionId`, `member`, `libraryItem`, `borrowDate`, `dueDate`, `returnDate` |
| `LateFeeCalculator`    | Uses transaction dates and the daily fee rate                                   |

## Next: LateFeeCalculator

One final data-design question.

Our late-fee rule is ₱5 per overdue calendar day.

Where should we define this daily rate?

A. Inside every `BorrowingTransaction` object.

B. Inside `LateFeeCalculator` as a shared constant.

C. Inside every `Member` object.

Which would you choose, and why?

Correct! B — Define the daily rate inside `LateFeeCalculator` as a shared constant.&#x20;

Correct



Let's understand why this is a good design decision.

## Why use a shared constant?

Our library currently has one late-fee rule: ₱5 per overdue calendar day.

If we put that value inside every `BorrowingTransaction`, we would duplicate the same rule across multiple objects.

Instead, we can define it once:

```
private static final double DAILY_RATE = 5.0;
```

Here's what the keywords mean:

| Keyword   | Purpose                                              |
| --------- | ---------------------------------------------------- |
| `private` | Only `LateFeeCalculator` can access it directly.     |
| `static`  | Belongs to the class rather than individual objects. |
| `final`   | Cannot be reassigned after initialization.           |

One note: `double` is acceptable for our introductory exercise, but when we implement real money calculations, we'll consider `BigDecimal` to avoid floating-point precision issues.

## Step 3 — Attribute and relationship design

Approved

Here's our current design:

| Class                  | Attributes / relationships                                                                                                              |
| ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `Member`               | `int memberId`, `String name`, `MemberStatus status`                                                                                    |
| `LibraryItem`          | `String itemId`, `String title`, `ItemType itemType`, `ItemStatus status`                                                               |
| `BorrowingTransaction` | `String transactionId`, `Member member`, `LibraryItem libraryItem`, `LocalDate borrowDate`, `LocalDate dueDate`, `LocalDate returnDate` |
| `LateFeeCalculator`    | Shared daily rate and fee-calculation responsibilities                                                                                  |

Our enums:

```
enum MemberStatus {
    ACTIVE,
    INACTIVE
}

enum ItemType {
    BOOK,
    MAGAZINE
}

enum ItemStatus {
    AVAILABLE,
    BORROWED,
    RETIRED
}
```

## Next: Step 4 — Class relationships and application structure

Before creating Java files, we need to decide where borrowing transactions will be stored.

Remember our earlier discussion:

- A `BorrowingTransaction` references one `Member`.
- A `BorrowingTransaction` references one `LibraryItem`.
- Members and library items can have multiple transactions throughout their lifetime.

Here's our next design question:

If we don't store a transaction list inside every `Member` and every `LibraryItem`, where should we keep all borrowing transaction records?

A. Inside `Member`.

B. Inside `LibraryItem`.

C. In a separate collection managed by the application.

Think about this: borrowing transactions are records used by the entire library system, not just one member or one item.

Good attempt! But the better answer is C — a separate collection managed by the application.

Let's understand why. This is an important architectural decision.

## Why not B (`LibraryItem`)?

Imagine our library has 500 physical items and 1,000 borrowing transactions.

If we store all transactions inside `LibraryItem`, we are making each item responsible for maintaining its borrowing history.

But the system needs to do more than retrieve an item's history. It also needs to:

- Find all transactions belonging to a particular member.
- Find currently active borrowing transactions.
- Find overdue transactions.
- Retrieve the complete borrowing history.

These are system-wide operations.

## Why C is better

We can have a separate collection managed by the application:

```
List<BorrowingTransaction> transactions;
```

Conceptually:

Library Management Application

Members

List of Member objects

Library Items

List of LibraryItem objects

Borrowing Transactions

List of BorrowingTransaction objects

Each transaction references its member and library item, so we can search the transaction collection whenever we need a particular history.

This also keeps our domain classes focused on their own responsibilities.

## Let's check your understanding

Suppose a staff member asks:

"Show me every book currently borrowed by member `MEM-001`."

If all borrowing transactions are stored in one application-managed collection, what would the application need to do?

A. Search the collection for transactions belonging to `MEM-001`, then check which ones are still active.

B. Search only the `Member` object's name.

C. Search the `LibraryItem` titles.

Which would you choose, and why?

Exactly right!&#x20;

Correct



A is the correct approach.

Let's break down what the application would do:

1. Access the collection of `BorrowingTransaction` objects.
2. Find transactions whose member has the ID `MEM-001`.
3. Check whether each transaction is still active.
4. Display the corresponding library items.

Remember our rule:

```
returnDate == null
```

means the transaction is still active.

For example:

| Transaction | Member  | Item   | Return date | Result    |
| ----------- | ------- | ------ | ----------- | --------- |
| T001        | MEM-001 | Book A | `null`      | Active    |
| T002        | MEM-001 | Book B | Nov 2       | Completed |
| T003        | MEM-002 | Book C | `null`      | Active    |

The application would display only Book A for MEM-001.

## Step 4 — Important design decision

Approved

Our application will maintain three central collections:

```
List<Member> members;
List<LibraryItem> libraryItems;
List<BorrowingTransaction> transactions;
```

These collections will be managed by the application rather than duplicated inside every domain object.

This is a good starting point for our in-memory application.

## Next: Who coordinates borrowing and returning?

We have identified an important responsibility that we haven't assigned yet.

When staff borrow an item on behalf of a member, two things must happen:

1. Create a `BorrowingTransaction`.
2. Change the `LibraryItem` status from `AVAILABLE` to `BORROWED`.

When staff process a return:

1. Record the transaction's `returnDate`.
2. Change the item's status back to `AVAILABLE`.

Which class should coordinate these operations?

We haven't identified this class yet, so consider these options:

A. `Member`

B. `LibraryItem`

C. `BorrowingTransaction`

D. A separate application/service class responsible for managing borrowing and returning.

Think about which class should coordinate an operation involving multiple objects without making one domain class responsible for everything.

Excellent! D — A separate application/service class is the best choice.&#x20;

Correct



You've just made an important object-oriented design decision.

## Why introduce a service class?

Remember what happens during borrowing:

1. Check whether the member is active.
2. Check whether the library item is available.
3. Create a borrowing transaction.
4. Update the library item's status.
5. Store the transaction in the application's collection.

This operation involves several objects.

If we put all these responsibilities inside `Member`, `LibraryItem`, or `BorrowingTransaction`, those classes would become responsible for too many things.

Instead, we can introduce:

`BorrowingService`

Its responsibility will be to coordinate borrowing and returning operations.

### Updated class structure

| Class                  | Responsibility                      |
| ---------------------- | ----------------------------------- |
| `Member`               | Member information and eligibility  |
| `LibraryItem`          | Item information and availability   |
| `BorrowingTransaction` | Borrowing event records             |
| `LateFeeCalculator`    | Late-fee calculations               |
| `BorrowingService`     | Coordinates borrowing and returning |

The service will work with our three central collections.

```
class BorrowingService {
    // Coordinates borrowing and returning operations
}
```

This is only a structural illustration; we aren't implementing it yet.

## Step 4 progress

Approved

We've established:

- Central collections for members, items, and transactions.
- Transactions reference one member and one library item.
- We won't duplicate transaction lists inside domain objects.
- `BorrowingService` coordinates borrowing and returning.

## Step 5 — One more design decision

Before we create Java files, let's consider the overall structure.

We now have five classes:

1. `Member`
2. `LibraryItem`
3. `BorrowingTransaction`
4. `LateFeeCalculator`
5. `BorrowingService`

Question: Should `LateFeeCalculator` be responsible for coordinating the borrowing process too?

A. Yes, because it already works with borrowing transactions.

B. No, because calculating late fees and coordinating borrowing/returning are separate responsibilities.

Think about the Single Responsibility Principle from our OOP lessons.

Correct!&#x20;

Correct



B — Calculating late fees and coordinating borrowing/returning are separate responsibilities.

You're applying the Single Responsibility Principle correctly.

### Why keep them separate?

Imagine `LateFeeCalculator` also handles borrowing and returning.

It would need to:

- Check member eligibility.
- Check item availability.
- Create transactions.
- Update item status.
- Calculate overdue fees.

That's too much responsibility for one class.

Instead, each class has a focused purpose:

| Class               | What it should focus on            |
| ------------------- | ---------------------------------- |
| `LateFeeCalculator` | Calculate overdue fees             |
| `BorrowingService`  | Coordinate borrowing and returning |

This separation makes the application easier to maintain and extend.

## Stage 4 — Class design approved

Design approved

Our initial Version 1 class structure now contains five classes:

Domain classes

Member

Member ID, name, status, borrowing eligibility

LibraryItem

Item ID, title, type, status, availability

BorrowingTransaction

Transaction ID, member, item, borrowing dates

LateFeeCalculator

Overdue days and late-fee calculation

Application/service class

BorrowingService

Coordinates borrowing and returning operations

We also need three enums:

- `MemberStatus`
- `ItemType`
- `ItemStatus`

And three central collections:

```
List<Member> members;
List<LibraryItem> libraryItems;
List<BorrowingTransaction> transactions;
```

## Next: Prepare the Java project structure

Before writing code, let's decide where these classes should live.

My proposed beginner-friendly structure is:

```
library-management-system/
└── src/
    └── main/
        └── java/
            └── library/
                ├── Main.java
                ├── model/
                │   ├── Member.java
                │   ├── LibraryItem.java
                │   ├── BorrowingTransaction.java
                │   ├── MemberStatus.java
                │   ├── ItemType.java
                │   └── ItemStatus.java
                ├── service/
                │   ├── BorrowingService.java
                │   └── LateFeeCalculator.java
                └── data/
                    └── LibraryData.java
```

`LibraryData` will manage our in-memory collections.

Before we create these files, one question:

Are you currently using a Gradle-based Java project for the Library Management System, or is it still a simple folder containing your README and documentation?

I want to align the source structure with your actual project rather than assume.

Great. Now I can see the complete project structure. Let's use this as our working structure. I'll guide you one step at a time, and we'll review each step before moving forward.

First, your existing folder organization is good. We don't need to start over.

## 1. Review of your current structure

Good structure

| Folder / File                    | Responsibility                                    |
| -------------------------------- | ------------------------------------------------- |
| `docs/`                          | Requirements, design, diagrams, and documentation |
| `progress/`                      | Project progress records                          |
| `src/main/java/library/model/`   | Domain classes and enums                          |
| `src/main/java/library/service/` | Business operations and calculations              |
| `src/main/java/library/data/`    | In-memory data storage                            |
| `Main.java`                      | Application entry point                           |
| `test/`                          | Intended location for testing-related work        |
| `commit-guide.md`                | Git commit conventions                            |
| `Library-system-guide.md`        | Project guidance                                  |
| `README.md`                      | Project overview                                  |

One thing we'll eventually review is the `test/` folder. Gradle normally expects Java tests under `src/test/java`.

## 2. About Gradle

Your screenshot doesn't show these Gradle configuration files:

- `settings.gradle`
- `build.gradle`

It looks like we've created the Java source structure but haven't configured this project as a Gradle project yet.

Since you've used Gradle in previous exercises, let's continue with it.

## 3. Our next task: Configure Gradle

We'll do this manually so you understand what each file does.

First exercise: Create `settings.gradle`.

1. Right-click the root `library-management-system` folder in VS Code.
2. Select New File.
3. Name it `settings.gradle`.
4. Put this inside:

```
rootProject.name = 'library-management-system'
```

This tells Gradle the name of our project.

That's all for this step.

Don't create `build.gradle` yet. I want to check your first file before we continue, so you understand the purpose of each configuration file rather than just copying a setup.

Excellent. We've created the first Gradle configuration file.

Now let's create the second one: `build.gradle`.

## Step 2 — Create `build.gradle`

In the root `library-management-system` folder:

1. Right-click the folder.
2. Select New File.
3. Name it `build.gradle`.
4. Add this code:

```
plugins {
    id 'java'
}

group = 'library'
version = '1.0-SNAPSHOT'
```

### Let's understand what we just added

| Code                       | Purpose                                                                        |
| -------------------------- | ------------------------------------------------------------------------------ |
| `plugins { id 'java' }`    | Enables Gradle's Java project capabilities, including compilation and testing. |
| `group = 'library'`        | Identifies the project's group.                                                |
| `version = '1.0-SNAPSHOT'` | Sets the project's current development version.                                |

A useful concept: Gradle already knows where to find Java source files by default:

- Main source: `src/main/java`
- Test source: `src/test/java`

That means your existing `src/main/java/library` structure is already in the right place.

One adjustment we'll make later: your current `test/` folder should eventually become `src/test/java/` to follow Gradle conventions.

## Your task

Create `build.gradle` with the code above.

Then tell me when you're done. We'll verify the Gradle setup before writing any application logic.

Great! We now have both Gradle configuration files:

- `settings.gradle` — gives our project its name.
- `build.gradle` — configures Gradle's Java support.

Next, let's verify that Gradle recognizes the project before we write any application code.

## Step 3 — Verify the Gradle setup

Open the VS Code terminal:

1. Select Terminal → New Terminal.
2. Make sure the terminal is inside your `library-management-system` root folder.
3. Run:

```
gradle tasks
```

This asks Gradle to display the tasks available in your project.

You should see tasks such as:

- `build` — builds the project.
- `classes` — compiles the main Java classes.
- `test` — runs tests.
- `run` — may not appear yet; we'll configure the application plugin later if needed.

Your checkpoint: Run `gradle tasks` and send me the terminal output (or a screenshot).

If you get an error, don't try to fix it yourself yet. We'll troubleshoot it together.

Good! This error actually tells us exactly what went wrong. Don't worry—your Gradle installation is working.

The important part is:

```
Directory 'C:\Users\ejlqr\Desktop\engineering-apprenticeship'
does not contain a Gradle build.
```

## 1. What happened?

You ran `gradle tasks` from your main apprenticeship repository, but our Gradle files belong inside the Library Management System project.

Your terminal currently shows:

```
C:\Users\ejlqr\Desktop\engineering-apprenticeship>
```

We need to navigate into:

```
projects\phase-02-object-oriented-programming\library-management-system
```

## 2. Try this

In your terminal, execute:

```
cd projects/phase-02-object-oriented-programming/library-management-system
```

Then verify your current location:

```
pwd
```

You should see a path ending in:

```
engineering-apprenticeship/projects/phase-02-object-oriented-programming/library-management-system
```

## 3. Run Gradle again

Now execute:

```
gradle tasks
```

This time, Gradle should find the `settings.gradle` and `build.gradle` files.

Your checkpoint: Send me the new terminal output.

One important lesson: Gradle commands should generally be executed from the project's root directory—the directory containing its `settings.gradle` file.

Gradle build recognized successfully

Excellent! This is exactly the result we wanted.

Your output confirms:

```
Tasks runnable from root project 'library-management-system'
...
BUILD SUCCESSFUL
```

That means:

1. Gradle is installed and working.
2. Gradle recognizes `library-management-system` as a project.
3. Your `settings.gradle` and `build.gradle` files are being read correctly.
4. We can now build our Java application using Gradle.

The Java CDS warnings at the beginning are not what caused the earlier failure. They did not prevent this build from succeeding.

## Step 4 — Configure the application plugin

Before creating our application logic, let's configure Gradle to recognize `Main.java` as the program's entry point. This will let us run the application using Gradle instead of manually compiling it.

Open `build.gradle` and update it to:

```

plugins {
    id 'java'
    id 'application'
}

group = 'library'
version = '1.0-SNAPSHOT'

application {
    mainClass = 'library.Main'
}

```

### What changed?

- `id 'application'` enables Gradle's application plugin.
- `mainClass = 'library.Main'` tells Gradle where the program starts.
- `library.Main` means the `Main` class inside the `library` package.

With this configuration, we'll eventually be able to run:

```
gradle run
```

Your task: Update `build.gradle` and save it.

Don't run `gradle run` just yet. We first need to make sure your `Main.java` has the correct package declaration and entry-point method.

Tell me when you've updated the file, and we'll inspect `Main.java` together.

Great! Your Gradle configuration now includes the Java and Application plugins.

Gradle configuration updated

## Step 5 — Create our application entry point

Now let's work on `Main.java`.

Location:

```
src/
└── main/
    └── java/
        └── library/
            └── Main.java
```

Open `Main.java`.

Before writing code, let's understand two important parts of a Java application:

- `package library;` identifies which package the class belongs to.
- `public static void main(String[] args)` is the method Java uses as the application's entry point.

### Your first task

Try writing the following yourself:

1. Declare the package.
2. Create a public class named `Main`.
3. Add the `main` method.
4. Inside it, print:

```
Library Management System
Application started successfully!
```

Hint: You already know how to use `System.out.println()` from your earlier Java lessons.

Don't worry about getting everything perfect. Send me your implementation, and I'll review it with you before we proceed.

Excellent work! Your `Main.java` implementation is correct.&#x20;

Approved



Let's review it so you understand why each part is there.

## Code review

```
package library;

public class Main {
    public static void main(String[] args) {

        System.out.println("Library Management System\r\n" +
                        "Application started successfully!");
    }
}
```

| Code                                     | Explanation                                 |
| ---------------------------------------- | ------------------------------------------- |
| `package library;`                       | Places `Main` inside the `library` package. |
| `public class Main`                      | Declares the application entry-point class. |
| `public static void main(String[] args)` | Java's standard application entry point.    |
| `System.out.println()`                   | Prints the startup message.                 |

A small observation: You used `\r\n` to create a new line. That works on Windows. You could also use `\n`, or simply use two separate `println()` statements. Your current implementation is valid.

## Step 6 — Run your application

Now let's verify that Gradle can compile and execute your Java program.

In the terminal, make sure you're inside the `library-management-system` root folder, then run:

```
gradle run
```

### Expected output

```
> Task :run

Library Management System
Application started successfully!

BUILD SUCCESSFUL
```

If successful, we've confirmed that:

- Gradle can compile your Java code.
- Gradle can locate `library.Main`.
- Your application starts correctly.

Your checkpoint: Run `gradle run` and share the output. We'll verify it together before moving on to the model classes.

Application runs successfully!

Excellent! Your first Library Management System application is now running through Gradle.

Your output confirms:

```
> Task :run

Library Management System
Application started successfully!

BUILD SUCCESSFUL
```

You have successfully completed these setup tasks:

- Created `settings.gradle`.
- Created `build.gradle`.
- Configured the Java plugin.
- Configured the Application plugin.
- Created `Main.java`.
- Successfully executed `gradle tasks`.
- Successfully executed `gradle run`.

The Java CDS warnings are not preventing execution. We can investigate them separately if they become disruptive.

## Where we are in the project

GRADLE AND APPLICATION SETUP COMPLETE

Our next stage is to begin implementing the actual library domain model.

## Step 7 — Start with `Member.java`

Before writing the class, let's review its approved design.

| Attribute  | Java type      | Purpose                                         |
| ---------- | -------------- | ----------------------------------------------- |
| `memberId` | `int`          | Identifies a member                             |
| `name`     | `String`       | Stores the member's name                        |
| `status`   | `MemberStatus` | Tracks whether the member is active or inactive |

We'll also need an enum:

```
public enum MemberStatus {
    ACTIVE,
    INACTIVE
}
```

But don't write the class yet.

I want you to apply what you learned about encapsulation.

First question:

Why did we decide to make the `Member` class attributes `private` instead of `public`?

Explain it in your own words. We'll use your answer to begin implementing `Member.java` step by step.

You're on the right track! Your answer captures part of the purpose of `private`.

However, let's make one important distinction.

`private` means a field can only be directly accessed within the class where it is declared.

It doesn't simply mean classes outside the package cannot access it. Even another class in the same package cannot directly access a private field.

### Example

```
public class Member {
    private String name;
}
```

Another class cannot do this:

```
Member member = new Member();
member.name = "Justine"; // ERROR: name has private access
```

Instead, we can provide controlled access through methods such as getters and setters.

### Why is this useful?

Imagine someone changes a member's status:

```
member.setStatus(MemberStatus.INACTIVE);
```

We can put rules inside `setStatus()` to prevent invalid changes.

This is the purpose of encapsulation: protecting an object's internal data and controlling how other classes interact with it.

### Quick concept check

Suppose we have:

```
public class Member {
    private int memberId;
    private String name;
}
```

Should another class be allowed to change `memberId` after the `Member` object has been created?

A. Yes, anytime.

B. No, because a member's ID should remain unchanged after creation.

What do you think, and why?

Correct! B is the better design.&#x20;

Correct



A member's ID should remain unchanged after creation because it identifies that particular member.

This introduces an important Java concept: `final` fields.

For example:

```
private final int memberId;
```

- `private` prevents direct access from other classes.
- `final` prevents reassignment after initialization.

We can initialize it through the constructor:

```
public Member(int memberId) {
    this.memberId = memberId;
}
```

Notice that we're combining two concepts you've already studied: constructors and encapsulation.

## Next question

Should a member's `name` also be `final`?

A. Yes. A member's name should never change.

B. No. A member's name might need to be updated.

Think about how a real library would manage member records.

Correct! B — the member's name should be changeable.&#x20;

Correct



For example, a member might:

- Correct a spelling mistake.
- Update their name after a legal name change.
- Correct an incorrectly entered record.

So our initial field design becomes:

```
private final int memberId;
private String name;
private MemberStatus status;
```

### Why these modifiers?

| Field      | Modifier        | Reason                                     |
| ---------- | --------------- | ------------------------------------------ |
| `memberId` | `private final` | Cannot be reassigned after construction.   |
| `name`     | `private`       | Can be updated through controlled methods. |
| `status`   | `private`       | Changes must follow library rules.         |

## Next question — Member status

Remember our business rule:

> An inactive member cannot borrow new library items.

Should we allow another class to directly change `status`?

A. Yes, because other classes need to activate or deactivate members.

B. No, because we should control status changes through a method that can enforce our business rules.

Which would you choose, and why?

Exactly! B — control status changes through a method.&#x20;

Correct



You're applying encapsulation to protect not just data, but also the rules of our application.

For example, instead of allowing this:

```
member.status = MemberStatus.INACTIVE;
```

We can provide a method:

```
public void deactivate() {
    // Business rules will be checked here.
}
```

Later, we'll add a rule that prevents deactivation while the member has active borrowing transactions.

## Step 8 — Create `MemberStatus.java`

Let's implement our first enum.

Location:

```
src/main/java/library/model/MemberStatus.java
```

Create the file and write:

```
package library.model;

public enum MemberStatus {
    ACTIVE,
    INACTIVE
}
```

### Why an enum?

We only want two valid member statuses.

Using an enum prevents arbitrary values such as:

- `"active"`
- `"not active"`
- `"disabled"`
- `"maybe"`

Instead, our application uses two clearly defined values: `ACTIVE` and `INACTIVE`.

## Your task

1. Create `MemberStatus.java` inside `model/`.
2. Write the enum above.
3. Save it.

Send me a confirmation when finished. Then we'll build `Member.java` using the decisions we just discussed.

Excellent! Your first domain enum is now created: `MemberStatus.java`.

Step 8 complete

Before moving on, let's confirm what we've established:

- A member can be `ACTIVE`.
- A member can be `INACTIVE`.
- No other status values are allowed by this enum.

## Step 9 — Create `Member.java`

Now we'll create the actual `Member` class.

Our approved design is:

| Field      | Type           | Modifier        |
| ---------- | -------------- | --------------- |
| `memberId` | `int`          | `private final` |
| `name`     | `String`       | `private`       |
| `status`   | `MemberStatus` | `private`       |

Location:

```
src/main/java/library/model/Member.java
```

### Your first task: Declare the class and fields

Start with the following structure:

```
package library.model;

public class Member {

    // Declare the three fields here

}
```

Using our design table, add the three fields yourself.

Hints:

- The ID must not be reassigned.
- The name can be updated.
- The status must be protected from direct external changes.

Don't add constructors, getters, or setters yet. We'll build those one at a time and discuss why each is needed.

Send me your `Member.java` implementation for review.

Perfect! Your `Member.java` field declarations are correct.&#x20;

Approved



```
package library.model;

public class Member {
    private final int memberId;
    private String name;
    private MemberStatus status;
}
```

You correctly applied all three decisions:

- `private final int memberId` — protects the ID and prevents reassignment.
- `private String name` — allows controlled name updates.
- `private MemberStatus status` — protects status changes.

## Step 10 — Create the constructor

Now we need a way to initialize these fields when creating a `Member` object.

For example, eventually we want to create members like this:

```
Member member = new Member(101, "Alex");
```

Notice that we're passing only two arguments.

Why not pass the status too?

Because every newly registered member should initially have `ACTIVE` status. We can establish that rule inside the constructor.

### Your task

Write a constructor inside `Member` that:

1. Accepts an `int memberId`.
2. Accepts a `String name`.
3. Assigns both values to their corresponding fields.
4. Initializes `status` to `MemberStatus.ACTIVE`.

Hints:

- Use `this.memberId`.
- Use `this.name`.
- Use `this.status`.

Don't add getters or setters yet.

Send me your constructor when you're finished, and I'll review your implementation.

Very good! Your constructor logic is correct. You've successfully initialized all three fields.&#x20;

Logic approved



Let's review one small but important detail.

## 1. Your constructor

```
Member(int memberId, String name) {
    this.memberId = memberId;
    this.name = name;
    this.status = MemberStatus.ACTIVE;
}
```

You correctly used:

- `this.memberId` to assign the constructor parameter to the object's field.
- `this.name` to assign the member's name.
- `this.status` to establish `ACTIVE` as the default status.

## 2. One improvement: `public`

Your constructor currently has no access modifier:

```
Member(int memberId, String name)
```

That means it has package-private access. Classes outside `library.model` cannot use it.

Since our `Main` and service classes will need to create members, change it to:

```
public Member(int memberId, String name) {
    this.memberId = memberId;
    this.name = name;
    this.status = MemberStatus.ACTIVE;
}
```

This allows other packages to create a `Member` object.

## 3. Concept check

Why did we initialize the status inside the constructor instead of requiring the caller to pass it?

A. Because every newly registered member should initially be active.

B. Because Java automatically makes every enum field `ACTIVE`.

C. Because constructors cannot accept enum parameters.

What's your answer?

Correct! A — Every newly registered member should initially be active.&#x20;

Correct



This is an example of enforcing a business rule through a constructor.

We don't want whoever creates a member to accidentally register someone with an inappropriate initial status.

Our constructor guarantees that every newly created member starts as `ACTIVE`.

## Step 11 — Add getters

Now let's think about how other classes can access the member's information.

Remember, our fields are `private`.

For example, another class might need to display:

```
Member ID: 101
Name: Alex
Status: ACTIVE
```

We need methods that allow controlled reading of these fields.

These methods are called getters.

### Your task

Add three public getter methods to `Member.java`:

| Field      | Getter name     | Return type    |
| ---------- | --------------- | -------------- |
| `memberId` | `getMemberId()` | `int`          |
| `name`     | `getName()`     | `String`       |
| `status`   | `getStatus()`   | `MemberStatus` |

Hints:

- A getter returns a value.
- Use `return`.
- Getters don't need parameters.

Don't add setters yet.

Try implementing the three methods yourself and send me your updated `Member.java`.

Good work! Your three getter methods are all correctly implemented. You're also beginning to understand how methods provide controlled access to private fields.

However, I noticed two things we should correct before approving the class.

## 1. Your getters are correct

These three methods are exactly what we need:

```
public int getMemberId() {
    return memberId;
}

public String getName() {
    return name;
}

public MemberStatus getStatus() {
    return status;
}
```

Each returns the correct field type.

## 2. Let's review your setters

You added:

```
public void setName(String name) {
    this.name = name;
}

public void setStatus(MemberStatus status) {
    this.status = status;
}
```

`setName()` is reasonable because a member's name can change.

However, `setStatus()` creates a design problem.

Remember our business rule:

> A member cannot become inactive while they still have active borrowing transactions.

If we allow unrestricted `setStatus()`, another class could simply execute:

```
member.setStatus(MemberStatus.INACTIVE);
```

That would bypass our business rule.

Instead, we'll eventually create controlled operations such as `deactivate()` and `activate()`.

## 3. One more correction

Make your constructor public:

```
public Member(int memberId, String name)
```

This allows classes outside `library.model` to create members.

## Your revision

For now:

1. Keep all three getters.
2. Keep `setName()`.
3. Remove `setStatus()`.
4. Make the constructor `public`.

### Concept check

Why is `setStatus()` potentially dangerous, while `setName()` is acceptable?

Explain it in your own words. I want you to understand the design reasoning, not just follow instructions.

Correct! You're identifying the problem. But let's make your explanation more precise.

Both `setStatus()` and `setName()` allow changes. The difference is what rules those changes must follow.

- `setName()` can reasonably update a member's name without affecting borrowing rules.
- `setStatus()` can affect whether a member is allowed to borrow items. It must follow additional business rules.

For example, we must prevent deactivating a member who still has an unreturned book.

That's why we don't want unrestricted status modification.

## Your next task

Revise `Member.java`:

- Keep `getMemberId()`.
- Keep `getName()`.
- Keep `getStatus()`.
- Keep `setName()`.
- Remove `setStatus()`.
- Make the constructor `public`.

Once updated, paste your complete `Member.java` here.

Then we'll design the `activate()` and `deactivate()` methods together, including how they should enforce our library rules.

Excellent! Your revised Member.java is now correct. 
Approved

You've successfully applied encapsulation to the class.
Current Member.java review
Component	Status	Reason
memberId	Correct	Private and final
name	Correct	Private and changeable
status	Correct	Private, with no unrestricted setter
Constructor	Correct	Public and initializes status
Getters	Correct	Provides controlled reading
setName()	Correct	Allows name updates

Step 12 — Design the deactivate() method
Now let's implement our business rule.

Remember:
An inactive member cannot borrow new library items, and a member cannot be deactivated while they have active borrowing transactions.

We have a design question here.

Our Member class currently knows its own:
- ID
- Name
- Status
But it doesn't yet know about the member's borrowing transactions.

We shouldn't pretend it can check something it doesn't have access to.
Consider these two designs
Design A — Member handles everything
member.deactivate();


The Member class checks whether the member has active borrowing transactions.

Design B — BorrowingService handles the coordination
borrowingService.deactivateMember(member);


The service checks for active transactions, then changes the member's status through a controlled method.

Design B separates responsibilities:
- BorrowingService checks borrowing records.
- Member controls its own status.
Which design would you choose, A or B? And why?

Take your time. This is an important object-oriented design decision.

Correct! Design B is the better choice for our Library Management System.&#x20;

Correct



Your reasoning should be:

- `BorrowingService` is responsible for coordinating borrowing-related operations.
- It has access to borrowing transactions and can check whether the member still has unreturned items.
- `Member` is responsible for maintaining its own data, including its status.

This is an example of separation of responsibilities.

## Let's visualize the process

Suppose staff wants to deactivate member 101.

BorrowingService

1\. Receives the request to deactivate the member.

2\. Checks active borrowing transactions.

Does member 101 have any unreturned items?

YES

Reject deactivation.

NO

Proceed with deactivation.

Member

Changes its own status to `INACTIVE` through a controlled method.

One important design detail: the service must be the intended entry point for this operation. We must avoid exposing another unrestricted way to deactivate a member that bypasses the transaction check.

## Step 13 — Design before coding

Let's test your understanding.

If `BorrowingService` discovers that member 101 still has an unreturned book, what should happen?

A. Deactivate the member anyway.

B. Reject the deactivation and keep the member's status as `ACTIVE`.

C. Automatically return the book and deactivate the member.

Which would you choose, and why?

Yes! B is correct, and your reasoning is good. You're thinking about what should happen in an actual library, not just what the Java code should do.

Let's clarify why.

Suppose member 101 still has an unreturned book.

If we deactivate the member anyway, we could create problems:

- The member becomes ineligible to borrow.
- But the library still expects the book to be returned.
- Staff may have difficulty managing that outstanding transaction.

Instead, we reject the deactivation and let staff follow up with the member.

Important distinction: The application doesn't need to automatically contact the member. It simply prevents deactivation and informs staff why the request was rejected.

## Step 14 — Define our Member method

Now we can design the method that changes the member's status.

Since `BorrowingService` performs the transaction check, `Member` only needs to perform the status change.

For example:

```
public void deactivate() {
    this.status = MemberStatus.INACTIVE;
}
```

And for reactivation:

```
public void activate() {
    this.status = MemberStatus.ACTIVE;
}
```

These methods are more meaningful than a generic `setStatus()` because they describe the actual operation.

### Your concept check

Why are `activate()` and `deactivate()` better method names than `setStatus()` in our design?

Think about the difference between describing an action and directly assigning a value.

Once you answer, we'll add these methods to `Member.java`.

You're remembering an important rule: every newly registered member starts as `ACTIVE`. That's correct!

But there's another reason why `activate()` and `deactivate()` are better than `setStatus()`.

Think about the difference:

```
member.setStatus(MemberStatus.INACTIVE);
```

versus:

```
member.deactivate();
```

The first tells the object what value to assign.

The second tells the object what action to perform.

This makes the code easier to understand and gives us room to add rules inside the methods later.

For example, `deactivate()` could eventually prevent deactivation if the member is already inactive.

## Step 14 — Add the methods

Add these two methods to your `Member.java`:

```
public void activate() {
    this.status = MemberStatus.ACTIVE;
}

public void deactivate() {
    this.status = MemberStatus.INACTIVE;
}
```

Your `Member` class will now have:

- Three private fields.
- One public constructor.
- Three getters.
- One name setter.
- Two status-changing methods.

Your task: Add the two methods and paste your updated `Member.java` here for review.

We'll then examine how `BorrowingService` can safely coordinate deactivation.

Excellent! Your updated `Member.java` is correct.&#x20;

Approved



You've implemented the methods exactly as intended.

## Code review

Your class now has:

| Component      | Responsibility                           |
| -------------- | ---------------------------------------- |
| `memberId`     | Identifies the member                    |
| `name`         | Stores the member's name                 |
| `status`       | Tracks active/inactive status            |
| Constructor    | Creates a member with `ACTIVE` status    |
| Getters        | Allows other classes to read information |
| `setName()`    | Updates the member's name                |
| `activate()`   | Changes status to `ACTIVE`               |
| `deactivate()` | Changes status to `INACTIVE`             |

## One important design lesson

We deliberately separated two responsibilities:

- `Member` knows how to change its own status.
- `BorrowingService` will decide whether that change is allowed based on borrowing transactions.

This is a useful application of separation of responsibilities.

One detail to keep in mind: Our current `deactivate()` method can still be called directly by another class. We haven't yet enforced the borrowing restriction at the code level. We'll address that when we implement `BorrowingService`, rather than pretending the rule is already protected.

## Step 15 — Compile and verify

Let's make sure your Java code compiles.

From your project root, run:

```
gradle build
```

Expected result:

```
BUILD SUCCESSFUL
```

This checks that Gradle can compile your current application and run any configured tests.

Send me the result. After that, we'll proceed to the next model class: `LibraryItem.java`.

Our progress so far:

Library Management System

Gradle setup

Complete

Main.java

Complete

MemberStatus.java

Complete

Member.java

Complete

LibraryItem.java

Not started

BUILD SUCCESSFUL
Excellent! Your Member.java compiles successfully, and Gradle confirms that the project builds without errors.

You've completed your first domain class.

A small observation: your Gradle version now reports 9.9.0, whereas it previously reported 9.8.2. That's okay; the build succeeded.
Project progress
Component	Status
Gradle configuration	Complete
Main.java	Complete
MemberStatus.java	Complete
Member.java	Complete
LibraryItem.java	Not started

Step 16 — Begin LibraryItem.java
Before coding, let's revisit the approved design.

Our LibraryItem represents one physical copy of a book or magazine—not just a title in the catalog.

For example, a library might own three physical copies of the same book. Each copy needs its own unique itemId.

The approved fields are:
Field	Type	Purpose
itemId	String	Unique identifier for a physical copy
title	String	Item title
itemType	ItemType	Book or magazine
status	ItemStatus	Availability of the physical copy

Step 16A — Create ItemType.java
Before creating LibraryItem.java, we need its two enums, just as we did with Member.

First, create:
src/main/java/library/model/ItemType.java


Add:
package library.model;

public enum ItemType {
    BOOK,
    MAGAZINE
}


Why use an enum?
Our Version 1 library supports only two item types. An enum ensures we use consistent values throughout the application.

For example:
ItemType.BOOK
ItemType.MAGAZINE


Your task
Create and save ItemType.java.

Don't create ItemStatus.java yet. We'll handle that separately and then build LibraryItem.java together.

Excellent. `ItemStatus.java` is correct.&#x20;

Approved



We now have both enums needed by `LibraryItem`:

- `ItemType`: `BOOK`, `MAGAZINE`
- `ItemStatus`: `AVAILABLE`, `BORROWED`, `RETIRED`

## Step 17 — Create the `LibraryItem` class

File location:

`src/main/java/library/model/LibraryItem.java`

Before writing the class, let's decide its fields.

| Field      | Data type    | Can it change?                  |
| ---------- | ------------ | ------------------------------- |
| `itemId`   | `String`     | No                              |
| `title`    | `String`     | Yes                             |
| `itemType` | `ItemType`   | No                              |
| `status`   | `ItemStatus` | Yes, through controlled methods |

### Step 17A — Think about the constructor

When a staff member registers a new library item, they should provide its ID, title, and type.

But should they also provide its initial status?

Consider this: a newly registered book has never been borrowed or retired. What should its initial status automatically be?

A. `AVAILABLE`

B. `BORROWED`

C. Let the staff member choose the initial status.

What's your choice, and why?

Correct! A — `AVAILABLE`.&#x20;

Approved



A newly registered item should automatically start as `AVAILABLE` because it has not been borrowed or retired.

This is a good example of encapsulation: the class controls its initial state instead of requiring staff to provide a status that should be determined by the system.

### Step 17B — Create the fields and constructor

In `LibraryItem.java`, write only the following for now:

1. Declare the four fields:
   - `itemId`
   - `title`
   - `itemType`
   - `status`
2. Create a constructor that accepts:
   - `String itemId`
   - `String title`
   - `ItemType itemType`
3. Assign the three constructor parameters to their corresponding fields.
4. Initialize `status` to `ItemStatus.AVAILABLE`.

Hints:

- Use `private final` for `itemId` and `itemType`.
- Use `private` (without `final`) for `title` and `status`.
- Don't create getters or other methods yet.

Write the code yourself and send it here. I'll review it before we continue.

Good work! Your fields and constructor assignments are correct.&#x20;

Logic approved



There is just one important adjustment before we proceed.

### 1. Make the constructor `public`

You currently have:

```
LibraryItem(String itemId, String title, ItemType itemType)
```

Change it to:

```
public LibraryItem(String itemId, String title, ItemType itemType)
```

Why?

Your `LibraryItem` class is in the `library.model` package. Later, your `BorrowingService` and `Main` classes may need to create `LibraryItem` objects from other packages.

Without `public`, the constructor is only accessible within the same package.

### 2. Your corrected constructor

```
public LibraryItem(String itemId, String title, ItemType itemType) {
    this.itemId = itemId;
    this.title = title;
    this.itemType = itemType;
    this.status = ItemStatus.AVAILABLE;
}
```

I also recommend using `this.status` for consistency, although `status` alone is valid here.

### Step 17C — Getters

Next, let's expose the information other classes need without exposing direct access to the fields.

Question: Which of these fields should have getters?

A. All four fields.

B. Only `itemId`, `title`, and `itemType`.

C. Only `itemId` and `title`.

Choose one and explain your reasoning.

Good choice! B is correct.&#x20;

Approved



Let's examine the reasoning.

- `getItemId()` — other classes need to identify the physical item.
- `getTitle()` — other classes need to display or search for its title.
- `getItemType()` — other classes need to know whether it is a book or magazine.
- `getStatus()` — we should actually include this one too.

I want to correct the answer slightly: All four fields should have getters.

Why? Other classes, especially `BorrowingService`, need to check whether an item is `AVAILABLE`, `BORROWED`, or `RETIRED` before performing an operation.

A getter does not allow another class to change the field. It only allows it to read the value.

### Step 17C — Your task

Add these four methods to `LibraryItem.java`:

```
public String getItemId()

public String getTitle()

public ItemType getItemType()

public ItemStatus getStatus()
```

Write the method bodies yourself. Send me your updated class, and I'll review it before we work on the controlled state-changing methods.

Excellent! Your `LibraryItem` class is correct so far.&#x20;

Approved



You've successfully implemented:

- Four private fields.
- A public constructor.
- Automatic initialization to `AVAILABLE`.
- Four public getters.
- `final` for fields that should not change (`itemId` and `itemType`).

Your current design also follows encapsulation: other classes can read the item's information but cannot directly modify its fields.

## Step 17D — Updating the title

Let's consider another requirement: staff members must be able to update a library item's title.

We have two possible approaches:

A. Create a public `setTitle(String title)` method.

B. Keep `title` final and prevent changes after registration.

Which approach should we use, considering that our requirements allow staff to update item details?

What is your choice, and why?

Correct! A — Create a public `setTitle(String title)` method.&#x20;

Approved



The `title` field is not `final` because staff members are allowed to update item details.

### Step 17D — Your task

Add this method to `LibraryItem.java`:

```
public void setTitle(String title) {
    this.title = title;
}
```

One design consideration: We are keeping the setter simple for now. Later, we can discuss input validation, such as preventing an empty title.

Add it, then send me your updated class for review.

Correct! Your `setTitle()` method works as intended.&#x20;

Approved



One small formatting improvement: indent the method body consistently.

```
public void setTitle(String title) {
    this.title = title;
}
```

## Step 17E — Controlling item status

Now comes an important part of our design.

Remember our business rules:

1. Only an `AVAILABLE` item can be borrowed.
2. A `BORROWED` item cannot be borrowed again.
3. A `RETIRED` item cannot be borrowed.
4. A borrowed item must be returned before it becomes available again.
5. A borrowed item cannot be retired.

We deliberately did not create `setStatus()` because that would allow other classes to change the status without following these rules.

Instead, we'll create specific methods:

- `borrow()`
- `returnItem()`
- `retire()`

### First question

Suppose an item is currently `BORROWED`, and someone attempts to borrow it again.

What should the `borrow()` method do?

A. Change its status to `BORROWED` again.

B. Reject the operation and leave its status unchanged.

C. Automatically return the item before borrowing it again.

Choose your answer and explain why.

Exactly right! B — Reject the operation and leave its status unchanged.&#x20;

Approved



Your reasoning is correct: an item must be returned before another borrowing transaction can begin.

This protects an important business rule: one physical library item can have only one active borrowing transaction at a time.

### Step 17E.1 — Understand the `borrow()` method

Let's define its behavior:

| Current status | Attempt to borrow | Result               |
| -------------- | ----------------- | -------------------- |
| `AVAILABLE`    | Yes               | Change to `BORROWED` |
| `BORROWED`     | Yes               | Reject               |
| `RETIRED`      | Yes               | Reject               |

### Your task

Add this method to `LibraryItem.java`:

```
public void borrow() {
    // Your implementation
}
```

Hint: Use an `if` statement to check whether the current status is `AVAILABLE`.

If it is available, change the status to `ItemStatus.BORROWED`.

Otherwise, reject the operation. For now, you can use an `IllegalStateException`:

```
throw new IllegalStateException("Item is not available for borrowing.");
```

Try implementing it yourself. We'll review your logic before moving to `returnItem()`.

Excellent! Your `borrow()` method is correctly implemented.&#x20;

Approved



Let's review your logic:

```
public void borrow() {
    if (status != ItemStatus.AVAILABLE) {
        throw new IllegalStateException("Item is not available for borrowing.");
    }
    status = ItemStatus.BORROWED;
}
```

Here's what happens:

1. If the item is not `AVAILABLE`, Java throws an exception and stops the method.
2. If the item is `AVAILABLE`, execution continues and changes its status to `BORROWED`.

Notice that you used:

```
status != ItemStatus.AVAILABLE
```

This is a good choice because it rejects both `BORROWED` and `RETIRED` items without needing two separate conditions.

## Step 17F — Returning an item

Now let's handle the return operation.

Consider these possible situations:

| Current status | Attempt to return | Expected result       |
| -------------- | ----------------- | --------------------- |
| `BORROWED`     | Yes               | Change to `AVAILABLE` |
| `AVAILABLE`    | Yes               | Reject                |
| `RETIRED`      | Yes               | Reject                |

Question: Why should we reject an attempt to return an item whose status is already `AVAILABLE`?

Explain it in your own words before implementing the method.

Exactly! Correct.&#x20;

Approved



An item that is already `AVAILABLE` has no active borrowing to complete. Allowing another return would mean recording an operation that never happened.

This is an example of protecting an object's valid state transitions.

## Step 17F.1 — Implement `returnItem()`

Add this method to `LibraryItem.java`:

```
public void returnItem() {
    // Your implementation
}
```

Use the same approach as `borrow()`:

1. Check whether the current status is `BORROWED`.
2. If it isn't, throw an `IllegalStateException`.
3. Otherwise, change the status to `AVAILABLE`.

Hint: Your condition should reject any status other than `BORROWED`.

Try writing it yourself and send me the updated class.

Excellent! Your `returnItem()` method is correct.&#x20;

Approved



You correctly implemented both the condition and the state change:

```
public void returnItem() {
    if (status != ItemStatus.BORROWED) {
        throw new IllegalStateException("Item is not currently borrowed.");
    }
    status = ItemStatus.AVAILABLE;
}
```

Your `LibraryItem` now protects two important state transitions:

- `AVAILABLE` → `BORROWED`
- `BORROWED` → `AVAILABLE`

It also rejects invalid transitions.

## Step 17G — Retiring an item

One remaining business rule:

A borrowed item cannot be retired.

For example, staff discover that a book is damaged and want to retire it. However, someone currently has that book borrowed.

We should reject the retirement until the book is returned.

### First question

Which statuses should allow an item to be retired?

A. Only `AVAILABLE`

B. Both `AVAILABLE` and `BORROWED`

C. All statuses, including `RETIRED`

What's your answer, and why?

Correct! A — Only `AVAILABLE`.&#x20;

Approved



Your reasoning follows our business rules:

- `AVAILABLE` → Can be retired.
- `BORROWED` → Cannot be retired until returned.
- `RETIRED` → Cannot be retired again.

## Step 17G.1 — Implement `retire()`

Add this method to `LibraryItem.java`:

```
public void retire() {
    // Your implementation
}
```

Follow the same pattern you've already used:

1. Check whether the current status is `AVAILABLE`.
2. If it isn't, throw an `IllegalStateException`.
3. Otherwise, change the status to `RETIRED`.

Hint: Think about how you implemented `borrow()`. The condition will be very similar, but the resulting status will be different.

Write it yourself and send me your updated class for review.

Excellent! Your `retire()` method is logically correct.&#x20;

Approved



You handled both invalid situations separately:

```
public void retire() {
    if (status == ItemStatus.RETIRED) {
        throw new IllegalStateException("Item is already retired.");
    }
    if (status == ItemStatus.BORROWED) {
        throw new IllegalStateException("Item cannot be retired while borrowed.");
    }
    status = ItemStatus.RETIRED;
}
```

### A small design observation

Your implementation is perfectly valid. It gives different error messages depending on why retirement is rejected.

There is also a shorter alternative:

```
if (status != ItemStatus.AVAILABLE) {
    throw new IllegalStateException("Only available items can be retired.");
}
```

Both enforce the same business rule. Your version provides more specific feedback, so I'm happy with your approach.

## Step 17 — LibraryItem complete

Class design approved

You've implemented:

- Fields and constructor
- Automatic `AVAILABLE` initial status
- Getters
- `setTitle()`
- `borrow()`
- `returnItem()`
- `retire()`

### Next: Verify compilation

From your project root:

```
gradle build
```

Send me the output.

After that, we'll move to `BorrowingTransaction`, where we'll connect a `Member` and a `LibraryItem` through an actual borrowing record.

BUILD SUCCESSFUL
Excellent! Your LibraryItem class compiles successfully, and Gradle completed all 5 tasks.

The message about an incompatible Gradle Daemon is informational; it did not prevent the build. You don't need to fix it right now.
Step 17 — Officially complete
You've now implemented and compiled two domain classes:
Class	Status
Member	Complete
LibraryItem	Complete

More importantly, you've practiced an important OOP principle: objects should protect their own valid states.

For example, LibraryItem prevents borrowing a retired item and retiring an item that is currently borrowed.
Step 18 — Create BorrowingTransaction
Next, we'll implement the class that records each borrowing event.

Remember our agreed domain model: one borrowing transaction connects exactly one Member and one LibraryItem.
Step 18A — Define the fields
Here is our approved design:
Field	Data type	Purpose
transactionId	String	Unique transaction identifier
member	Member	Member who borrowed the item
libraryItem	LibraryItem	Item being borrowed
borrowDate	LocalDate	Date the item was borrowed
dueDate	LocalDate	Expected return date
returnDate	LocalDate	Actual return date; initially null

Important design decision: We will not store a separate transaction status.

Why? Because we can determine whether a transaction is active by checking returnDate:
- returnDate == null → Active transaction.
- returnDate != null → Completed transaction.
Step 18B — One question before coding
When a member borrows a book, should the BorrowingTransaction constructor automatically calculate the due date (14 days after borrowing), or should it receive the due date as a constructor parameter?

A. Calculate the due date inside BorrowingTransaction.

B. Receive the due date as a constructor parameter.

Think about which class should be responsible for coordinating the borrowing rules. What is your choice, and why?

That's okay. This is a design question, and it's normal to be unsure. Let's reason through it together rather than guess.

### **First, understand the two responsibilities**

Suppose a member borrows a book on November 14, 2026.

Our requirement says the borrowing period is 14 calendar days.

The due date should therefore be November 28, 2026.

There are two possible designs:

**Design A —&#x20;**`BorrowingTransaction`**&#x20;calculates the due date**

```
public BorrowingTransaction(...) {
    this.borrowDate = borrowDate;
    this.dueDate = borrowDate.plusDays(14);
}
```

**Design B —&#x20;**`BorrowingService`**&#x20;calculates the due date**

```
LocalDate dueDate = borrowDate.plusDays(14);

BorrowingTransaction transaction =
    new BorrowingTransaction(..., borrowDate, dueDate);
```

### **Let's examine the responsibility**

Remember what we decided about `BorrowingService`:

It coordinates the borrowing process:

1. Checks whether the member is eligible.
2. Checks whether the item is available.
3. Creates the borrowing transaction.
4. Updates the item's status.

The 14-day borrowing period is also a rule that the service can apply when coordinating a new borrowing operation.

The transaction's responsibility is to **record what happened**, including the dates.

### **My teaching recommendation**

I'd choose **Design B: receive the due date through the constructor.**

This keeps the transaction focused on storing the borrowing record, while the service coordinates the borrowing rules.

One more question to check your understanding:

If the library changes its borrowing period from 14 days to 21 days in the future, which class should we update to apply that new rule?

**A.** `BorrowingTransaction`

**B.** `BorrowingService`

Take your time.

Correct! **B —&#x20;**`BorrowingService`**.**&#x20;

Approved



Here's why:

`BorrowingService` coordinates the borrowing rules. If the borrowing period changes from 14 to 21 days, we update the service's rule for calculating the due date.

`BorrowingTransaction` simply records the dates it receives.

This is an important software design principle: **separation of responsibilities.**

## **Step 18C — Create the class**

Create this file:

`src/main/java/library/model/BorrowingTransaction.java`

For now, declare only these fields:

```
private final String transactionId;
private final Member member;
private final LibraryItem libraryItem;
private final LocalDate borrowDate;
private final LocalDate dueDate;
private LocalDate returnDate;
```

You'll also need this import:

```
import java.time.LocalDate;
```

### **Your task**

Create the class with these fields only. Don't write the constructor or methods yet.

Send me your code when finished. We'll build it incrementally, just as we did with `Member` and `LibraryItem`.

Perfect! Your `BorrowingTransaction` fields are correct.&#x20;

Approved



Let's review the important design decisions:

| Field           | Why this modifier?                                                          |
| --------------- | --------------------------------------------------------------------------- |
| `transactionId` | `final` — transaction identity must not change.                             |
| `member`        | `final` — the member associated with this transaction must remain the same. |
| `libraryItem`   | `final` — the borrowed item must remain the same.                           |
| `borrowDate`    | `final` — the original borrowing date must be preserved.                    |
| `dueDate`       | `final` — the due date recorded for this transaction must remain fixed.     |
| `returnDate`    | Not `final` — it starts as `null` and changes when the item is returned.    |

## **Step 18D — Constructor design**

The constructor should receive these five values:

1. `String transactionId`
2. `Member member`
3. `LibraryItem libraryItem`
4. `LocalDate borrowDate`
5. `LocalDate dueDate`

It should assign each parameter to its corresponding field.

**Important:** We don't need to initialize `returnDate` manually. Java automatically initializes object reference fields to `null`.

### **Your task**

Write the public constructor yourself.

Don't add getters or other methods yet. Send me your updated class for review.

Excellent! Your constructor is correct.&#x20;

Approved



You correctly assigned all five parameters to their corresponding fields.

You also made the right decision not to initialize `returnDate`. Java automatically sets it to `null`.

That means every newly created transaction starts as an **active borrowing transaction**.

## **Step 18E — Add getters**

Other classes will need to inspect transaction information, especially `BorrowingService` and `LateFeeCalculator`.

Add these six getters:

```
public String getTransactionId()

public Member getMember()

public LibraryItem getLibraryItem()

public LocalDate getBorrowDate()

public LocalDate getDueDate()

public LocalDate getReturnDate()
```

**Why do we need&#x20;**`getReturnDate()`**?**

Remember our decision not to create a separate transaction status:

- `returnDate == null` means active.
- `returnDate != null` means completed.

The getter allows other classes to check that without directly accessing the field.

### **Your task**

Implement all six getters yourself. Send me your updated class for review.

Excellent! All six getters are correctly implemented.&#x20;

Approved



Your class now exposes the transaction information without exposing direct access to its fields.

## **Step 18F — Record an item return**

Now we need a way to update `returnDate` when a member returns an item.

Let's revisit our design:

- `returnDate` is initially `null`.
- When the item is returned, we assign the actual return date.
- Once recorded, the transaction is completed.

### **First, consider this situation**

A member returns a book on November 15, 2026. Someone accidentally tries to record another return on November 16.

What should happen?

**A.** Overwrite the original return date with November 16.

**B.** Reject the second return because the transaction is already completed.

**C.** Allow both return dates to be recorded.

What's your choice, and why?

Correct! **B — Reject the second return.**&#x20;

Approved



Your reasoning is important: a borrowing transaction represents one real-world event. Once the item has been returned, its return date should not be overwritten.

This protects the accuracy of our borrowing history.

## **Step 18F.1 — Implement&#x20;**`recordReturn()`

We'll add this method to `BorrowingTransaction`:

```
public void recordReturn(LocalDate returnDate) {
    // Your implementation
}
```

It needs two checks:

1. If `this.returnDate != null`, reject the operation because the transaction is already completed.
2. Otherwise, assign the supplied date to `this.returnDate`.

Use this exception for the first check:

```
throw new IllegalStateException("This transaction has already been completed.");
```

**Your task:** Implement `recordReturn()` yourself and send me the updated class.

One thing to consider for later: we'll also need to validate that the return date isn't earlier than the borrowing date. We'll handle that as a separate improvement after this step.

Excellent! Your `recordReturn()` method is correctly implemented.&#x20;

Approved



You correctly used:

```
if (this.returnDate != null)
```

Notice the difference:

- `returnDate` refers to the method parameter.
- `this.returnDate` refers to the object's field.

This distinction is important because both have the same name.

Your method now prevents a completed transaction from being modified by a second return attempt.

## **Step 18G — Validate the return date**

Let's improve the method with another business rule.

Consider this situation:

- Borrow date: November 14, 2026
- Due date: November 28, 2026
- Attempted return date: November 12, 2026

Should the system accept a return date that occurs before the item was borrowed?

No. A return date must not be earlier than the borrowing date.

**Your question:** Which Java `LocalDate` method can compare two dates and tell us whether one date is earlier than another?

Hint: Think of the method that reads like `dateA.is_____ (dateB)`.

Try to recall it before looking it up.

The method is `isBefore()`.

Example:

```
if (returnDate.isBefore(borrowDate)) {
    throw new IllegalArgumentException("Return date cannot be before the borrowing date.");
}
```

- `isBefore()` returns `true` if the date is earlier.
- `isAfter()` returns `true` if the date is later.
- `isEqual()` returns `true` if both dates are the same.

### **Your next task**

Add this validation inside `recordReturn()`.

Make sure it runs **before** assigning the new return date.

Send me your updated method for review.

Excellent! Your validation is correctly implemented.&#x20;

Approved



Your `recordReturn()` method now protects two important rules:

```
public void recordReturn(LocalDate returnDate) {
    if (this.returnDate != null) {
        throw new IllegalStateException("This transaction has already been completed.");
    }

    if (returnDate.isBefore(borrowDate)) {
        throw new IllegalArgumentException("Return date cannot be before the borrowing date.");
    }

    this.returnDate = returnDate;
}
```

### **Let's review the behavior**

| Situation                      | Expected behavior |
| ------------------------------ | ----------------- |
| First valid return             | Accept            |
| Return date equals borrow date | Accept            |
| Return date before borrow date | Reject            |
| Transaction already completed  | Reject            |

One additional improvement we'll make later: reject a `null` return-date argument explicitly, so it cannot accidentally leave the transaction active.

## **Step 18H — Determine transaction activity**

We agreed not to create a separate status field.

Instead, let's give `BorrowingTransaction` a method:

```
public boolean isActive()
```

**Your task:** Implement this method using the `returnDate` field.

Hint:

- If `returnDate` is `null`, the transaction is active.
- Otherwise, it is completed.

Write the method yourself and send me your updated class.

Perfect! Your `isActive()` method is correct.&#x20;

Approved



```
public boolean isActive() {
    return returnDate == null;
}
```

This is a clean implementation because we don't need an additional `status` field.

For example:

| `returnDate` | `isActive()` |
| ------------ | ------------ |
| `null`       | `true`       |
| `2026-11-16` | `false`      |

This is an example of deriving an object's state from existing information rather than storing redundant data.

## **Step 18 — BorrowingTransaction review**

Implementation approved

You've implemented:

- Six fields with appropriate access modifiers.
- Constructor.
- Six getters.
- `recordReturn()` with duplicate-return protection.
- Return-date validation.
- `isActive()`.

### **One small improvement before we finalize**

We identified one remaining issue: `recordReturn(null)` currently passes your date comparison because calling `isBefore()` on `null` would actually throw a `NullPointerException`.

Let's make the error intentional and understandable.

Add this check at the beginning of `recordReturn()`:

```
if (returnDate == null) {
    throw new IllegalArgumentException("Return date cannot be null.");
}
```

This makes the method's expected input explicit.

### **After that**

Run:

```
gradle build
```

Send me the result. Then we'll review the complete `BorrowingTransaction` design before moving to the next class.

BUILD SUCCESSFUL
Great! Gradle successfully compiled your project again. All 5 tasks completed.

One important distinction: this confirms your current code compiles. It doesn't yet verify every business rule at runtime. We'll add tests when we reach the testing stage.
Step 18 — BorrowingTransaction complete
Class implementation approved
Your current project progress:
Class	Status
Member	Complete
LibraryItem	Complete
BorrowingTransaction	Complete

Your design now has three important responsibilities:
- Member manages member information and membership status.
- LibraryItem protects item information and valid item-state transitions.
- BorrowingTransaction records the borrowing event and its dates.
Before we move forward: I suggested adding a null check to recordReturn(), but your build output alone doesn't tell me whether you've added it. Please make sure it is included.
Step 19 — What's next?
Our next class is LateFeeCalculator.

Its responsibility is to calculate overdue fees using:
- Transaction due date.
- Actual return date, or the current date if the transaction is still active.
- Daily fee of ₱5.
We'll first reason through its calculation rules, then implement it incrementally.

I can guide you through the first design decision when you're ready.

Let's proceed! We'll build `LateFeeCalculator` incrementally, following the responsibilities we already agreed on.

# **Step 19 — Create&#x20;**`LateFeeCalculator`

**File location:**

`src/main/java/library/service/LateFeeCalculator.java`

First, let's establish exactly how the calculation should work.

## **Step 19A — Understand the calculation**

Our agreed business rule is:

- Late fee: **₱5 per calendar day**.
- No fee if the item is returned on or before its due date.
- Completed transactions use their actual return date.
- Active transactions use the current date.

For example:

| Due date | Effective date | Overdue days | Fee |
| -------- | -------------- | ------------ | --- |
| Nov 14   | Nov 14         | 0            | ₱0  |
| Nov 14   | Nov 15         | 1            | ₱5  |
| Nov 14   | Nov 17         | 3            | ₱15 |
| Nov 14   | Nov 20         | 6            | ₱30 |

## **Step 19B — First design decision**

Suppose a member borrowed a book with a due date of November 14, 2026.

The transaction is still active, meaning the book hasn't been returned.

Today is November 17, 2026.

Which date should `LateFeeCalculator` use to calculate the fee?

**A.** The original borrowing date.

**B.** The due date.

**C.** The current date.

**D.** The return date, even though the item hasn't been returned.

Choose your answer and explain your reasoning. We'll build the calculation from there.

Correct! **C — The current date.**&#x20;

Approved



Because the transaction is still active, the item hasn't been returned. We need to calculate the overdue fee up to today.

For our example:

- Due date: November 14, 2026
- Current date: November 17, 2026
- Overdue days: 3
- Daily rate: ₱5
- **Late fee: ₱15**

## **Step 19C — Understand the Java date calculation**

Java's `LocalDate` provides a useful method:

```
ChronoUnit.DAYS.between(startDate, endDate);
```

For example:

```
long overdueDays = ChronoUnit.DAYS.between(
    dueDate,
    currentDate
);
```

You'll need this import:

```
import java.time.temporal.ChronoUnit;
```

Notice that `ChronoUnit.DAYS.between()` calculates the number of days between two dates.

## **Step 19D — Next design decision**

Suppose the book is returned on November 17, 2026, but its due date was November 14, 2026.

Should the calculator continue using the current date, or use the actual return date?

**A.** Always use the current date.

**B.** Use the actual return date if the transaction is completed; otherwise, use the current date.

**C.** Always use the borrowing date.

What's your choice, and why?

Correct! **B — Use the actual return date for completed transactions and the current date for active transactions.**&#x20;

Approved



This ensures that the calculator doesn't continue charging a member after they've returned the item.

Let's translate that into Java logic.

## **Step 19E — Determine the effective date**

Remember our `BorrowingTransaction` class has:

```
transaction.getReturnDate();
transaction.isActive();
```

We can use `isActive()` to determine which date to use.

Conceptually:

```
if (transaction.isActive()) {
    // Use today's date
} else {
    // Use the actual return date
}
```

Java provides:

```
LocalDate.now()
```

to retrieve today's date.

## **Step 19F — Create the class**

Create:

`src/main/java/library/service/LateFeeCalculator.java`

For now, write only the class declaration and the daily fee constant.

```
package library.service;

public class LateFeeCalculator {

    private static final double DAILY_RATE = 5.0;

}
```

### **Why&#x20;**`static final`**?**

- `private`: Other classes cannot modify the constant directly.
- `static`: The rate belongs to the class, not individual calculator objects.
- `final`: The rate cannot be reassigned.

**Your task:** Create the class with this constant and send me your code.

We'll implement the calculation method next. One note for later: because this represents money, we'll eventually discuss why `BigDecimal` is preferable to `double` for financial calculations. For now, we'll keep the lesson focused.

Correct! Your `LateFeeCalculator` class and constant are properly declared.&#x20;

Approved



```
private static final double DAILY_RATE = 5.0;
```

One useful design detail: because `DAILY_RATE` is `static final`, every calculator instance shares the same fixed rate. We don't need to create a separate rate for every transaction.

## **Step 19G — Create the calculation method**

Now let's decide what information the calculator needs.

Our `BorrowingTransaction` already stores:

- `dueDate`
- `returnDate`
- Whether the transaction is active

Therefore, we don't need to pass those dates separately.

Instead, the method can receive the entire transaction:

```
public double calculateLateFee(BorrowingTransaction transaction)
```

Add the necessary import:

```
import library.model.BorrowingTransaction;
```

### **Your task**

Add the method declaration to `LateFeeCalculator.java`, but leave its body empty for now.

Then send me your updated class.

Next, we'll implement the effective-date logic and calculate the overdue days.

Good! Your method signature and import are correct.&#x20;

Approved



You also used:

```
throw new UnsupportedOperationException("Not implemented yet.");
```

That's a valid temporary placeholder. It makes it clear that the method hasn't been implemented yet.

## **Step 19H — Determine the effective date**

Now we'll implement the first part of the calculation.

Remember our rule:

- Active transaction → use today's date.
- Completed transaction → use its actual return date.

We can express this using a local variable:

```
LocalDate effectiveDate;
```

Then use the transaction's `isActive()` method to decide which date to assign.

### **Your task**

Inside `calculateLateFee()`, replace the placeholder with:

1. Declare `LocalDate effectiveDate`.
2. If the transaction is active, assign `LocalDate.now()`.
3. Otherwise, assign `transaction.getReturnDate()`.

You'll need:

```
import java.time.LocalDate;
```

**Don't calculate the overdue days yet.** Let's get the date-selection logic correct first.

Send me your updated method when finished.

Good work. Your **effective date selection is correct**.

You've handled both cases:

- **Active transaction:** Use today's date because the item hasn't been returned yet.
- **Completed transaction:** Use the actual return date because the borrowing period has ended.

Let's move to the next small step.

### **Step 2: Calculate overdue days**

We need to compare the effective date with the transaction's due date.

Java provides `ChronoUnit.DAYS.between()` for calculating the number of days between two dates.

For example:

```
ChronoUnit.DAYS.between(dueDate, effectiveDate);
```

Before calculating, we must check whether the effective date is actually **after** the due date. Otherwise, the member owes nothing.

**Your task:**

1. Import `java.time.temporal.ChronoUnit`.
2. Declare a `long overdueDays` variable.
3. If `effectiveDate.isAfter(transaction.getDueDate())`, calculate the days between those dates.
4. Otherwise, assign `0`.

Keep your existing `throw new UnsupportedOperationException(...)` for now so the method remains compilable.

Send me your updated method when ready.

Absolutely. We'll continue from where we left off in the **LateFeeCalculator** implementation.

Your current code correctly determines the effective date. Now let's calculate how many days overdue the item is.

### **Step 2: Calculate overdue days**

Add this import:

```
import java.time.temporal.ChronoUnit;
```

Then, immediately after your `if/else` block, add:

```
long overdueDays;

if (effectiveDate.isAfter(transaction.getDueDate())) {
    overdueDays = ChronoUnit.DAYS.between(
        transaction.getDueDate(),
        effectiveDate
    );
} else {
    overdueDays = 0;
}
```

**Why do we use&#x20;**`isAfter()`**&#x20;first?**

Suppose the due date is November 20:

| Effective date | Overdue days |
| -------------- | ------------ |
| November 18    | 0            |
| November 20    | 0            |
| November 21    | 1            |
| November 25    | 5            |

We only calculate the difference when the effective date is later than the due date.

Keep your existing `throw new UnsupportedOperationException(...)` at the end for now.

**Your task:** Add this code to your method and send me your updated `LateFeeCalculator.java`. I'll review it before we calculate the actual fee.

Excellent! Your implementation is **correct so far**. Both steps are working logically:

1. `effectiveDate` selects the correct date depending on whether the transaction is active.
2. `overdueDays` calculates the difference only when the effective date is after the due date.

Your use of `long` is also correct because `ChronoUnit.DAYS.between()` returns a `long`.

### **Step 3: Calculate the late fee**

Now we have two values:

- `overdueDays` — number of days overdue.
- `DAILY_RATE` — ₱5.00 per overdue day.

The calculation is:

\\[ \text{Late Fee} = \text{Overdue Days} \times \text{Daily Rate} \\]

For example, if an item is 5 days overdue:

\\[ 5 \times 5.00 = ₱25.00 \\]

**Your task:**

1. Create a `double` variable named `lateFee`.
2. Multiply `overdueDays` by `DAILY_RATE`.
3. Return `lateFee`.
4. Remove the temporary `UnsupportedOperationException`.

You only need two new statements. Send me your updated method for review.

Implementation approved

Your `LateFeeCalculator` is now logically complete! Excellent work.

Let's review the flow:

1. Determine the effective date.
2. Check whether the transaction is overdue.
3. Calculate the number of overdue days.
4. Multiply overdue days by ₱5.00.
5. Return the calculated fee.

### **Quick code improvement**

Your last two statements:

```
double lateFee = overdueDays * DAILY_RATE;
return lateFee;
```

Can also be written as:

```
return overdueDays * DAILY_RATE;
```

Both are correct. Your original version is perfectly fine for learning because it makes the calculation easier to follow.

### **Step 4: Build verification**

From your project directory, run:

```
gradle build
```

If successful, send me the result.

After that, we'll test the calculator with a few scenarios before moving to `BorrowingService`. We want to verify that it handles active transactions, completed transactions, and transactions returned on time correctly.

BUILD SUCCESSFUL

Great! Your `LateFeeCalculator` compiles successfully with Gradle.

The Gradle Daemon message is informational. It means Gradle started a new daemon because an existing one was incompatible. It is not a build failure.

### **Next: Verify the calculation**

Before moving to `BorrowingService`, let's check whether you understand how the calculator behaves.

Assume:

- Due date: November 10, 2026
- Daily late fee: ₱5.00

**Scenario 1:** A member returns an item on November 14, 2026.

How much should `calculateLateFee()` return?

₱0.00

₱15.00

₱20.00

₱25.00

Submit answer

Think about whether November 10 itself counts as an overdue day.

Correct! ₱20.00

Your answer is correct.

Let's walk through the calculation:

| Date        | Explanation            |
| ----------- | ---------------------- |
| November 10 | Due date — no late fee |
| November 11 | 1 day overdue          |
| November 12 | 2 days overdue         |
| November 13 | 3 days overdue         |
| November 14 | 4 days overdue         |

**Calculation:**

\\[ 4 \times ₱5.00 = ₱20.00 \\]

### **Important concept**

The due date itself does not count as an overdue day. The first overdue day is the calendar day after the due date.

This is exactly why your code uses:

```
effectiveDate.isAfter(transaction.getDueDate())
```

rather than checking whether the dates are equal or later.

### **Scenario 2: Test your understanding**

A member has not returned an item yet.

- Due date: November 15, 2026
- Today: November 18, 2026
- Daily rate: ₱5.00

What should `calculateLateFee()` return?

₱0.00

₱10.00

₱15.00

₱20.00

Submit answer

Remember: this time, the transaction is still active, so which date should the calculator use?

Correct! ₱15.00

Your answer is correct!

Here's the calculation:

| Date        | Explanation            |
| ----------- | ---------------------- |
| November 15 | Due date — no late fee |
| November 16 | 1 day overdue          |
| November 17 | 2 days overdue         |
| November 18 | 3 days overdue         |

\\[ 3 \times ₱5.00 = ₱15.00 \\]

### **Why this scenario matters**

This tests an important part of your implementation:

```
if (transaction.isActive()) {
    effectiveDate = LocalDate.now();
}
```

Because the transaction is still active, the calculator uses today's date rather than a return date.

You've now correctly handled both:

- Completed transactions.
- Active transactions.

### **Final scenario: Returned on the due date**

- Due date: November 15, 2026
- Return date: November 15, 2026
- Daily rate: ₱5.00

What should the late fee be?

₱0.00

₱5.00

₱10.00

Submit answer

Correct! ₱0.00

Exactly right!

The item was returned on its due date, so there are **zero overdue days**.

Your code handles this correctly:

```
if (effectiveDate.isAfter(transaction.getDueDate())) {
    overdueDays = ChronoUnit.DAYS.between(transaction.getDueDate(), effectiveDate);
} else {
    overdueDays = 0;
}
```

Because both dates are November 15, `isAfter()` returns `false`, so `overdueDays` becomes `0`.

## **LateFeeCalculator — Completed**

3 scenarios passed

You've correctly reasoned through:

1. Completed transaction returned late — ₱20.
2. Active transaction currently overdue — ₱15.
3. Completed transaction returned on the due date — ₱0.

One important engineering distinction: these are **manual logic checks**, not automated unit tests yet. We'll introduce automated tests as part of the project.

### **Next: BorrowingService**

We're ready to move to the next service class.

Its responsibility will be to coordinate borrowing and returning:

- Check whether a member is active.
- Check whether an item is available.
- Create a borrowing transaction.
- Set the due date to 14 days after borrowing.
- Update the item's status.

We'll design and implement it one responsibility at a time, just as we did with `LateFeeCalculator`.

**Before we begin:** Have you already created `BorrowingService.java` inside `src/main/java/library/service/`?

Perfect. We'll build `BorrowingService.java` incrementally.

Before writing code, let's establish its responsibility.

## **Next class: BorrowingService**

**Purpose:** Coordinate the borrowing and returning of library items.

Unlike `LibraryItem`, which manages its own status, or `BorrowingTransaction`, which records borrowing details, `BorrowingService` coordinates the overall operation.

### **Step 1: Create the class structure**

Open:

`src/main/java/library/service/BorrowingService.java`

Add:

```
package library.service;

public class BorrowingService {

}
```

That's all for now.

### **Step 2: Understand the borrowing workflow**

Imagine a member wants to borrow a book.

The service needs to perform these operations in order:

1. Check whether the member is active.
2. Check whether the item is available.
3. Record the borrowing date.
4. Calculate the due date (14 days later).
5. Create a `BorrowingTransaction`.
6. Change the item's status to `BORROWED`.

Notice that the service coordinates the objects rather than taking over their responsibilities.

**One design question before we proceed:**

Which class should be responsible for checking whether a member is active?

- **A.** `Member` — because it owns the member's status.
- **B.** `BorrowingService` — because it coordinates the borrowing operation.
- **C.** `BorrowingTransaction` — because it records the borrowing.

Choose one and explain your reasoning.

Good choice! **A —&#x20;**`Member`**&#x20;owns its status.**

Let's clarify an important distinction, though.

- `Member` owns the information about whether the member is `ACTIVE` or `INACTIVE`.
- `BorrowingService` checks that information before allowing a borrowing operation.

For example:

```
member.getStatus() == MemberStatus.ACTIVE
```

The service reads the member's status, but it doesn't own that status.

This is an example of **separation of responsibilities**.

### **Next question**

Suppose the member is inactive.

Who should prevent the borrowing operation from continuing?

- **A.** `Member`
- **B.** `BorrowingService`
- **C.** `BorrowingTransaction`

Think about which class coordinates the entire borrowing process.

Correct! **B —&#x20;**`BorrowingService`**.**

Here's why:

`Member` owns the status, but `BorrowingService` controls the borrowing workflow.

If the member is inactive, the service should stop the operation before creating a transaction or changing the item's status.

The responsibility is divided like this:

| Class                  | Responsibility                               |
| ---------------------- | -------------------------------------------- |
| `Member`               | Stores and manages member status             |
| `BorrowingService`     | Checks eligibility and coordinates borrowing |
| `BorrowingTransaction` | Records borrowing details                    |

### **Step 3: First implementation task**

Let's begin with the member eligibility check.

Inside `BorrowingService`, we'll eventually create a method:

```
public void borrowItem(Member member, LibraryItem item)
```

But don't implement the whole method yet.

First, identify which import statements are needed for `Member` and `LibraryItem`.

**Your task:** Add the two imports to `BorrowingService.java` and send me your updated file.

We'll build the method one piece at a time.

Perfect! Both imports are correct.

```
import library.model.LibraryItem;
import library.model.Member;
```

Now let's create the borrowing method.

### **Step 4: Declare the method**

Inside `BorrowingService`, add:

```
public void borrowItem(Member member, LibraryItem item) {

}
```

Why `void`?

Because this method coordinates an operation. We'll eventually create a `BorrowingTransaction` and store it, but for now, let's focus on the method's responsibilities.

**Your task:** Add this method declaration and send me your updated code.

Next, we'll implement the first validation: checking whether the member is active.

Good! Your method declaration is correct.

One small formatting suggestion: add a blank line after the package declaration. This improves readability, but it doesn't affect compilation.

### **Step 5: Check member eligibility**

Before allowing a member to borrow an item, we must verify that their status is `ACTIVE`.

Your `Member` class already provides:

```
member.getStatus()
```

And your `MemberStatus` enum contains:

```
ACTIVE
INACTIVE
```

We need to compare the member's current status against `MemberStatus.ACTIVE`.

**Your task:**

1. Import `MemberStatus`.
2. Inside `borrowItem()`, write an `if` condition that checks whether the member's status is NOT `ACTIVE`.
3. If the condition is true, throw an `IllegalStateException` with this message:

```
"Inactive members cannot borrow items."
```

Hint: Use `!=` to compare enum values.

Don't implement anything else yet. Send me your updated method for review.

Correct

Your member eligibility check is implemented correctly.

```
if (member.getStatus() != MemberStatus.ACTIVE) {
    throw new IllegalStateException("Inactive members cannot borrow items.");
}
```

Here's what happens:

- If the member is `ACTIVE`, execution continues.
- If the member is `INACTIVE`, Java throws an `IllegalStateException` and stops the borrowing operation.

Notice that we're not changing the member's status. We're simply checking it.

## **Step 6: Check item availability**

Now we need to make sure the requested item can actually be borrowed.

Your `LibraryItem` class already has:

```
item.getStatus()
```

And your `ItemStatus` enum contains:

- `AVAILABLE`
- `BORROWED`
- `RETIRED`

**Your task:**

1. Import `ItemStatus`.
2. Write an `if` condition that checks whether the item's status is NOT `ItemStatus.AVAILABLE`.
3. If unavailable, throw an `IllegalStateException` with this message:

```
"Item is not available for borrowing."
```

Hint: This is similar to the member eligibility check you just implemented.

Send me your updated code when ready.

Correct — both validations approved

Your implementation is correct.

You've now established two important rules:

1. Inactive members cannot borrow items.
2. Items that are borrowed or retired cannot be borrowed again.

Your service correctly checks both conditions before proceeding.

## **Step 7: Record the borrowing date**

Now we're moving from validation to creating the borrowing record.

Java provides `LocalDate.now()` to get the current date.

For this operation, we need two dates:

- `borrowDate` — today's date.
- `dueDate` — 14 calendar days after the borrowing date.

Let's handle them separately.

**Your task:**

First, import:

```
import java.time.LocalDate;
```

Then, inside `borrowItem()`, immediately after your two validation checks, declare:

```
LocalDate borrowDate = LocalDate.now();
```

Why do we use `LocalDate` instead of `String`?

Because dates should be represented as date objects, allowing Java to calculate and compare dates reliably.

Don't calculate the due date yet. Send me your updated code first.

Correct! Your `borrowDate` declaration is implemented properly.

```
LocalDate borrowDate = LocalDate.now();
```

This captures the date when the borrowing operation takes place.

One small style suggestion: put the `java.time.LocalDate` import before the `library.model` imports. Java convention groups standard library imports before project imports.

## **Step 8: Calculate the due date**

Our agreed borrowing period is **14 calendar days**.

Java's `LocalDate` provides a method called `plusDays()`.

For example:

```
LocalDate dueDate = borrowDate.plusDays(14);
```

If the borrowing date is November 21, the due date becomes December 5.

**Your task:** Add the `dueDate` declaration immediately after `borrowDate`.

Don't create the transaction yet. We'll review this step first.

Excellent! Both date declarations are correct.

```
LocalDate borrowDate = LocalDate.now();
LocalDate dueDate = borrowDate.plusDays(14);
```

You've correctly used `plusDays(14)` instead of manually calculating the date. This also handles month and year boundaries automatically.

### **Current borrowing workflow**

Your `borrowItem()` method now performs four things:

1. Checks whether the member is active.
2. Checks whether the item is available.
3. Records the borrowing date.
4. Calculates the due date.

## **Step 9: Create the BorrowingTransaction**

Now we need to create the actual borrowing record.

Recall your `BorrowingTransaction` constructor:

```
public BorrowingTransaction(
    String transactionId,
    Member member,
    LibraryItem libraryItem,
    LocalDate borrowDate,
    LocalDate dueDate
)
```

Notice that it requires five arguments.

We already have four of them:

- `member`
- `item`
- `borrowDate`
- `dueDate`

The remaining question is how to generate a unique `transactionId`.

**Let's make one design decision first.**

Which approach would you prefer for generating transaction IDs in this initial in-memory application?

- **A.** Use an incrementing integer converted to a `String` (e.g. `"1"`, `"2"`, `"3"`).
- **B.** Use Java's `UUID` to generate unique identifiers (e.g. `"550e8400-e29b-..."`).

I recommend **A** for this beginner project because it is easier to understand and implement. UUIDs are useful, but introduce another concept we don't need yet.

Excellent! You've made several important design decisions independently, and your implementation is on the right track.

Let's review what you've written.

### **Code review**

**1. Transaction ID generation — correct**

```
private int nextTransactionId = 1;
```

And:

```
String transactionId = String.valueOf(nextTransactionId++);
```

This generates sequential IDs:

| Borrowing | Transaction ID |
| --------- | -------------- |
| First     | `"1"`          |
| Second    | `"2"`          |
| Third     | `"3"`          |

The `++` increments the counter after using its current value.

**2. Method return type — good decision**

```
public BorrowingTransaction borrowItem(Member member, LibraryItem item)
```

Returning the newly created transaction is useful because the caller will eventually need to store that transaction in the application's collection.

**3. Transaction construction — correct**

```
return new BorrowingTransaction(
    transactionId, member, item, borrowDate, dueDate
);
```

All five constructor arguments are in the correct order.

## **One important responsibility is still missing**

Look at your `LibraryItem` class. It already has this method:

```
item.borrow();
```

Remember, `BorrowingService` coordinates the operation, but `LibraryItem` manages its own status.

Currently, your service creates a borrowing transaction without changing the item's status.

That means the item could potentially be borrowed again!

### **Your next task**

Refactor the transaction creation into two steps:

1. Create a `BorrowingTransaction` and store it in a local variable named `transaction`.
2. Call `item.borrow()` after creating the transaction.
3. Return `transaction`.

Conceptually:

```
BorrowingTransaction transaction = /* create transaction */;

// Update item status here

return transaction;
```

Don't copy the entire implementation from me. Complete those three steps yourself and send me your updated method.

We're getting closer to having a complete borrowing operation.

Borrowing operation implemented

Excellent! Your `borrowItem()` method now performs the complete borrowing operation.

Let's review the final sequence:

| Step | Operation               | Result                                   |
| ---- | ----------------------- | ---------------------------------------- |
| 1    | Check member status     | Only active members proceed              |
| 2    | Check item status       | Only available items proceed             |
| 3    | Record borrowing date   | Captures today's date                    |
| 4    | Calculate due date      | Adds 14 calendar days                    |
| 5    | Generate transaction ID | Creates sequential IDs                   |
| 6    | Create transaction      | Records the borrowing details            |
| 7    | `item.borrow()`         | Changes item status to `BORROWED`        |
| 8    | Return transaction      | Makes the record available to the caller |

### **One important design observation**

You correctly delegated the status change to:

```
item.borrow();
```

Instead of directly writing:

```
item.setStatus(ItemStatus.BORROWED);
```

This is good encapsulation. The `LibraryItem` class controls its own state transitions.

## **Before proceeding: One design issue to understand**

Your current implementation has:

```
String transactionId = String.valueOf(nextTransactionId++);
```

The counter belongs to each `BorrowingService` instance.

That means if you create another `BorrowingService`, its counter starts at `"1"` again.

For our current application, we'll eventually create one service instance and keep using it. That's acceptable for this version.

We can revisit ID generation when we discuss persistence.

## **Next step: Build verification**

Run:

```
gradle build
```

Send me the result.

Afterward, we'll implement the **return operation** in `BorrowingService`, including recording the return date and updating the item's status.

Your build failed, but don't worry: **this is a Gradle configuration issue, not necessarily a problem with your Java code.**

The important error is:

```
Cannot resolve external dependency org.junit.jupiter:junit-jupiter:5.10.2
because no repositories are defined.
```

### **1. Understand the problem**

Your Gradle configuration requests JUnit 5.10.2, but Gradle doesn't know where to download it.

We need to tell Gradle to use Maven Central, a repository that hosts Java dependencies.

### **2. Update&#x20;**`build.gradle`

Open your project's `build.gradle`.

Add this block at the top level:

```
repositories {
    mavenCentral()
}
```

For example, your configuration should look similar to this:

```
plugins {
    id 'java'
    id 'application'
}

group = 'library'
version = '1.0-SNAPSHOT'

repositories {
    mavenCentral()
}

application {
    mainClass = 'library.Main'
}
```

Keep your existing dependencies and other configuration. Don't delete anything.

### **3. Verify the build**

Save the file and run:

```
gradle build
```

Gradle should now be able to resolve JUnit from Maven Central.

### **Your next task**

Update `build.gradle`, run `gradle build`, and send me the result.

**Engineering lesson:** A Java project can have perfectly valid source code but still fail to build because its external dependencies aren't configured correctly. Learning to distinguish source-code errors from build-system errors is an important debugging skill.

BUILD SUCCESSFUL

Excellent! Your build now succeeds in just 5 seconds.

The issue was resolved by adding:

```
repositories {
    mavenCentral()
}
```

Gradle can now locate and download your JUnit dependency.

Your `BorrowingService` also passes the compilation stage.

## **Progress update — BorrowingService**

**Borrow operation**

Implemented

- Validate member status
- Validate item availability
- Generate borrowing and due dates
- Generate transaction ID
- Create BorrowingTransaction
- Update item status

## **Next: Implement the return operation**

When a member returns an item, our service must:

1. Verify that the borrowing transaction is still active.
2. Record the return date.
3. Change the item's status back to `AVAILABLE`.

We'll implement this separately from `borrowItem()`.

### **First design question**

Which object already has the method responsible for recording a return date?

- **A.** `Member`
- **B.** `LibraryItem`
- **C.** `BorrowingTransaction`

Think about which object owns the borrowing record and its `returnDate`.

Correct! **C —&#x20;**`BorrowingTransaction`**.**

You remembered the responsibility correctly.

Your `BorrowingTransaction` class already contains:

```
public void recordReturn(LocalDate returnDate) {
    // validation and recording logic
}
```

Why does it belong there?

Because `BorrowingTransaction` owns the borrowing record, including:

- Borrowing date
- Due date
- Return date

`LibraryItem`, on the other hand, manages the item's availability.

## **Step 1: Understand the return workflow**

When a member returns an item, `BorrowingService` coordinates two separate operations:

**BorrowingTransaction**

`recordReturn(LocalDate.now())`

Records when the item was returned.

**LibraryItem**

`returnItem()`

Changes the item's status to AVAILABLE.

## **Step 2: Declare the return method**

Inside `BorrowingService`, we need a method that receives the transaction being completed.

Use this signature:

```
public void returnItem(BorrowingTransaction transaction) {

}
```

Why accept a `BorrowingTransaction` instead of just a `LibraryItem`?

Because we need to know exactly which borrowing record is being completed.

**Your task:** Add this method below `borrowItem()` and send me your updated code.

We'll implement its validation next.

Perfect! Your `returnItem()` method declaration is correct.

```
public void returnItem(BorrowingTransaction transaction) {

}
```

The parameter is also correct: we receive the transaction because it contains the borrowing record and the associated `LibraryItem`.

## **Step 3: Check whether the transaction is active**

Before processing a return, we must make sure the transaction hasn't already been completed.

Remember, your `BorrowingTransaction` class has this method:

```
transaction.isActive()
```

It returns:

- `true` if `returnDate == null`.
- `false` if a return date has already been recorded.

**Your task:**

Inside `returnItem()`:

1. Check whether `transaction.isActive()` is `false`.
2. If so, throw an `IllegalStateException`.
3. Use this message:

```
"This transaction has already been completed."
```

Hint: Use the `!` operator to negate the boolean result.

Don't implement the actual return yet. Send me your updated method, and we'll review it before proceeding.

Correct

Your validation is implemented correctly.

```
if (!transaction.isActive()) {
    throw new IllegalStateException("This transaction has already been completed.");
}
```

Let's understand what happens:

- `transaction.isActive()` returns `true` → the return operation can continue.
- `transaction.isActive()` returns `false` → Java throws an exception and stops the operation.

This prevents a transaction from being returned twice.

## **Step 4: Record the return date**

Your `BorrowingTransaction` class already provides:

```
transaction.recordReturn(LocalDate returnDate);
```

We want to record the actual date when the member returns the item.

**Your task:**

Immediately after your validation check, add:

```
transaction.recordReturn(LocalDate.now());
```

Why `LocalDate.now()`?

Because we're recording the date the return operation takes place.

Don't update the item's status yet. We'll handle that separately.

Send me your updated `returnItem()` method for review.

Excellent! Your return-date recording is correct.

```
transaction.recordReturn(LocalDate.now());
```

You've now implemented two important responsibilities in `returnItem()`:

1. Prevent returning an already completed transaction.
2. Record the actual return date.

Notice that you're calling the method on `BorrowingTransaction` rather than directly modifying `returnDate`. That's good encapsulation.

## **Step 5: Update the library item's status**

There's one more operation to complete.

When an item is returned, its status must change from:

`BORROWED` → `AVAILABLE`

Your `LibraryItem` class already provides a method for this:

```
item.returnItem();
```

But how do we obtain the item associated with the transaction?

Remember, your `BorrowingTransaction` class has a getter:

```
transaction.getLibraryItem()
```

**Your task:** Immediately after `transaction.recordReturn(...)`, call the appropriate method on the associated `LibraryItem` to make it available again.

Send me your updated method for review.

Return operation implemented

Excellent! Your `returnItem()` method is now complete.

Let's review your implementation:

```
public void returnItem(BorrowingTransaction transaction) {
    if (!transaction.isActive()) {
        throw new IllegalStateException("This transaction has already been completed.");
    }
    transaction.recordReturn(LocalDate.now());
    transaction.getLibraryItem().returnItem();
}
```

### **Why this implementation is correct**

You have delegated responsibilities to the appropriate classes:

| Operation                           | Responsible class      |
| ----------------------------------- | ---------------------- |
| Check whether transaction is active | `BorrowingService`     |
| Record the return date              | `BorrowingTransaction` |
| Retrieve the associated item        | `BorrowingTransaction` |
| Change item status to AVAILABLE     | `LibraryItem`          |

This is a good example of **separation of responsibilities**.

### **Your BorrowingService progress**

**Borrowing operation**

Complete

- Validate member eligibility
- Validate item availability
- Calculate borrowing and due dates
- Generate transaction ID
- Create transaction
- Update item status

**Return operation**

Implemented

- Prevent duplicate returns
- Record return date
- Restore item availability

### **One engineering consideration**

There is a subtle issue worth understanding before we move on.

Your return operation records the return date first, then changes the item status.

What if `transaction.getLibraryItem().returnItem()` throws an exception after the return date has already been recorded?

The transaction would be marked completed even though the item status might remain `BORROWED`.

This is a consistency concern. Our current design should normally prevent that situation, but it is useful to recognize the possibility. We'll revisit it when discussing reliable operations.

### **Next step: Build verification**

Run:

```
gradle build
```

Once successful, we'll move toward testing both borrowing and returning together, rather than relying on compilation alone.

BUILD SUCCESSFUL
Excellent! Your BorrowingService now compiles successfully, and Gradle also executed the test task without reporting failures.

This is an important milestone in your Library Management System project.
Current implementation progress
Class	Status
Member	Implemented
LibraryItem	Implemented
BorrowingTransaction	Implemented
LateFeeCalculator	Implemented
BorrowingService	Implemented

What you've accomplished
Your application now has the core logic for:
- Registering member information.
- Managing library item states.
- Recording borrowing transactions.
- Calculating due dates.
- Calculating late fees.
- Processing item returns.
However, an important distinction: BUILD SUCCESSFUL confirms the build and test task completed. It doesn't necessarily mean we've tested all borrowing and returning scenarios. We still need meaningful automated tests.
Next milestone: Integration and testing
Before building the application menu, I recommend testing the interaction between:

Member → BorrowingService → BorrowingTransaction → LibraryItem

We'll start with a simple scenario:
1. Create an active member.
2. Create an available book.
3. Borrow the book.
4. Verify that a transaction was created.
5. Verify that the book is now BORROWED.
Then we'll test returning the book.

First question: Have you already created any JUnit test classes inside src/test/java, or is that folder currently empty?

We'll use your answer to choose the next step without disturbing your existing project structure.

Perfect. That means your project already has a working JUnit 5 testing setup, and we don't need to configure another testing framework.

We'll follow the same approach we used when implementing your service classes: **one test scenario at a time.**

## **Next milestone: BorrowingServiceTest**

We'll create:

`src/test/java/library/service/BorrowingServiceTest.java`

Our first test will verify a successful borrowing operation.

### **Test scenario 1: Successful borrowing**

**Given:**

- An active member.
- An available library item.
- A new `BorrowingService`.

**When:**

\- The member borrows the item.

**Then:**

- A `BorrowingTransaction` is created.
- The transaction belongs to the correct member.
- The transaction references the correct item.
- The item's status changes to `BORROWED`.
- The transaction is active.

This is an example of the **Arrange – Act – Assert (AAA)** testing pattern:

| Phase   | Purpose                         |
| ------- | ------------------------------- |
| Arrange | Prepare test objects            |
| Act     | Execute the borrowing operation |
| Assert  | Verify expected results         |

### **Step 1: Create the test class**

Create `BorrowingServiceTest.java` inside:

`src/test/java/library/service/`

Add the following imports and class declaration:

```
package library.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BorrowingServiceTest {

}
```

**Your task:** Create the file and send me your code.

We'll write the first test together, and I'll explain why each assertion matters.

We're now moving beyond checking whether your code compiles to checking whether your software actually behaves correctly.&#x20;

Perfect! Your `BorrowingServiceTest` class is correctly structured.

Your JUnit 5 setup is ready. Now let's write our first test.

## **Step 2: Prepare the test objects (Arrange)**

Inside `BorrowingServiceTest`, we'll create a test method:

```
@Test
void borrowItem_shouldCreateTransactionAndMarkItemAsBorrowed() {

}
```

Before calling `borrowItem()`, we need to prepare three objects:

1. An active `Member`.
2. An available `LibraryItem`.
3. A `BorrowingService`.

You already know the constructors:

```
Member(int memberId, String name)
LibraryItem(String itemId, String title, ItemType itemType)
```

**Your task:** Inside the test method, instantiate those three objects.

Use these sample values:

- Member ID: `1`
- Member name: `"John"`
- Item ID: `"B001"`
- Item title: `"Clean Code"`
- Item type: `ItemType.BOOK`

Remember to import the required model classes.

Don't call `borrowItem()` yet. We'll do that in the next step after reviewing your Arrange section.

Excellent! Your **Arrange** section is correct.

```
Member member = new Member(1, "John");
LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
BorrowingService borrowingService = new BorrowingService();
```

Let's verify the initial states:

- `Member` defaults to `ACTIVE`.
- `LibraryItem` defaults to `AVAILABLE`.
- `BorrowingService` starts its transaction ID counter at `1`.

These defaults make the objects suitable for our first test.

## **Step 3: Execute the borrowing operation (Act)**

Now we need to actually perform the operation we're testing.

Our method signature is:

```
public BorrowingTransaction borrowItem(Member member, LibraryItem item)
```

Notice that it returns a `BorrowingTransaction`.

**Your task:** Inside the test method, call `borrowItem()` and store its returned value in a variable named `transaction`.

You'll need to import `BorrowingTransaction`.

Don't write the assertions yet. Send me your updated test method, and we'll review the Act section before proceeding to Assert.

Excellent! Your **Act** section is correct.

```
BorrowingTransaction transaction = borrowingService.borrowItem(member, item);
```

This executes the actual borrowing operation and captures the transaction returned by `BorrowingService`.

Now we move to the most important part of the test.

## **Step 4: Verify the results (Assert)**

We want to verify five things:

| Expected result       | What we're checking               |
| --------------------- | --------------------------------- |
| Transaction exists    | A transaction was returned        |
| Correct member        | The transaction belongs to John   |
| Correct item          | The transaction references `B001` |
| Item is borrowed      | Status changed to `BORROWED`      |
| Transaction is active | It hasn't been returned yet       |

Let's implement these assertions one at a time.

**Your first task:** Verify that the transaction is not `null`.

JUnit provides:

```
assertNotNull(transaction);
```

Add this immediately after your borrowing operation.

**Why does this matter?** If the service fails to return a transaction, the test should detect that problem.

Send me your updated test method. Next, we'll verify that the transaction references the correct member and item.

Good. Your first assertion is correct.

```
assertNotNull(transaction);
```

**What does this verify?**

It confirms that `borrowItem()` returned a transaction object instead of `null`. This is our first check that the borrowing operation created a transaction.

However, our test name says:

`borrowItem_shouldCreateTransactionAndMarkItemAsBorrowed`

We still need to verify that the transaction contains the correct objects and that the item's status actually changed.

### **Next step: Verify the member reference**

Add this assertion immediately after `assertNotNull(transaction);`:

```
assertSame(member, transaction.getMember());
```

**Why&#x20;**`assertSame()`**&#x20;instead of&#x20;**`assertEquals()`**?**

We want to verify that the transaction stores the exact same `Member` object passed into `borrowItem()`, not merely another object with equivalent values.

Add it, then show me your updated test.

### **Next step: Verify the member reference**

Add this assertion immediately after `assertNotNull(transaction);`:

```
assertSame(member, transaction.getMember());
```

**Why&#x20;**`assertSame()`**&#x20;instead of&#x20;**`assertEquals()`**?**

- `assertSame()` checks whether both variables refer to the exact same object in memory.
- `assertEquals()` checks whether their values are considered equal.

In our case, we want to confirm that the `BorrowingTransaction` stores the exact `Member` object passed into `borrowItem()`.

Add the line, then show me your updated test so I can review it before we continue.

Correct! Both assertions are in the right place. Your test now verifies:

1. `assertNotNull(transaction)` — A transaction was successfully created.
2. `assertSame(member, transaction.getMember())` — The transaction stores the exact same `Member` object passed to the service.

### **Next step: Verify the library item reference**

Add this assertion next:

```
assertSame(item, transaction.getLibraryItem());
```

**Why?**

A borrowing transaction must be associated with the exact library item that the member borrowed.

Add it below your existing assertions, then show me the updated test. We'll continue one assertion at a time.

Excellent. Your third assertion is correct.

Your test now verifies that the transaction:

- Was created successfully.
- References the correct member.
- References the correct library item.

### **Next step: Verify the item's status**

We also need to confirm that `borrowItem()` changes the item's status from `AVAILABLE` to `BORROWED`.

Add this assertion:

```
assertEquals(ItemStatus.BORROWED, item.getStatus());
```

You'll need one additional import:

```
import library.model.ItemStatus;
```

**Why&#x20;**`assertEquals()`**&#x20;here?**

We're comparing two enum values: the expected status (`BORROWED`) and the item's actual status.

Add both lines and show me your updated test.

Correct! Your fourth assertion is also right.

```
assertEquals(ItemStatus.BORROWED, item.getStatus());
```

This verifies an important part of `BorrowingService`'s responsibility: after a successful borrowing operation, the item's status must change to `BORROWED`.

Your test now covers four things:

1. A transaction is created.
2. The transaction references the correct member.
3. The transaction references the correct item.
4. The item's status changes to `BORROWED`.

### **Final assertion: Verify the transaction is active**

Add this line:

```
assertTrue(transaction.isActive());
```

**Why?**

A newly created borrowing transaction should be active because the item has not yet been returned. Its `returnDate` should still be `null`.

Once you add this, we'll review the complete test and run it with Gradle.

BUILD SUCCESSFUL

Great! Your Gradle build completed successfully.

The important part is:

```
> Task :test
BUILD SUCCESSFUL in 50s
7 actionable tasks: 7 executed
```

This means:

- Your Java source code compiled successfully.
- Gradle executed the test task.
- No test failures were reported.

The other messages are informational:

- `JAVA_TOOL_OPTIONS` — Java environment configuration.
- Gradle 9.9.3 release highlights — version information.
- Configuration cache suggestion — an optional performance improvement.

**One thing to verify:** We haven't yet seen your updated test containing the final assertion:

```
assertTrue(transaction.isActive());
```

Please add that assertion if you haven't already.

Then we'll review the complete test before moving on to testing invalid borrowing attempts, such as an inactive member trying to borrow a book.

Excellent. Your first `BorrowingService` test is now complete, and all five assertions are appropriate.

### **Review of your test**

| Assertion                                             | What it verifies                                     |
| ----------------------------------------------------- | ---------------------------------------------------- |
| `assertNotNull(transaction)`                          | A transaction was created.                           |
| `assertSame(member, transaction.getMember())`         | The correct member is associated with it.            |
| `assertSame(item, transaction.getLibraryItem())`      | The correct item is associated with it.              |
| `assertEquals(ItemStatus.BORROWED, item.getStatus())` | The item's status changed to BORROWED.               |
| `assertTrue(transaction.isActive())`                  | The transaction is active and has not been returned. |

### **One important testing concept**

Notice that we're testing the *observable behavior* of `BorrowingService`, not how its internal code is written.

That's a good testing habit: verify what the service promises to do.

Test 1 complete

### **Next test: Inactive members cannot borrow**

Let's test the first business rule:

> Only members with `ACTIVE` status can borrow library items.

We'll use JUnit's `assertThrows()` to verify that the service rejects an inactive member.

Before writing the test, consider this question:

**Which method should you call to make the member inactive before attempting to borrow?**

Look at your `Member` class.

Exactly correct! Your reasoning is sound.

In your `Member` class:

- `new Member(1, "John")` creates a member with `ACTIVE` status.
- `member.deactivate()` changes the status to `INACTIVE`.

Now let's build the second test.

### **Test 2: Inactive members cannot borrow**

Add this test method inside `BorrowingServiceTest`, below your first test:

```
@Test
void borrowItem_shouldRejectInactiveMember() {
    Member member = new Member(1, "John");
    member.deactivate();

    LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
    BorrowingService borrowingService = new BorrowingService();

    assertThrows(IllegalStateException.class, () -> {
        borrowingService.borrowItem(member, item);
    });
}
```

### **Understand the important assertion**

```
assertThrows(IllegalStateException.class, () -> {
    borrowingService.borrowItem(member, item);
});
```

This tells JUnit:

1. Execute `borrowItem()`.
2. Expect an `IllegalStateException`.
3. If that exception occurs, the assertion passes.
4. If no exception occurs, the assertion fails.

The `() -> { ... }` is a lambda expression. Here, it gives JUnit the operation to execute and monitor for an exception.

**Your task:** Add this method and show me your updated `BorrowingServiceTest.java`. We'll review it before running the tests.

Correct! Your second test is properly written. Let's review why.

### **Test 2 review**

```
Member member = new Member(1, "John");
member.deactivate();
```

You correctly change the member's status to `INACTIVE` before attempting to borrow.

```
LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
BorrowingService borrowingService = new BorrowingService();
```

You prepare an available item and the service.

```
assertThrows(IllegalStateException.class, () -> {
    borrowingService.borrowItem(member, item);
});
```

You verify that the service rejects the borrowing attempt with the expected exception.

Test structure approved

### **One additional improvement**

Let's also verify that the failed borrowing attempt did not change the item's status.

Add this assertion immediately after `assertThrows()`:

```
assertEquals(ItemStatus.AVAILABLE, item.getStatus());
```

**Why?**

Rejecting the borrowing request should leave the item untouched. It should remain available.

This tests not only that the service rejects invalid borrowing, but also that it avoids unintended state changes.

Add that line, then we'll run `gradle test` and examine the result.

BUILD SUCCESSFUL

Good! Gradle ran your test task without reporting any failures.

```
> Task :test
BUILD SUCCESSFUL in 41s
3 actionable tasks: 3 executed
```

### **What we've verified so far**

Your `BorrowingServiceTest` now covers two scenarios:

| Scenario                                | Expected behavior                                 |
| --------------------------------------- | ------------------------------------------------- |
| Active member borrows an available item | Transaction is created and item becomes BORROWED. |
| Inactive member attempts to borrow      | Service throws `IllegalStateException`.           |

One detail: I haven't seen your updated source after adding the assertion below, so please confirm it is included:

```
assertEquals(ItemStatus.AVAILABLE, item.getStatus());
```

This checks that a rejected borrowing attempt doesn't accidentally change the item's status.

### **Next step**

After confirming that assertion, we'll test another business rule:

**An item that is already borrowed cannot be borrowed again.**

This will help us verify that your service correctly protects the availability rules of the library.

Excellent! Your updated test is correct. The additional assertion is exactly where it should be.

```
assertEquals(ItemStatus.AVAILABLE, item.getStatus());
```

This verifies an important principle in software engineering: **a rejected operation should not produce unintended side effects.**

### **Current testing progress**

**BorrowingServiceTest**

2 tests written

Successful borrowing

Reject inactive member

### **Next test: Reject an already borrowed item**

Let's prepare a scenario:

1. Create two active members.
2. Create one available library item.
3. Let the first member borrow the item.
4. Let the second member attempt to borrow the same item.
5. Expect an `IllegalStateException`.

**Before writing the test:** Which method in `BorrowingService` should we call to make the item borrowed in the first place?

Think about how we tested successful borrowing earlier.

Exactly right! We use `borrowItem()` to create the initial borrowing transaction and change the item's status to `BORROWED`.

Your reasoning is correct: we need to establish the initial state before testing whether the second borrowing attempt is rejected.

### **Test 3: Reject an already borrowed item**

Add this test method below your second test:

```
@Test
void borrowItem_shouldRejectAlreadyBorrowedItem() {
    Member firstMember = new Member(1, "John");
    Member secondMember = new Member(2, "Jane");

    LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
    BorrowingService borrowingService = new BorrowingService();

    borrowingService.borrowItem(firstMember, item);

    assertThrows(IllegalStateException.class, () -> {
        borrowingService.borrowItem(secondMember, item);
    });

    assertEquals(ItemStatus.BORROWED, item.getStatus());
}
```

### **Understand the test's structure**

| Step                   | Purpose                                                     |
| ---------------------- | ----------------------------------------------------------- |
| Create two members     | Simulate two different borrowers.                           |
| Create one item        | Both members will attempt to borrow the same physical item. |
| First `borrowItem()`   | Establishes the item's `BORROWED` state.                    |
| `assertThrows()`       | Verifies the second attempt is rejected.                    |
| Final `assertEquals()` | Confirms the item remains `BORROWED`.                       |

**Important design principle:** A failed second borrowing attempt must not make an already-borrowed item available or otherwise alter its state.

Add the test, then share your updated code for review.

Excellent! Your third test is correctly implemented. The setup, action, and assertions are all in the right order.

### **Test 3 review**

Your test verifies three important behaviors:

1. The first member successfully borrows the item.
2. The second member receives an `IllegalStateException` when attempting to borrow the same item.
3. The item's status remains `BORROWED` after the rejected attempt.

This is a good example of testing both **exception handling and state preservation**.

### **Current progress**

**BorrowingServiceTest**

Successful borrowing

Reject inactive member

Reject already borrowed item

3 test methods written · Build/test execution still needs confirmation for the latest version.

### **Next step: Run your tests**

From your project root, execute:

```
gradle test
```

Share the output.

After confirming these tests pass, we'll move to the return process: testing whether `returnItem()` correctly records the return date and changes the item's status back to `AVAILABLE`.

BUILD SUCCESSFUL
Excellent! Your three borrowing tests passed without any reported failures.
> Task :test
BUILD SUCCESSFUL in 1m 2s
3 actionable tasks: 3 executed


BorrowingService testing progress
Test scenario	Result
Successful borrowing	Passed
Inactive member rejected	Passed
Already borrowed item rejected	Passed

You've now tested both successful operations and invalid borrowing attempts.
Next: Test the return process
Let's move to returnItem().

Our first test will verify this expected behavior:
1. A member borrows an available item.
2. The member returns the item.
3. The transaction receives a return date.
4. The transaction becomes inactive.
5. The item's status changes back to AVAILABLE.
Before writing the test, one question:

Which method tells us whether a BorrowingTransaction is still active?

Recall the method we used in your first borrowing test.

Correct! We use `isActive()` to check whether a borrowing transaction is still active.

Before returning the item:

```
assertTrue(transaction.isActive());
```

After returning the item:

```
assertFalse(transaction.isActive());
```

**Why&#x20;**`assertFalse()`**?**

Your `BorrowingTransaction.isActive()` method returns `false` when `returnDate` is no longer `null`.

This means the transaction has been completed.

### **Test 4: Successful return**

Add this method to `BorrowingServiceTest`:

```
@Test
void returnItem_shouldCompleteTransactionAndMarkItemAsAvailable() {
    Member member = new Member(1, "John");
    LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
    BorrowingService borrowingService = new BorrowingService();

    BorrowingTransaction transaction = borrowingService.borrowItem(member, item);

    borrowingService.returnItem(transaction);

    assertFalse(transaction.isActive());
    assertNotNull(transaction.getReturnDate());
    assertEquals(ItemStatus.AVAILABLE, item.getStatus());
}
```

### **What are we verifying?**

| Assertion                                              | Expected result           |
| ------------------------------------------------------ | ------------------------- |
| `assertFalse(transaction.isActive())`                  | Transaction is completed. |
| `assertNotNull(transaction.getReturnDate())`           | Return date was recorded. |
| `assertEquals(ItemStatus.AVAILABLE, item.getStatus())` | Item is available again.  |

Notice that we reuse the transaction returned by `borrowItem()`. We don't manually create a transaction because we want to test the actual borrowing and returning workflow.

Add the method and share your updated test class. We'll review it before running Gradle again.

Excellent! Your fourth test is correctly implemented. The setup, execution, and assertions follow the right sequence.

### **Test 4 review: Successful return**

Let's examine the important part:

```
BorrowingTransaction transaction = borrowingService.borrowItem(member, item);

borrowingService.returnItem(transaction);
```

You correctly reuse the transaction created during borrowing. This simulates a complete borrowing-and-returning workflow.

Your three assertions verify:

| Assertion                                              | What it verifies          |
| ------------------------------------------------------ | ------------------------- |
| `assertFalse(transaction.isActive())`                  | Transaction is completed. |
| `assertNotNull(transaction.getReturnDate())`           | Return date was recorded. |
| `assertEquals(ItemStatus.AVAILABLE, item.getStatus())` | Item is available again.  |

Test structure approved

### **Next step: Run the tests**

Execute:

```
gradle test
```

If successful, we'll test another important business rule: **a completed borrowing transaction cannot be returned twice.**

This will help us verify that your `BorrowingService` protects the integrity of transaction records.

BUILD SUCCESSFUL
Great! Your successful-return test passed with no reported failures.
> Task :test
BUILD SUCCESSFUL in 37s
3 actionable tasks: 2 executed, 1 up-to-date


The 1 up-to-date message is normal. Gradle reused the result of a task that didn't need to run again.
BorrowingService testing progress
Test scenario	Status
Successful borrowing	Passed
Reject inactive member	Passed
Reject already borrowed item	Passed
Successful return	Passed

Next test: Prevent duplicate returns
Let's verify this business rule:
A borrowing transaction that has already been completed cannot be returned again.

The test will follow this sequence:
1. Create a member and an item.
2. Borrow the item.
3. Return the item once.
4. Attempt to return the same transaction again.
5. Expect an IllegalStateException.
One question before we write it:

Which assertion should we use to verify that the second return attempt throws an IllegalStateException?

Recall the assertion we used when testing inactive members.
Exactly right! We'll use `assertThrows()` again because the second return attempt should produce an `IllegalStateException`.

### **Test 5: Reject duplicate returns**

Add this method below your successful-return test:

```
@Test
void returnItem_shouldRejectAlreadyCompletedTransaction() {
    Member member = new Member(1, "John");
    LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
    BorrowingService borrowingService = new BorrowingService();

    BorrowingTransaction transaction = borrowingService.borrowItem(member, item);

    borrowingService.returnItem(transaction);

    assertThrows(IllegalStateException.class, () -> {
        borrowingService.returnItem(transaction);
    });
}
```

### **Understand the sequence**

| Operation             | Expected behavior               |
| --------------------- | ------------------------------- |
| First `borrowItem()`  | Item becomes BORROWED.          |
| First `returnItem()`  | Transaction becomes completed.  |
| Second `returnItem()` | Throws `IllegalStateException`. |

Notice that we're using the **same transaction object** for both return attempts.

This is important because we're testing whether the service prevents an already-completed transaction from being processed again.

Add the test and share your updated code. I'll review it before we run Gradle.

Excellent! Your fifth test is correctly implemented. I reviewed the complete class, and the test follows the intended sequence.

### **Test 5 review**

Your setup:

```
BorrowingTransaction transaction = borrowingService.borrowItem(member, item);

borrowingService.returnItem(transaction);
```

This creates a transaction and completes it with the first return.

Then:

```
assertThrows(IllegalStateException.class, () -> {
    borrowingService.returnItem(transaction);
});
```

This verifies that attempting to return the same completed transaction again is rejected.

**Why this test matters:** It protects the integrity of your borrowing records. A transaction must not be completed twice.

### **BorrowingService testing progress**

**Tests written**

# **5**

Successful borrowing

Reject inactive member

Reject already borrowed item

Successful return

Reject duplicate return

Test structure reviewed. Latest test execution is still pending.

### **Next step**

Run:

```
gradle test
```

Share the output so we can confirm all five tests pass.

After that, we'll review whether there are any important edge cases missing before considering `BorrowingService` testing complete.

BUILD SUCCESSFUL

Excellent! Your complete Gradle build succeeded, including compilation and test execution.

```
> Task :test
BUILD SUCCESSFUL in 1m 2s
7 actionable tasks: 7 executed
```

No test failures were reported.

The message about incompatible and stopped Gradle Daemons is informational. Gradle started a new daemon and completed the build successfully.

## **BorrowingService testing progress**

**Five test scenarios implemented**

Build passed

Successful borrowing

Inactive member rejection

Already-borrowed item rejection

Successful return

Duplicate return rejection

## **Before we finish: One important design review**

Your `BorrowingService` currently performs these operations during a return:

```
transaction.recordReturn(LocalDate.now());
transaction.getLibraryItem().returnItem();
```

Consider what happens if `recordReturn()` succeeds but `returnItem()` throws an exception.

The transaction would be completed, but the item could remain marked as borrowed.

This is a useful example of a **consistency problem**: two related objects could end up representing conflicting states.

I don't want to change your implementation prematurely. Let's first examine whether this is a realistic failure under your current design.

**Next step:** We can review this edge case together, then decide whether your `BorrowingService` is ready for completion.

Excellent analysis. Your correction is valid, and you've identified a more precise consistency problem than the one I initially described.

Let's separate the two scenarios.
1. The original scenario
I suggested that LibraryItem.returnItem() might throw while the item remains BORROWED.

You're correct that, under its current implementation, this isn't the expected behavior:
public void returnItem() {
    if (status != ItemStatus.BORROWED) {
        throw new IllegalStateException("Item is not currently borrowed.");
    }
    status = ItemStatus.AVAILABLE;
}


If the item is BORROWED, the method changes it to AVAILABLE normally.
2. The reachable consistency problem
Your example is valid:
Initial state
- Transaction: ACTIVE
- Item: BORROWED
1. External code calls item.returnItem()
   
   Item becomes AVAILABLE. Transaction remains ACTIVE.
2. Service calls returnItem(transaction)
   
   transaction.recordReturn() succeeds. Transaction becomes completed.
3. Service calls item.returnItem()
   
   Throws IllegalStateException because the item is already AVAILABLE.

Result: Inconsistent state
- Transaction: COMPLETED
- Item: AVAILABLE
- Service operation: Failed

3. What engineering concept did you discover?
Encapsulation and invariant protection.

Your LibraryItem protects its own state transitions, but its public methods allow other parts of the application to change that state independently of the corresponding borrowing transaction.

This is an important distinction:
- Encapsulation protects an object's internal state.
- Invariant protection ensures related objects remain consistent with one another.
Your current design has the first, but does not fully guarantee the second.
4. Should we change the implementation now?
Not necessarily.

For this beginner project, we can keep the current implementation and document the limitation. Later, when we study stronger domain modeling and transaction boundaries, we can revisit it.

You also correctly avoided changing code before establishing the actual problem.
Design review approved
My recommendation: Consider BorrowingService's five tested scenarios complete, with this consistency limitation documented as a known design issue.

Next, we can review the overall project testing coverage and identify what remains before moving toward the application's main workflow.

Let's proceed with the **overall project testing review**.

Our goal is to determine whether the important business rules in your Library Management System are protected by tests—not simply to accumulate test methods.

## **1. Current testing status**

Based on the code and test results we've reviewed:

| Component              | Current testing status                                      |
| ---------------------- | ----------------------------------------------------------- |
| `BorrowingService`     | 5 test scenarios implemented; build successful              |
| `LateFeeCalculator`    | Test class exists; coverage needs review                    |
| `BorrowingTransaction` | Validation rules need test coverage review                  |
| `LibraryItem`          | State transitions need test coverage review                 |
| `Member`               | Activation/deactivation behavior needs test coverage review |

## **2. Testing checklist**

Here are the behaviors we should eventually verify.

**BorrowingService**

- Successful borrowing
- Reject inactive member
- Reject already borrowed item
- Successful return
- Reject duplicate return
- Reject borrowing a retired item
- Verify other relevant state remains unchanged after rejected operations

**BorrowingTransaction**

- Reject duplicate return
- Reject a null return date
- Reject a return date before the borrowing date
- Correctly identify active and completed transactions

**LibraryItem**

- Available item can be borrowed
- Borrowed item can be returned
- Available item can be retired
- Borrowed item cannot be retired
- Retired item cannot be borrowed

**LateFeeCalculator**

- No late fee when returned on the due date
- Correct fee for a late return
- Correct fee for an overdue active transaction
- No fee when returned before the due date

## **3. Our next task: Review LateFeeCalculatorTest**

Before adding more tests, I want to inspect what you've already written. We should avoid duplicating existing work.

Please paste your complete:

`src/test/java/library/service/LateFeeCalculatorTest.java`

I'll review it with you, explain which scenarios are already covered, and identify the missing tests.

We'll continue one component at a time, just as we've done with `BorrowingService`.

Thanks. You've shared your `LateFeeCalculator.java`, not `LateFeeCalculatorTest.java`.

However, I noticed an important improvement in your implementation: **you introduced&#x20;**`Clock`**&#x20;dependency injection.** That's a good engineering decision.

## **1. Review of your LateFeeCalculator**

Your current implementation has:

```
private final Clock clock;
```

And two constructors:

```
public LateFeeCalculator() {
    this(Clock.systemDefaultZone());
}

public LateFeeCalculator(Clock clock) {
    this.clock = Objects.requireNonNull(clock, "clock cannot be null");
}
```

This is useful because your calculator no longer depends exclusively on the actual system date.

For example, a test can provide a fixed date:

```
Clock.fixed(
    Instant.parse("2026-11-18T00:00:00Z"),
    ZoneOffset.UTC
);
```

That makes date-dependent tests predictable.

**Why this matters:** Without an injected clock, tests involving `LocalDate.now()` can produce different results depending on when they're executed.

Your current calculation logic also correctly distinguishes between:

- Active transactions: use the injected clock's current date.
- Completed transactions: use the recorded return date.

## **2. One thing to remember**

Your constructor protects against a null clock:

```
Objects.requireNonNull(clock, "clock cannot be null");
```

That's good defensive programming.

We should eventually test that passing `null` throws `NullPointerException`.

## **3. Next: Show me the actual test class**

Please open:

`src/test/java/library/service/LateFeeCalculatorTest.java`

Paste its complete contents here.

I want to inspect whether you're already using `Clock.fixed()` and identify which scenarios are covered before asking you to write anything new.

Excellent. Your `LateFeeCalculatorTest` is well structured. More importantly, you're using `Clock.fixed()` to make date-dependent tests deterministic.

Let's review what you've already accomplished.

## **1. Existing test coverage**

4 test scenarios implemented

| Test method                                             | Expected behavior |
| ------------------------------------------------------- | ----------------- |
| `completedTransactionReturnedOnDueDateHasNoFee()`       | ₱0                |
| `completedTransactionReturnedBeforeDueDateHasNoFee()`   | ₱0                |
| `completedTransactionChargedForThreeOverdueDays()`      | ₱15               |
| `activeTransactionUsesFixedCurrentDateForOverdueDays()` | ₱25               |

All four scenarios represent important business rules.

## **2. What I particularly like about your implementation**

### **A. Deterministic testing**

```
private static LateFeeCalculator calculatorAt(LocalDate date) {
    Instant instant = date.atStartOfDay(ZoneOffset.UTC).toInstant();
    return new LateFeeCalculator(Clock.fixed(instant, ZoneOffset.UTC));
}
```

This allows you to control the date used by `LateFeeCalculator`.

For example:

```
LateFeeCalculator calculator = calculatorAt(LocalDate.of(2026, 1, 15));
```

Your test always behaves as though today is January 15, 2026, regardless of the actual date.

That's an important testing technique.

### **B. Reusable test data**

```
private static BorrowingTransaction transactionDueOn(LocalDate dueDate)
```

Instead of repeatedly constructing transactions in every test, you created a helper method.

This reduces duplication and makes your tests easier to read.

### **C. Appropriate assertion precision**

```
assertEquals(3 * DAILY_RATE, actual, 0.001);
```

The third argument is a floating-point tolerance (delta). That's appropriate when comparing `double` values.

## **3. Missing test scenarios**

Your current tests cover the main calculation rules. I recommend adding these two scenarios:

| Scenario                               | Expected result        | Priority |
| -------------------------------------- | ---------------------- | -------- |
| Active transaction not yet overdue     | ₱0                     | High     |
| Calculator constructed with null Clock | `NullPointerException` | Medium   |

The first is particularly important because it verifies that an active transaction does not accumulate a fee before its due date.

## **4. Let's implement one test at a time**

**Test 5: Active transaction not yet overdue**

We already have this helper:

```
calculatorAt(LocalDate date)
```

And this helper:

```
transactionDueOn(LocalDate dueDate)
```

We can reuse both.

Your scenario:

- Due date: January 20, 2026
- Simulated current date: January 15, 2026
- Transaction: Still active
- Expected late fee: ₱0

Add a test named:

```
activeTransactionNotYetOverdueHasNoFee()
```

Use the existing helpers rather than creating another constructor or utility method.

**Your task:** Write the test method and show me your implementation. I'll review your reasoning before we proceed to the null-clock test.

Correct! Your fifth test is implemented perfectly. No changes needed.

### **Test 5 review**

Your setup:

```
LateFeeCalculator calculator = calculatorAt(LocalDate.of(2026, 1, 15));
BorrowingTransaction transaction = transactionDueOn(LocalDate.of(2026, 1, 20));
```

You've established:

- Simulated current date: January 15.
- Due date: January 20.
- Transaction: Active.
- Remaining time: 5 days.

Your assertion:

```
assertEquals(0.0, calculator.calculateLateFee(transaction), 0.001);
```

Correctly verifies that no late fee is charged before the due date.

### **Updated testing progress**

**LateFeeCalculatorTest**

5 tests written

Returned on due date

Returned before due date

Returned three days late

Active and overdue

Active but not yet overdue

### **Next test: Reject a null Clock**

Your constructor contains this protection:

```
this.clock = Objects.requireNonNull(clock, "clock cannot be null");
```

We should verify that this protection works.

First, add this import to your test class:

```
import static org.junit.jupiter.api.Assertions.assertThrows;
```

Then add this test:

```
@Test
void constructorRejectsNullClock() {
    assertThrows(NullPointerException.class, () -> {
        new LateFeeCalculator(null);
    });
}
```

**Reasoning:** Passing `null` would leave the calculator without a valid source of the current date. The constructor should reject that invalid dependency immediately.

Add the test, and I'll review it before we run the complete test suite.

Your updated `LateFeeCalculatorTest` looks correct. **The sixth test is implemented properly.**

### **Review:&#x20;**`constructorRejectsNullClock()`

```
@Test
void constructorRejectsNullClock() {
    assertThrows(NullPointerException.class, () -> {
        new LateFeeCalculator(null);
    });
}
```

This test verifies the constructor's null protection:

```
this.clock = Objects.requireNonNull(clock, "clock cannot be null");
```

When `null` is passed, `Objects.requireNonNull()` throws a `NullPointerException`, exactly what your test expects.

### **Test coverage so far**

You now have six tests covering:

| Scenario                        | Expected result               |
| ------------------------------- | ----------------------------- |
| Returned on due date            | ₱0                            |
| Returned before due date        | ₱0                            |
| Returned 3 days late            | ₱15                           |
| Active, 5 days overdue          | ₱25                           |
| Active, not yet overdue         | ₱0                            |
| Constructor receives null Clock | Throws `NullPointerException` |

The test names are descriptive, your helper methods reduce duplication, and using `Clock.fixed()` makes date-dependent tests predictable.

Code review passed

### **Next step**

Run this from your `library-management-system` project root:

```
gradle test
```

Send me the output. Once we confirm all six tests pass, we'll consider `LateFeeCalculator` testing complete and move to reviewing the next class's test coverage.

Let's proceed with the next step in our testing review.

First, **run the six&#x20;**`LateFeeCalculatorTest`**&#x20;tests** to confirm the latest addition works:

```
gradle test
```

Expected result:

```
BUILD SUCCESSFUL
```

If successful, we'll mark `LateFeeCalculator` testing complete.

### **Next class:&#x20;**`BorrowingTransaction`

Before writing more tests, let's inspect what you already have.

Please display your current:

`src/test/java/library/model/`

If that folder doesn't exist, tell me. We'll check your existing test structure first, then decide which tests are still needed.

BUILD SUCCESSFUL
Excellent! Your gradle build completed successfully.

This confirms that your six LateFeeCalculatorTest tests compile and pass, along with the rest of your project tests.

The configuration-cache message is only a suggestion from Gradle, not an error. You don't need to do anything about it now.
Testing progress
Class	Status
BorrowingService	5 tests passed
LateFeeCalculator	6 tests passed
BorrowingTransaction	Pending review
LibraryItem	Pending review
Member	Pending review

Next: BorrowingTransaction
Let's inspect your existing test structure before creating anything.

Does this folder exist?
src/test/java/library/model/


If it exists, show me its contents. If it doesn't, just tell me. We'll decide the next step based on your actual project structure.

Good. Let's review your `BorrowingTransaction` class before writing its tests.

### **1. Design review**

Your implementation has the responsibilities we previously agreed on:

- Stores transaction details (`transactionId`, `member`, `libraryItem`, `borrowDate`, `dueDate`).
- Records the return date when an item is returned.
- Determines whether a transaction is active through `isActive()`.
- Prevents invalid return operations.

Your `recordReturn()` method also protects three important conditions:

| Condition                         | Expected behavior                 |
| --------------------------------- | --------------------------------- |
| Return date is `null`             | Throws `IllegalArgumentException` |
| Transaction was already returned  | Throws `IllegalStateException`    |
| Return date is before borrow date | Throws `IllegalArgumentException` |

**One design observation:** Your constructor currently accepts dates without validating them. For example, it could accept a due date earlier than the borrowing date. We'll discuss whether that validation belongs in the constructor when we review its tests.

### **2. Proposed test coverage**

For `BorrowingTransaction`, I recommend these six tests:

| Test                              | Expected result                   |
| --------------------------------- | --------------------------------- |
| Newly created transaction         | Is active                         |
| Newly created transaction         | Has null return date              |
| Valid return date recorded        | Transaction becomes completed     |
| Null return date                  | Throws `IllegalArgumentException` |
| Return date before borrowing date | Throws `IllegalArgumentException` |
| Return recorded twice             | Throws `IllegalStateException`    |

These tests focus on the behavior your class currently implements.

### **3. Your next task**

Before writing the tests, create this file if it doesn't already exist:

```
src/test/java/library/model/BorrowingTransactionTest.java
```

Start with the package declaration and necessary imports.

Then show me your initial file. We'll build the tests one at a time, beginning with checking whether a newly created transaction is active.

Good start. Your package declaration and imports are correct.

Let's write our **first test: a newly created transaction should be active.**

Add this method inside `BorrowingTransactionTest`:

```
@Test
void newTransaction_shouldBeActive() {
    Member member = new Member(1, "John");
    LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);

    LocalDate borrowDate = LocalDate.of(2026, 1, 1);
    LocalDate dueDate = LocalDate.of(2026, 1, 15);

    BorrowingTransaction transaction = new BorrowingTransaction(
            "T001", member, item, borrowDate, dueDate);

    assertTrue(transaction.isActive());
}
```

**Why are we testing this?**

When a transaction is first created, its `returnDate` has not yet been assigned. Java initializes an unassigned object reference field to `null`.

Your `isActive()` method uses that fact:

```
return returnDate == null;
```

So this test verifies the initial state of the transaction.

Add the test and show me your updated class. We'll review it before moving to the next test.

Excellent. Your first test is **correct and well-structured**.

### **Review**

- Creates a valid `Member` and `LibraryItem`.
- Supplies valid borrowing and due dates.
- Creates a `BorrowingTransaction`.
- Verifies that the transaction starts active.

One important detail: you didn't need to manually set `returnDate` to `null`. Java initializes it automatically because it's an instance field of reference type.

### **Test 1**



Reviewed

`newTransaction_shouldBeActive()`



### **Test 2: Verify the initial return date**

Now let's verify another part of the initial state.

Add this import:

```
import static org.junit.jupiter.api.Assertions.assertNull;
```

Then add a test that verifies `transaction.getReturnDate()` returns `null` immediately after construction.

Use the same setup as your first test.

Try writing this one yourself and show me your updated class.

Excellent. Your first test is **correct and well-structured**.

### **Review**

- Creates a valid `Member` and `LibraryItem`.
- Supplies valid borrowing and due dates.
- Creates a `BorrowingTransaction`.
- Verifies that the transaction starts active.

One important detail: you didn't need to manually set `returnDate` to `null`. Java initializes it automatically because it's an instance field of reference type.

### **Test 1**



Reviewed

`newTransaction_shouldBeActive()`



### **Test 2: Verify the initial return date**

Now let's verify another part of the initial state.

Add this import:

```
import static org.junit.jupiter.api.Assertions.assertNull;
```

Then add a test that verifies `transaction.getReturnDate()` returns `null` immediately after construction.

Use the same setup as your first test.

Try writing this one yourself and show me your updated class.

Correct! Your second test is also implemented properly.

### **Review:&#x20;**`newTransaction_shouldHaveNullReturnDate()`

```
assertNull(transaction.getReturnDate());
```

This verifies that a newly created transaction has no recorded return date.

### **One design observation**

Your first two tests use identical setup code. That's perfectly acceptable for now. Later, we can introduce a helper method to reduce duplication, but I want you to understand the individual tests first.

### **Testing progress**

2 tests reviewed

1. `newTransaction_shouldBeActive()`
2. `newTransaction_shouldHaveNullReturnDate()`

### **Test 3: Record a valid return**

Now test the transition from active to completed.

Your `recordReturn()` method accepts a `LocalDate`. After successfully recording a valid return date:

- `getReturnDate()` should return the date you supplied.
- `isActive()` should return `false`.

Write a test named:

```
recordReturn_shouldCompleteTransaction()
```

Use January 20, 2026, as the return date. Add the necessary assertion imports yourself.

Show me your implementation when ready, and we'll review it together.

Excellent! Your third test is correct. You're now testing an actual **state transition**, not just the initial state.

### **Review:&#x20;**`recordReturn_shouldCompleteTransaction()`

Your test follows the right sequence:

1. Create a new transaction.
2. Define a valid return date (January 20, 2026).
3. Call `transaction.recordReturn(returnDate)`.
4. Verify the stored return date.
5. Verify that the transaction is no longer active.

These two assertions are especially important:

```
assertEquals(returnDate, transaction.getReturnDate());
assertFalse(transaction.isActive());
```

They verify both the stored data and the resulting state.

### **Testing progress**

3 tests reviewed

1. `newTransaction_shouldBeActive()`
2. `newTransaction_shouldHaveNullReturnDate()`
3. `recordReturn_shouldCompleteTransaction()`

### **Test 4: Reject a null return date**

Your `recordReturn()` method explicitly prevents null dates:

```
if (returnDate == null) {
    throw new IllegalArgumentException("Return date cannot be null.");
}
```

Now we need to verify that behavior.

Write a test named:

```
recordReturn_shouldRejectNullDate()
```

Use JUnit's `assertThrows()` to verify that passing `null` causes an `IllegalArgumentException`.

Remember to add the necessary static import.

Show me your implementation when ready.

Correct! Your fourth test is implemented properly.

### **Review:&#x20;**`recordReturn_shouldRejectNullDate()`

```
assertThrows(IllegalArgumentException.class,
        () -> transaction.recordReturn(null));
```

This verifies that:

- The transaction rejects a null return date.
- The expected exception is `IllegalArgumentException`.
- The test passes only when that exception is thrown.

Your use of the lambda expression is also correct. It allows JUnit to execute the method and capture its exception.

### **Testing progress**

4 tests reviewed

1. `newTransaction_shouldBeActive()`
2. `newTransaction_shouldHaveNullReturnDate()`
3. `recordReturn_shouldCompleteTransaction()`
4. `recordReturn_shouldRejectNullDate()`

### **Test 5: Reject a return date before borrowing**

Your implementation also contains this validation:

```
if (returnDate.isBefore(borrowDate)) {
    throw new IllegalArgumentException(
        "Return date cannot be before the borrowing date.");
}
```

Let's verify it.

Create a test named:

```
recordReturn_shouldRejectDateBeforeBorrowDate()
```

Use these dates:

- Borrow date: January 10, 2026
- Return date: January 9, 2026

Use `assertThrows()` to verify that an `IllegalArgumentException` is thrown.

Try implementing this test yourself. Show me your updated class, and we'll review it before moving on.

Correct! Your fifth test is implemented properly.

### **Review:&#x20;**`recordReturn_shouldRejectDateBeforeBorrowDate()`

You selected the right dates:

- Borrow date: January 10, 2026
- Return date: January 9, 2026

Since the return date is earlier than the borrowing date, this condition should reject it:

```
if (returnDate.isBefore(borrowDate)) {
    throw new IllegalArgumentException(
        "Return date cannot be before the borrowing date.");
}
```

Your `assertThrows()` correctly verifies that behavior.

### **Testing progress**

5 tests reviewed

1. `newTransaction_shouldBeActive()`
2. `newTransaction_shouldHaveNullReturnDate()`
3. `recordReturn_shouldCompleteTransaction()`
4. `recordReturn_shouldRejectNullDate()`
5. `recordReturn_shouldRejectDateBeforeBorrowDate()`

### **Test 6: Prevent returning an item twice**

One final behavior remains.

Your `recordReturn()` method checks:

```
if (this.returnDate != null) {
    throw new IllegalStateException(
        "This transaction has already been completed.");
}
```

We need to verify that a transaction cannot be completed twice.

Create a test named:

```
recordReturn_shouldRejectSecondReturn()
```

Your test should:

1. Create a transaction.
2. Record a valid return date.
3. Attempt to record another return date.
4. Verify that an `IllegalStateException` is thrown.

Use January 20 and January 21, 2026, for the two return dates.

Try implementing it yourself. After reviewing that test, we'll run the complete test suite. 

Excellent! Your sixth test is correct. You've successfully covered all the behaviors we identified for `BorrowingTransaction`.

### **Review:&#x20;**`recordReturn_shouldRejectSecondReturn()`

Your test follows the correct sequence:

1. Create a transaction.
2. Record the first return date (January 20).
3. Attempt a second return (January 21).
4. Verify that `IllegalStateException` is thrown.

This verifies that a completed transaction cannot be modified by recording another return date.

### **BorrowingTransaction testing progress**

6 tests reviewed

| Test                                            | Behavior                    |
| ----------------------------------------------- | --------------------------- |
| `newTransaction_shouldBeActive`                 | Initial active state        |
| `newTransaction_shouldHaveNullReturnDate`       | Initial return date is null |
| `recordReturn_shouldCompleteTransaction`        | Successful return           |
| `recordReturn_shouldRejectNullDate`             | Rejects null                |
| `recordReturn_shouldRejectDateBeforeBorrowDate` | Rejects invalid date        |
| `recordReturn_shouldRejectSecondReturn`         | Prevents duplicate return   |

### **Next step: Run the complete build**

From your project root, execute:

```
gradle build
```

This checks compilation and runs the tests across your project, not just `BorrowingTransactionTest`.

Send me the output when it finishes.

After confirming success, we'll review `LibraryItem` testing and identify any missing test cases before writing more code.

BUILD SUCCESSFUL
Great work! All six BorrowingTransactionTest tests passed, and the complete Gradle build succeeded.

The Gradle daemon message is informational. Gradle started a compatible daemon and completed the build successfully.
Updated testing progress
Class	Tests	Status
BorrowingService	5	Passed
LateFeeCalculator	6	Passed
BorrowingTransaction	6	Passed
LibraryItem	Pending	Not started
Member	Pending	Not started

Total: 17 tests reviewed and passing.
Next: LibraryItem testing
Before writing tests, let's inspect your current LibraryItem class again so we can base the test cases on its actual methods and state transitions.

Please display:
src/main/java/library/model/LibraryItem.java


We'll identify its expected behaviors first, then write the tests one at a time, just as we did with BorrowingTransaction.

Good. Let's review the behavior of `LibraryItem` before creating its tests.

Your class has three important state transitions:

**LibraryItem state transitions**

AVAILABLE

Initial state

**borrow()** → BORROWED

**retire()** → RETIRED

**BORROWED**

- `returnItem()` → AVAILABLE
- `retire()` → Throws `IllegalStateException`
- `borrow()` → Throws `IllegalStateException`

**RETIRED**

- `retire()` → Throws `IllegalStateException`
- `borrow()` → Throws `IllegalStateException`
- `returnItem()` → Throws `IllegalStateException`

## **1. Proposed test coverage**

I recommend these eight tests:

| # | Test                                     | Expected behavior           |
| - | ---------------------------------------- | --------------------------- |
| 1 | `newItem_shouldBeAvailable`              | Initial status is AVAILABLE |
| 2 | `borrow_shouldMarkItemAsBorrowed`        | Status becomes BORROWED     |
| 3 | `borrow_shouldRejectAlreadyBorrowedItem` | Throws exception            |
| 4 | `returnItem_shouldMarkItemAsAvailable`   | Status becomes AVAILABLE    |
| 5 | `returnItem_shouldRejectAvailableItem`   | Throws exception            |
| 6 | `retire_shouldMarkItemAsRetired`         | Status becomes RETIRED      |
| 7 | `retire_shouldRejectBorrowedItem`        | Throws exception            |
| 8 | `retire_shouldRejectAlreadyRetiredItem`  | Throws exception            |

We'll also consider whether a retired item can be borrowed, since that is another important invalid transition.

## **2. Create the test file**

Create:

```
src/test/java/library/model/LibraryItemTest.java
```

Start with these imports:

```
package library.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class LibraryItemTest {
}
```

## **3. First test: Initial status**

Write:

```
newItem_shouldBeAvailable()
```

Your test should:

1. Create a `LibraryItem` using `"B001"`, `"Clean Code"`, and `ItemType.BOOK`.
2. Verify that `getStatus()` returns `ItemStatus.AVAILABLE`.

Try implementing this first test yourself. Show me your code, and we'll review it before proceeding.

Correct! Your first `LibraryItem` test is implemented properly.

### **Review:&#x20;**`newItem_shouldBeAvailable()`

```
LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);

assertEquals(ItemStatus.AVAILABLE, item.getStatus());
```

This verifies that the constructor initializes every new library item with the `AVAILABLE` status.

You're testing the object's initial state, just as we did with `BorrowingTransaction`.

### **Testing progress**

1 test reviewed

### **Test 2: Borrow an available item**

Now let's test the transition:

`AVAILABLE` → `BORROWED`

Create a test named:

```
borrow_shouldMarkItemAsBorrowed()
```

Your test should:

1. Create a new available library item.
2. Call `item.borrow()`.
3. Verify that its status is `ItemStatus.BORROWED`.

Use `assertEquals()` as you did in your first test.

Show me your implementation when ready.

Correct! Your second test is implemented properly.

### **Review:&#x20;**`borrow_shouldMarkItemAsBorrowed()`

You followed the correct sequence:

1. Create an available item.
2. Call `item.borrow()`.
3. Verify that its status changes to `BORROWED`.

```
item.borrow();

assertEquals(ItemStatus.BORROWED, item.getStatus());
```

This confirms that your `borrow()` method performs the expected state transition.

### **Testing progress**

2 tests reviewed

1. `newItem_shouldBeAvailable()`
2. `borrow_shouldMarkItemAsBorrowed()`

### **Test 3: Reject borrowing an already borrowed item**

Your `borrow()` method contains this validation:

```
if (status != ItemStatus.AVAILABLE) {
    throw new IllegalStateException("Item is not available for borrowing.");
}
```

We need to verify that an item cannot be borrowed twice.

Create a test named:

```
borrow_shouldRejectAlreadyBorrowedItem()
```

Your test should:

1. Create a library item.
2. Borrow it once.
3. Attempt to borrow it again.
4. Verify that `IllegalStateException` is thrown.

You'll need the `assertThrows` static import.

Try implementing it yourself, then show me your updated class.

Correct! Your third test is implemented properly.

### **Review:&#x20;**`borrow_shouldRejectAlreadyBorrowedItem()`

```
LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
item.borrow();

assertThrows(IllegalStateException.class, item::borrow);
```

I particularly like your use of a **method reference**:

```
item::borrow
```

This is equivalent to:

```
() -> item.borrow()
```

Both tell JUnit which operation to execute and check for the expected exception.

Your test verifies that:

- The first borrowing succeeds.
- The second borrowing is rejected.
- The exception is `IllegalStateException`.

### **Testing progress**

3 tests reviewed

1. `newItem_shouldBeAvailable()`
2. `borrow_shouldMarkItemAsBorrowed()`
3. `borrow_shouldRejectAlreadyBorrowedItem()`

### **Test 4: Return a borrowed item**

Now let's test the reverse transition:

`BORROWED` → `AVAILABLE`

Create a test named:

```
returnItem_shouldMarkItemAsAvailable()
```

Your test should:

1. Create a library item.
2. Borrow it first.
3. Call `item.returnItem()`.
4. Verify that its status is `ItemStatus.AVAILABLE`.

Try implementing this one yourself. We'll review it before moving to the invalid return scenario.

Correct! Your fourth test is implemented properly.

### **Review:&#x20;**`returnItem_shouldMarkItemAsAvailable()`

```
LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
item.borrow();

item.returnItem();

assertEquals(ItemStatus.AVAILABLE, item.getStatus());
```

You correctly established the initial state before testing the return operation.

This verifies the transition:

`AVAILABLE` → `BORROWED` → `AVAILABLE`

It also confirms that `returnItem()` restores the item's availability.

### **Testing progress**

4 tests reviewed

1. `newItem_shouldBeAvailable()`
2. `borrow_shouldMarkItemAsBorrowed()`
3. `borrow_shouldRejectAlreadyBorrowedItem()`
4. `returnItem_shouldMarkItemAsAvailable()`

### **Test 5: Reject returning an available item**

Your `returnItem()` method contains this validation:

```
if (status != ItemStatus.BORROWED) {
    throw new IllegalStateException("Item is not currently borrowed.");
}
```

We need to verify that an item cannot be returned when it hasn't been borrowed.

Create:

```
returnItem_shouldRejectAvailableItem()
```

Your test should:

1. Create a new library item.
2. Do not call `borrow()`.
3. Call `returnItem()` inside `assertThrows()`.
4. Expect `IllegalStateException`.

Use a method reference if you like:

```
item::returnItem
```

Show me your implementation when ready.

Correct! Your fifth test is implemented properly.

### **Review:&#x20;**`returnItem_shouldRejectAvailableItem()`

```
LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);

assertThrows(IllegalStateException.class, item::returnItem);
```

This is a good negative test because you deliberately leave the item in its initial `AVAILABLE` state.

You verify that calling `returnItem()` in that state is rejected.

**Design principle:** An object's methods should enforce valid state transitions and prevent invalid operations.

### **Testing progress**

5 tests reviewed

1. `newItem_shouldBeAvailable()`
2. `borrow_shouldMarkItemAsBorrowed()`
3. `borrow_shouldRejectAlreadyBorrowedItem()`
4. `returnItem_shouldMarkItemAsAvailable()`
5. `returnItem_shouldRejectAvailableItem()`

### **Test 6: Retire an available item**

Now let's test another valid transition:

`AVAILABLE` → `RETIRED`

Create a test named:

```
retire_shouldMarkItemAsRetired()
```

Your test should:

1. Create a new library item.
2. Call `item.retire()`.
3. Verify that its status is `ItemStatus.RETIRED`.

Use `assertEquals()` as before.

Show me your implementation, and we'll review it before testing invalid retirement attempts.

Your sixth test is logically correct! There's just **one small spelling mistake** in your assertion.

You wrote:

```
assertEquaals(ItemStatus.RETIRED, item.getStatus());
```

Correct it to:

```
assertEquals(ItemStatus.RETIRED, item.getStatus());
```

### **Review:&#x20;**`retire_shouldMarkItemAsRetired()`

Your test correctly follows the expected sequence:

1. Create an available item.
2. Call `item.retire()`.
3. Verify that the status becomes `RETIRED`.

This tests the valid transition:

`AVAILABLE` → `RETIRED`

### **Testing progress**

6 tests reviewed

1. `newItem_shouldBeAvailable()`
2. `borrow_shouldMarkItemAsBorrowed()`
3. `borrow_shouldRejectAlreadyBorrowedItem()`
4. `returnItem_shouldMarkItemAsAvailable()`
5. `returnItem_shouldRejectAvailableItem()`
6. `retire_shouldMarkItemAsRetired()`

### **Test 7: Reject retiring a borrowed item**

Your `retire()` method explicitly prevents this:

```
if (status == ItemStatus.BORROWED) {
    throw new IllegalStateException("Item cannot be retired while borrowed.");
}
```

Create a test named:

```
retire_shouldRejectBorrowedItem()
```

Your test should:

1. Create a library item.
2. Borrow the item.
3. Attempt to retire it.
4. Verify that `IllegalStateException` is thrown.

Use `assertThrows()` and a method reference if you prefer.

Show me your implementation when ready.

Your seventh test is correct! The setup and expected exception are both appropriate.

### **Review:&#x20;**`retire_shouldRejectBorrowedItemOnce()`

```
LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
item.borrow();

assertThrows(IllegalStateException.class, item::retire);
```

You correctly:

1. Created an available item.
2. Changed its state to `BORROWED`.
3. Attempted to retire it.
4. Verified that the operation throws `IllegalStateException`.

**Small naming improvement:** Consider changing `retire_shouldRejectBorrowedItemOnce()` to:

```
retire_shouldRejectBorrowedItem()
```

The word `Once` isn't necessary because this test isn't checking repeated attempts.

### **Testing progress**

7 tests reviewed

1. `newItem_shouldBeAvailable()`
2. `borrow_shouldMarkItemAsBorrowed()`
3. `borrow_shouldRejectAlreadyBorrowedItem()`
4. `returnItem_shouldMarkItemAsAvailable()`
5. `returnItem_shouldRejectAvailableItem()`
6. `retire_shouldMarkItemAsRetired()`
7. `retire_shouldRejectBorrowedItem()`

### **Test 8: Reject retiring an already retired item**

Your `retire()` method also prevents this:

```
if (status == ItemStatus.RETIRED) {
    throw new IllegalStateException("Item is already retired.");
}
```

Create a test named:

```
retire_shouldRejectAlreadyRetiredItem()
```

Your test should:

1. Create a library item.
2. Retire it once.
3. Attempt to retire it again.
4. Verify that `IllegalStateException` is thrown.

Use `assertThrows()` with `item::retire`.

Show me your implementation. After that, we'll examine one additional state transition: whether a retired item can be borrowed.

Excellent. Your **eighth test is correct**, and the naming is now consistent.

## **Review:&#x20;**`LibraryItemTest`

8 tests reviewed

| Test                                     | What it verifies                 | Result  |
| ---------------------------------------- | -------------------------------- | ------- |
| `newItem_shouldBeAvailable`              | Initial state is AVAILABLE       | Correct |
| `borrow_shouldMarkItemAsBorrowed`        | Successful borrowing             | Correct |
| `borrow_shouldRejectAlreadyBorrowedItem` | Cannot borrow twice              | Correct |
| `returnItem_shouldMarkItemAsAvailable`   | Successful return                | Correct |
| `returnItem_shouldRejectAvailableItem`   | Cannot return an unborrowed item | Correct |
| `retire_shouldMarkItemAsRetired`         | Successful retirement            | Correct |
| `retire_shouldRejectBorrowedItem`        | Cannot retire a borrowed item    | Correct |
| `retire_shouldRejectAlreadyRetiredItem`  | Cannot retire twice              | Correct |

Your use of `assertThrows()` with method references is also correct:

```
assertThrows(IllegalStateException.class, item::retire);
```

It verifies that the method rejects an invalid state transition.

## **One additional test worth adding**

There's one important transition we haven't explicitly tested:

**Can a retired item be borrowed again?**

Our intended rule is that retirement is permanent. A retired item must never return to circulation.

Add this test:

`borrow_shouldRejectRetiredItem()`

Think through the three steps:

1. Create a new item.
2. Retire it.
3. Attempt to borrow it and assert that `IllegalStateException` is thrown.

This tests an important business rule, not just another line of code.

After adding it, we'll run `gradle build` and review the results.

Let's add the ninth test to `LibraryItemTest`.

### **Test 9: Borrowing a retired item must fail**

Add this method at the bottom of your test class:

```
@Test
void borrow_shouldRejectRetiredItem() {
    LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
    item.retire();

    assertThrows(IllegalStateException.class, item::borrow);
}
```

**Why are we testing this?**

Your `LibraryItem` should follow this rule:

- `AVAILABLE` → can be borrowed.
- `BORROWED` → cannot be borrowed again.
- `RETIRED` → can never be borrowed again.

This verifies that retirement is permanent.

Add the test, then send me your updated `LibraryItemTest.java`. We'll review it before running the build.

Excellent! Your ninth test is correct. It verifies that a retired item cannot re-enter circulation.

## `LibraryItemTest.java`**&#x20;review**

9 tests reviewed

All nine tests are correctly structured and cover the important state transitions and invalid operations.

Your coverage now includes:

| Initial state | Operation      | Expected result |
| ------------- | -------------- | --------------- |
| AVAILABLE     | `borrow()`     | BORROWED        |
| AVAILABLE     | `returnItem()` | Exception       |
| AVAILABLE     | `retire()`     | RETIRED         |
| BORROWED      | `borrow()`     | Exception       |
| BORROWED      | `returnItem()` | AVAILABLE       |
| BORROWED      | `retire()`     | Exception       |
| RETIRED       | `borrow()`     | Exception       |
| RETIRED       | `retire()`     | Exception       |

## **Next step: Run the tests**

From your Library Management System project root, execute:

```
gradle build
```

This will compile your project and run its tests.

**Send me the build output**, especially the final `BUILD SUCCESSFUL` or `BUILD FAILED` message. Then we'll mark `LibraryItemTest` as reviewed and move to `MemberTest`.

BUILD SUCCESSFUL
Excellent! Your LibraryItemTest suite passed, and Gradle completed all seven tasks successfully.
Updated testing progress
Test class	Tests reviewed	Status
BorrowingServiceTest	5	Passed
LateFeeCalculatorTest	6	Passed
BorrowingTransactionTest	6	Passed
LibraryItemTest	9	Passed
MemberTest	Pending	Not reviewed

Total: 26 tests reviewed and passing across four test classes.

The configuration-cache message is only a performance suggestion, not an error. You don't need to change anything because of it.
Next: Member tests
Let's inspect your existing MemberTest.java before deciding what additional coverage is needed.

Please share the complete contents of:

src/test/java/library/model/MemberTest.java

We'll review it one test at a time, just as we did with LibraryItemTest.

That's fine. We haven't created `MemberTest.java` yet, so we'll build it from scratch.

Before writing tests, let's confirm what behavior `Member` is responsible for.

Based on our implementation, `Member` has these responsibilities:

1. Store its member ID.
2. Store and update its name.
3. Start with `ACTIVE` status.
4. Allow activation and deactivation.

We'll write tests for these behaviors.

## **Step 1: Create&#x20;**`MemberTest.java`

Create the file here:

```
src/test/java/library/model/MemberTest.java
```

Start with the package declaration, imports, and empty test class:

```
package library.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemberTest {

}
```

**Your first test:** Verify that a newly created member has `ACTIVE` status.

Use the constructor:

```
new Member(1, "John");
```

Write the test yourself and send it to me for review. We'll build the remaining tests incrementally.


Correct! Your first `MemberTest` passes review.

```
@Test
void newMember_shouldBeActive() {
    Member member = new Member(1, "John");

    assertEquals(MemberStatus.ACTIVE, member.getStatus());
}
```

**Why this test matters:** It verifies the constructor's initialization behavior. Every newly registered member should start with `ACTIVE` status.

Test 1 reviewed

## **Step 2: Test member deactivation**

Next, let's verify that calling `deactivate()` changes the member's status.

Write a test named:

```
deactivate_shouldMarkMemberAsInactive()
```

Your test should:

1. Create a new member.
2. Call `member.deactivate()`.
3. Assert that the status is `MemberStatus.INACTIVE`.

Send me your implementation for review before we continue.

Correct! Your second test is well implemented.

```
@Test
void deactivate_shouldMarkMemberAsInactive() {
    Member member = new Member(1, "John");

    member.deactivate();

    assertEquals(MemberStatus.INACTIVE, member.getStatus());
}
```

It verifies the expected state transition:

`ACTIVE → INACTIVE`

2 tests reviewed

## **Step 3: Test member activation**

Now let's test the opposite transition.

A member who was previously deactivated should be able to become active again.

Create a test named:

```
activate_shouldMarkMemberAsActive()
```

Think through the sequence:

1. Create a member (initially ACTIVE).
2. Deactivate the member.
3. Call `activate()`.
4. Assert that the status is `MemberStatus.ACTIVE`.

Send me your implementation for review.

Excellent! Your third test is correct.

```
@Test
void activate_shouldMarkMemberAsActive() {
    Member member = new Member(1, "John");

    member.deactivate();
    member.activate();

    assertEquals(MemberStatus.ACTIVE, member.getStatus());
}
```

It verifies the complete state transition:

`ACTIVE → INACTIVE → ACTIVE`

This is important because activation should restore a previously deactivated member.

3 tests reviewed

## **Step 4: Test updating a member's name**

Your `Member` class also has a `setName()` method. We should verify that it updates the member's name correctly.

Create a test named:

```
setName_shouldUpdateMemberName()
```

Your test should:

1. Create a member named `"John"`.
2. Change the name to `"Michael"` using `setName()`.
3. Verify the result using `getName()`.

**Question:** Which JUnit assertion should you use to verify that the actual name is `"Michael"`?

Use that assertion in your fourth test and send me the implementation.

Correct! Your fourth test is implemented properly.

```
@Test
void setName_shouldUpdateMemberName() {
    Member member = new Member(1, "John");

    member.setName("Michael");

    assertEquals("Michael", member.getName());
}
```

You correctly used `assertEquals()` to compare the expected name with the actual name.

4 tests reviewed

## **Step 5: Test that the member ID remains unchanged**

Let's verify another important design decision in `Member`.

Remember, `memberId` is declared as:

```
private final int memberId;
```

That means the ID cannot be reassigned after the object is constructed.

Write a test named:

```
newMember_shouldKeepAssignedMemberId()
```

Your test should:

1. Create a member with ID `1`.
2. Retrieve its ID using `getMemberId()`.
3. Assert that the ID is `1`.

This verifies that the constructor correctly stores the member's identity.

Send me your updated `MemberTest.java` for review.

Correct! Your fifth test is well implemented.

```
@Test
void newMember_shouldKeepAssignedMemberId() {
    Member member = new Member(1, "John");

    assertEquals(1, member.getMemberId());
}
```

It verifies that the constructor correctly assigns the member ID and that the getter returns the expected value.

One clarification: `final` prevents reassignment of `memberId` inside the class. This test verifies the constructor and getter behavior, rather than directly proving that reassignment is impossible.

5 tests reviewed

## **Step 6: Test that the initial name is stored correctly**

We've tested updating a member's name. Let's also test the initial name supplied to the constructor.

Create a test named:

```
newMember_shouldKeepAssignedName()
```

Your test should:

1. Create a member with the name `"John"`.
2. Use `getName()` to retrieve the name.
3. Assert that the result is `"John"`.

This completes our basic constructor and getter coverage.

Send me your updated test class for review.

Excellent! Your sixth test is correct.

```
@Test
void newMember_shouldKeepAssignedName() {
    Member member = new Member(1, "John");

    assertEquals("John", member.getName());
}
```

It verifies that the constructor stores the supplied name correctly.

I also noticed you renamed:

```
deactivate_shouldMarkMemberAsInactive()
```

to:

```
deactivate_shouldSetStatusToInactive()
```

Both names are valid. Your new name is clear and consistent with the expected behavior.

## **MemberTest review**

6 tests reviewed

| Test                                   | Behavior covered         |
| -------------------------------------- | ------------------------ |
| `newMember_shouldBeActive`             | Default status           |
| `newMember_shouldKeepAssignedMemberId` | Constructor assigns ID   |
| `newMember_shouldKeepAssignedName`     | Constructor assigns name |
| `deactivate_shouldSetStatusToInactive` | Deactivation             |
| `activate_shouldMarkMemberAsActive`    | Reactivation             |
| `setName_shouldUpdateMemberName`       | Name modification        |

All six tests look correct.

## **Next step: Build verification**

Run this from your project root:

```
gradle build
```

Send me the output.

If successful, we'll mark `MemberTest` complete and review the overall test coverage of your Library Management System before deciding what comes next.

BUILD SUCCESSFUL
Great work! All your tests passed, including the six tests in MemberTest.

You also upgraded from Gradle 9.9.3 to Gradle 9.9.4. The welcome message simply announces the new version; it isn't an error.
Updated testing progress
Test class	Tests	Result
BorrowingServiceTest	5	Passed
LateFeeCalculatorTest	6	Passed
BorrowingTransactionTest	6	Passed
LibraryItemTest	9	Passed
MemberTest	6	Passed
Total	32	All passed

Testing milestone
32 / 32
Reviewed tests across five test classes


All five test classes have passed.

What you've accomplished
You've tested several important engineering concepts:
- Object initialization and constructor behavior.
- Encapsulation and controlled state changes.
- Valid and invalid state transitions.
- Business rules and exception handling.
- Date-dependent calculations using an injected Clock.
- Service coordination between domain objects.
More importantly, you're learning to test not just whether code works, but also whether it correctly rejects invalid operations.
Next: Review overall project testing
Before moving forward, I want to inspect the current project structure and test coverage against our agreed requirements.

Please share your current src/test/java directory structure, including the package folders and test files.

We'll identify any missing tests before considering this testing milestone complete.

Thanks! I can see your project structure clearly. Your test directory is organized by package, which is the right approach: tests mirror the packages of the classes they test.

## **What I can see**

**Main source**

```
src/main/java/library/
├── model/
│   ├── ItemStatus.java
│   ├── ItemType.java
│   ├── LibraryItem.java
│   ├── Member.java
│   └── MemberStatus.java
├── service/
│   ├── BorrowingService.java
│   └── LateFeeCalculator.java
└── Main.java
```

**Test source (visible portion)**

```
src/test/java/library/
└── model/
    ├── BorrowingTransactionTest.java
    ├── LibraryItemTest.java
    └── MemberTest.java
```

## **Two things to verify**

1\. **Service tests:** I can't see whether `BorrowingServiceTest.java` and `LateFeeCalculatorTest.java` are under a `service` test package because the screenshot cuts off below `model`.

2\. **BorrowingTransaction.java:** I don't see this file in the visible `src/main/java/library/model/` listing, although your `BorrowingTransactionTest` exists and your earlier build succeeded. Let's confirm its location.

**Could you send another screenshot with the&#x20;**`src/test/java/library`**&#x20;tree scrolled down and the complete&#x20;**`src/main/java/library/model`**&#x20;listing visible?**

Then we can verify the structure before deciding whether any test coverage is missing.

Thanks! This screenshot gives us a better view of your project structure.

Your test directory is organized correctly. You have separate `model` and `service` test packages, matching your production packages.

## **1. Structure review**

Package organization looks correct

Based on the screenshot:

```
src/
├── main/java/library/
│   ├── model/
│   │   ├── LibraryItem.java
│   │   ├── Member.java
│   │   └── MemberStatus.java
│   ├── service/
│   │   ├── BorrowingService.java
│   │   └── LateFeeCalculator.java
│   └── Main.java
│
└── test/java/library/
    ├── model/
    │   ├── BorrowingTransactionTest.java
    │   ├── LibraryItemTest.java
    │   └── MemberTest.java
    └── service/
```

The `service` test folder is collapsed, so I cannot yet confirm its contents.

## **2. Two things to verify**

**A. Service tests**

We previously reviewed:

- `BorrowingServiceTest.java` — 5 tests
- `LateFeeCalculatorTest.java` — 6 tests

I want to confirm both files are actually inside `src/test/java/library/service/`.

**B. BorrowingTransaction source file**

I can see `BorrowingTransactionTest.java`, but `BorrowingTransaction.java` isn't visible in the current screenshot.

Since your tests compile successfully, I don't want to assume anything is missing. Let's just verify its location.

## **Next step**

Please do two small things:

1. Expand `src/test/java/library/service/` in VS Code.
2. Use `Ctrl + P`, type `BorrowingTransaction.java`, and check whether VS Code finds the file.

Send me the result. Then we'll finish the structural review and identify any remaining testing gaps.

Great! That confirms `BorrowingTransaction.java` exists. There's no missing production class.

Our structural review is nearly complete.

### **Current verification**

| Item                        | Status            |
| --------------------------- | ----------------- |
| `model` source classes      | Verified          |
| `BorrowingTransaction.java` | Confirmed present |
| `model` test classes        | Verified          |
| `service` test classes      | Still to confirm  |

**One last thing:** Expand `src/test/java/library/service/` and tell me whether it contains:

- `BorrowingServiceTest.java`
- `LateFeeCalculatorTest.java`

Once confirmed, we'll finalize the testing structure review and identify any remaining gaps.

Perfect! That confirms both service test files are present.

Project test structure verified

## **Final testing structure**

Your project now has five test classes organized into two packages:

```
src/test/java/library/
├── model/
│   ├── BorrowingTransactionTest.java
│   ├── LibraryItemTest.java
│   └── MemberTest.java
└── service/
    ├── BorrowingServiceTest.java
    └── LateFeeCalculatorTest.java
```

### **Testing results**

| Test class               | Tests  |
| ------------------------ | ------ |
| BorrowingTransactionTest | 6      |
| LibraryItemTest          | 9      |
| MemberTest               | 6      |
| BorrowingServiceTest     | 5      |
| LateFeeCalculatorTest    | 6      |
| **Total**                | **32** |

All 32 tests passed in your latest `gradle test` run.

## **Next: Test coverage audit**

Before declaring testing complete, let's distinguish two things:

- **Test execution:** Does the code pass the tests?
- **Test coverage:** Have we tested the important business rules and failure scenarios?

Passing 32 tests doesn't automatically mean every requirement is covered.

Let's start with `BorrowingService`.

**One scenario to investigate:** What happens when a member attempts to borrow a `RETIRED` item?

Your `LibraryItem` already prevents borrowing retired items, and `BorrowingService` checks item availability. However, we should verify that the service itself rejects this scenario.

Would you share your current `BorrowingServiceTest.java` so we can inspect its coverage before adding anything?

Now we have the correct `BorrowingServiceTest.java`. Let's review its five existing tests.

## **1. Existing test coverage**

5 tests reviewed

| Test                                                         | What it verifies                              | Result  |
| ------------------------------------------------------------ | --------------------------------------------- | ------- |
| `borrowItem_shouldCreateTransactionAndMarkItemAsBorrowed`    | Creates a transaction and updates item status | Correct |
| `borrowItem_shouldRejectInactiveMember`                      | Rejects inactive members                      | Correct |
| `borrowItem_shouldRejectAlreadyBorrowedItem`                 | Prevents borrowing an unavailable item        | Correct |
| `returnItem_shouldCompleteTransactionAndMarkItemAsAvailable` | Completes transaction and releases item       | Correct |
| `returnItem_shouldRejectAlreadyCompletedTransaction`         | Prevents duplicate returns                    | Correct |

Your use of `assertSame()` is particularly appropriate here. You're checking that the transaction references the exact same `Member` and `LibraryItem` objects passed to the service.

## **2. Missing scenario: Retired items**

Let's return to our original question.

Your service checks:

```
if (item.getStatus() != ItemStatus.AVAILABLE) {
    throw new IllegalStateException("Item is not available for borrowing.");
}
```

This should reject both `BORROWED` and `RETIRED` items.

However, we haven't explicitly tested the retired-item scenario through `BorrowingService`.

### **Your next exercise**

Add this test:

```
borrowItem_shouldRejectRetiredItem()
```

Expected behavior:

1. Create an active member.
2. Create a library item.
3. Retire the item using `item.retire()`.
4. Attempt to borrow it through `borrowingService.borrowItem()`.
5. Assert that `IllegalStateException` is thrown.
6. Verify that the item's status remains `RETIRED`.

**Why verify the final status?**

Because rejecting an operation should not accidentally change the item's state.

Write the test yourself and send me your implementation. We'll review it before investigating the next coverage gap.

Excellent! Your sixth `BorrowingServiceTest` is correct. You've implemented the retired-item scenario exactly as intended.

## **Code review**

```
@Test
void borrowItem_shouldRejectRetiredItem() {
    Member member = new Member(1, "John");
    LibraryItem item = new LibraryItem("B001", "Clean Code", ItemType.BOOK);
    item.retire();
    BorrowingService borrowingService = new BorrowingService();

    assertThrows(IllegalStateException.class, () -> {
        borrowingService.borrowItem(member, item);
    });

    assertEquals(ItemStatus.RETIRED, item.getStatus());
}
```

Two important things you're verifying:

1. The service rejects the borrowing request.
2. The item remains `RETIRED` after the rejected request.

That second assertion is valuable because it checks that a failed operation doesn't accidentally modify the object's state.

6 tests reviewed

## **Next coverage question: Can inactive members return items?**

Consider this scenario:

- John borrows a book while his membership is active.
- His membership is subsequently deactivated.
- John returns the borrowed book.

**Should the system allow the return?**

Think about the difference between borrowing and returning. What would happen to the library if inactive members were prevented from returning borrowed items?

Answer in your own words first. We'll use your reasoning to decide whether another test is necessary.

Exactly right! Your reasoning is sound.

**Borrowing and returning have different business rules.**

- **Borrowing:** Requires an active membership because the library is granting access to its resources.
- **Returning:** Should be allowed regardless of membership status because the library must recover its borrowed property.

If we prevented inactive members from returning books, the library could end up with overdue items that members are unable to return.

## **Next exercise: Test this business rule**

Let's add a seventh test to `BorrowingServiceTest`.

Name it:

```
returnItem_shouldAllowInactiveMemberToReturnItem()
```

Follow this sequence:

1. Create an active member.
2. Create an available library item.
3. Borrow the item through `BorrowingService`.
4. Deactivate the member.
5. Return the item through `BorrowingService`.
6. Verify:
   - The transaction is no longer active.
   - The item's status is `ItemStatus.AVAILABLE`.
   - The transaction has a non-null return date.

**Important design observation:** We should not add an active-member check to `returnItem()`. Membership status should not prevent the return of library property.

Write the test yourself and send it for review.

Excellent! Your seventh test is correctly implemented. You followed the business rule and tested the complete return process.
Code review
Your sequence is correct:
BorrowingTransaction transaction = borrowingService.borrowItem(member, item);
member.deactivate();

borrowingService.returnItem(transaction);


Notice the order: John borrows the item while active, then becomes inactive, and only afterward returns it.

Your assertions are also correct:
assertFalse(transaction.isActive());
assertEquals(ItemStatus.AVAILABLE, item.getStatus());
assertNotNull(transaction.getReturnDate());


They verify that:
- The transaction is completed.
- The item becomes available.
- The return date is recorded.
7 tests reviewed
Updated BorrowingService coverage
Scenario	Status
Successful borrowing	Covered
Reject inactive member	Covered
Reject already borrowed item	Covered
Reject retired item	Covered
Successful return	Covered
Return by inactive member	Covered
Reject duplicate return	Covered
Next step: Build verification
Run:
gradle test


Send me the result before we continue.

One important distinction: these seven tests cover the scenarios we've identified so far. We'll still examine other business rules and edge cases before declaring the service testing complete.

BUILD SUCCESSFUL
Excellent! Your updated BorrowingServiceTest passed all seven tests.

The Gradle configuration-cache message is optional performance advice. No action is required.
Updated testing progress
Test class	Tests	Status
BorrowingTransactionTest	6	Passed
LibraryItemTest	9	Passed
MemberTest	6	Passed
BorrowingServiceTest	7	Passed
LateFeeCalculatorTest	6	Passed
Total	34	Passed
34 / 34
Tests passing

Across five test classes, based on the latest successful test run.

Next: LateFeeCalculator coverage audit
Let's inspect the remaining service test class.

I want to check whether we've covered these important business rules:
1. No fee when returned on the due date.
2. No fee when returned early.
3. Correct fee for overdue completed transactions.
4. Correct fee for overdue active transactions.
5. No fee for active transactions that aren't overdue.
We've previously reviewed these scenarios, but let's investigate whether there are any meaningful gaps.

Please share your current LateFeeCalculatorTest.java in full. We'll review it before adding any tests.

Thanks! I've reviewed your complete LateFeeCalculatorTest.java.

Your six existing tests are well structured. Let's examine the coverage.
1. Existing test coverage
Test	Expected behavior	Result
Returned on due date	₱0	Covered
Returned before due date	₱0	Covered
Returned 3 days late	₱15	Covered
Active transaction, 5 days overdue	₱25	Covered
Active transaction, not overdue	₱0	Covered
Constructor receives null Clock	Reject with NullPointerException	Covered
Your use of Clock.fixed() is particularly good. It makes tests deterministic instead of depending on the actual date when the tests run.
2. One additional scenario to test
There's one useful boundary condition missing:

What happens when an active transaction is exactly on its due date?

You already tested an active transaction that is not yet overdue and one that is five days overdue. But we haven't tested the exact transition point.

Consider:
- Due date: January 10, 2026.
- Current date: January 10, 2026.
- Transaction: Still active.
Expected late fee: ₱0.00
Your exercise
Create a test named:
activeTransactionOnDueDateHasNoFee()


Use the existing helpers:
- calculatorAt(...)
- transactionDueOn(...)
Then assert that the calculated fee is 0.0, with the same delta you used in your other tests.

Why does this matter?

It verifies that the due date itself is not counted as an overdue day. The first late-fee day should be January 11.

Send me your implementation for review before we move on.

Your new test is **correct**.

```
@Test
void activeTransactionOnDueDateHasNoFee() {
    LateFeeCalculator calculator = calculatorAt(LocalDate.of(2026, 1, 10));
    BorrowingTransaction transaction = transactionDueOn(LocalDate.of(2026, 1, 10));

    assertEquals(0.0, calculator.calculateLateFee(transaction), 0.001);
}
```

### **Why this test matters**

It verifies the exact boundary between on-time and overdue:

| Current date | Due date | Expected fee |
| ------------ | -------- | ------------ |
| Jan 9        | Jan 10   | ₱0           |
| Jan 10       | Jan 10   | ₱0           |
| Jan 11       | Jan 10   | ₱5           |
| Jan 15       | Jan 10   | ₱25          |

Your test confirms that the due date itself is not counted as an overdue day.

### **Next task**

Run this command from your Library Management System project root:

```
gradle test
```

Send me the output. We'll verify the complete test suite before continuing the audit.

Build successful

Your complete test suite passed, including the new active-transaction due-date boundary test.

The configuration-cache message is only a performance suggestion, not an error.

### **Updated testing progress**

| Test class               | Tests  |
| ------------------------ | ------ |
| MemberTest               | 6      |
| LibraryItemTest          | 9      |
| BorrowingTransactionTest | 6      |
| BorrowingServiceTest     | 7      |
| LateFeeCalculatorTest    | 7      |
| **Total**                | **35** |

### **Next: Testing audit checkpoint**

We've now reviewed the tests for all five classes.

Before adding more tests, let's examine the remaining risk in `BorrowingService`: **what happens if an item is returned directly through&#x20;**`LibraryItem.returnItem()`**&#x20;instead of through&#x20;**`BorrowingService.returnItem()`**?**

This is the consistency issue we identified earlier.

Would you like to investigate that next, one step at a time?

Let's investigate the consistency issue without changing your implementation yet.

### **Step 1: Understand the scenario**

Suppose a member borrows a book.

Initially:

| Object                 | State    |
| ---------------------- | -------- |
| `BorrowingTransaction` | Active   |
| `LibraryItem`          | BORROWED |

Now imagine someone calls:

```
item.returnItem();
```

directly, instead of using:

```
borrowingService.returnItem(transaction);
```

The item becomes `AVAILABLE`, but the transaction remains active because `recordReturn()` was never called.

We now have inconsistent states:

| Object                 | State     |
| ---------------------- | --------- |
| `BorrowingTransaction` | Active    |
| `LibraryItem`          | AVAILABLE |

### **Your task**

Before we discuss solutions, answer this:

**Why is this inconsistent state a problem for the Library Management System?**

Think about what could happen if another member tries to borrow that same book while the original transaction is still active.

Explain it in your own words.

Correct. You've identified the core problem: **the system can lose track of who is responsible for a borrowed item.**

Your explanation identifies three consequences:

1. **Conflicting state:** The item says `AVAILABLE`, but its transaction says it is still borrowed.
2. **Duplicate active transactions:** Another member could borrow the same physical item.
3. **Incorrect business records:** Overdue calculations and responsibility tracking become unreliable.

### **Step 2: Identify the design responsibility**

Let's look at the two methods:

- `LibraryItem.returnItem()` changes the item's status.
- `BorrowingTransaction.recordReturn()` records when the borrowing period ends.

Both methods modify different parts of what should represent one business operation: returning an item.

**Question:** Which class should be responsible for coordinating the complete return operation?

A. `LibraryItem`

B. `BorrowingTransaction`

C. `BorrowingService`

Choose one and explain why.

The correct answer is **C.&#x20;**`BorrowingService`, not B.

Here's why:

- `LibraryItem` is responsible for its own state, such as `AVAILABLE` and `BORROWED`.
- `BorrowingTransaction` is responsible for recording borrowing details, including the return date.
- `BorrowingService` coordinates the complete borrowing and returning operations.

Think of the service as the coordinator: it ensures both objects are updated as part of one business operation.

### **Let's check your understanding**

Why shouldn't `BorrowingTransaction` directly change the status of its associated `LibraryItem`?

Consider the Single Responsibility Principle and the relationship between these two classes.

Because `BorrowingTransaction` and `LibraryItem` have different responsibilities.

Let's break it down.

### **1. What does&#x20;**`BorrowingTransaction`**&#x20;know?**

It records the details of a borrowing operation:

- Who borrowed the item.
- Which item was borrowed.
- When it was borrowed.
- When it is due.
- When it was returned.

Its responsibility is to maintain the borrowing record.

### **2. What does&#x20;**`LibraryItem`**&#x20;know?**

It manages the item's own state:

- Is it available?
- Is it borrowed?
- Is it retired?
- Can it be borrowed or returned?

Its responsibility is to maintain the item's lifecycle.

### **3. Why shouldn't the transaction control the item?**

Imagine adding this method to `BorrowingTransaction`:

```
public void recordReturn(LocalDate returnDate) {
    this.returnDate = returnDate;
    this.libraryItem.returnItem();
}
```

Now `BorrowingTransaction` does two things:

1. Updates its own return record.
2. Changes another object's state.

This creates tighter coupling between the two classes. The transaction now needs to know how to coordinate the item's lifecycle.

Instead, `BorrowingService` should coordinate both operations:

```
BorrowingService
       |
       |-- records the return
       |
       |-- makes the item available
       |
       v
Operation completed
```

This keeps each class focused on its responsibility.

### **Important distinction**

The Single Responsibility Principle doesn't mean a class can only have one method or modify one field. It means a class should have one cohesive responsibility.

### **Your next question**

If `BorrowingService` coordinates the return, should we make `LibraryItem.returnItem()` private so that other classes cannot bypass the service?

What do you think, and why?

Your reasoning is sound, and there's an important distinction here: **encapsulation is about protecting valid state, not simply restricting access.**

You're also correct that making `returnItem()` private would prevent `BorrowingService` from calling it.

I agree with your assessment:

- `LibraryItem.returnItem()` should enforce the item's state transition.
- `BorrowingTransaction.recordReturn()` should enforce the transaction's return rules.
- `BorrowingService` should coordinate the complete operation.

One qualification: package-private access only works as an access boundary if the classes that need to call the method are organized appropriately. Java packages are not a general-purpose friendship mechanism.

### **Step 3: Protect the complete return operation**

There's still one important problem in our current implementation:

```
transaction.recordReturn(LocalDate.now());
transaction.getLibraryItem().returnItem();
```

Suppose the item has already been returned directly through `LibraryItem.returnItem()`.

The first statement succeeds, but the second throws an exception because the item is already `AVAILABLE`.

The result is a partially completed operation:

- Transaction: completed.
- Item: available.
- Service: reports failure.

This is a consistency problem even though both domain methods individually validate their state.

**Your next task:**

Before changing either object, what should `BorrowingService.returnItem()` check to ensure the return operation can proceed?

Think about the two conditions that must be true before the service starts modifying state.

Let's work through it.

Before changing either object, `BorrowingService.returnItem()` should validate **two conditions**:

1. The borrowing transaction must still be active.
   - Otherwise, someone is attempting to return an already completed transaction.
2. The associated library item must still have `BORROWED` status.
   - Otherwise, the item may already have been returned or its state may be inconsistent.

You already check the first condition:

```
if (!transaction.isActive()) {
    throw new IllegalStateException("This transaction has already been completed.");
}
```

### **Your task**

Add the second validation immediately after the existing transaction validation.

Use:

- `transaction.getLibraryItem().getStatus()`
- `ItemStatus.BORROWED`

If the item isn't borrowed, throw an `IllegalStateException`.

**Don't change the two state-modifying statements yet.** Send me your updated `returnItem()` method, and we'll review it before proceeding.

Before we proceed, let's complete the current step rather than skip the validation.

Open `BorrowingService.java` and locate:

```
public void returnItem(BorrowingTransaction transaction)
```

Add a check after the existing active-transaction validation.

The condition should verify that:

```
transaction.getLibraryItem().getStatus()
```

is equal to:

```
ItemStatus.BORROWED
```

If it isn't, throw `IllegalStateException`.

**Send me your updated method.** I'll review it before we discuss how to prevent partial state changes.

Your implementation is correct. Both validations are in the right place, before either object is modified.

### **Review**

```
if (!transaction.isActive()) {
    throw new IllegalStateException("This transaction has already been completed.");
}

if (transaction.getLibraryItem().getStatus() != ItemStatus.BORROWED) {
    throw new IllegalStateException("Item is not currently borrowed.");
}
```

These checks protect two invariants:

| Validation            | Protects                                                        |
| --------------------- | --------------------------------------------------------------- |
| Transaction is active | Prevents duplicate returns                                      |
| Item is BORROWED      | Prevents returning an item that is already available or retired |

### **But there's another design consideration**

Your current implementation still has this sequence:

```
transaction.recordReturn(LocalDate.now());
transaction.getLibraryItem().returnItem();
```

The validations reduce the risk of failure, but they don't guarantee that both state changes will always succeed. For example, another operation could change the item between validation and modification in a concurrent application.

We won't introduce concurrency handling yet.

### **Next task: Add a regression test**

Let's verify the inconsistency scenario we originally identified.

In `BorrowingServiceTest`, write a test named:

`returnItem_shouldRejectItemAlreadyReturnedDirectly`

The test should:

1. Create a member and library item.
2. Borrow the item through `BorrowingService`.
3. Return the item directly through `LibraryItem.returnItem()`.
4. Attempt to return the transaction through `BorrowingService`.
5. Expect `IllegalStateException`.
6. Verify that the transaction remains active.

**Important:** Also verify that the item remains `AVAILABLE`.

Write the test yourself and send it for review.

Your new regression test is **correct and complete**.

### **Review:&#x20;**`returnItem_shouldRejectItemAlreadyReturnedDirectly()`

You covered all the important steps:

1. Created a member and item.
2. Borrowed the item through `BorrowingService`.
3. Returned the item directly through `LibraryItem.returnItem()`.
4. Attempted to return the transaction through the service.
5. Verified that the service rejected the operation.

Your assertions are particularly important:

```
assertTrue(transaction.isActive());
assertNull(transaction.getReturnDate());
assertEquals(ItemStatus.AVAILABLE, item.getStatus());
```

They verify that the service's validation prevents the transaction from being modified when the item is already available.

### **Current testing coverage**

You now have **8 tests in&#x20;**`BorrowingServiceTest`, including the new regression test.

### **Next step**

Run:

```
gradle test
```

Send me the output.

After that, we'll examine a deeper design question: whether allowing callers to return an item directly is compatible with the consistency rules of our library system.

Build successful

All tests passed, including the new regression test.

Your updated test count is **36 tests across five test classes**.

### **Next: A deeper design decision**

We've confirmed that `BorrowingService` rejects a return when the item has already been returned directly.

However, our design still permits this:

```
item.returnItem();
```

That means any caller with access to the item can bypass the service's coordination.

Let's consider two possible designs:

**Design A — Keep&#x20;**`returnItem()`**&#x20;public**

- `LibraryItem` protects its own state.
- Other classes can invoke its state transitions.
- `BorrowingService` validates consistency when coordinating operations.
- Direct calls can still create inconsistent transaction records.

**Design B — Restrict&#x20;**`returnItem()`**&#x20;access**

- Only appropriately authorized code can perform the transition.
- Callers are encouraged to use the service.
- The service becomes the intended entry point for the complete return operation.

**My question:**

For our Library Management System, which design would you choose, A or B?

Consider that returning an item is a business operation involving both the item and its borrowing transaction. Explain your reasoning.

I would choose **Design B: Restrict direct access to&#x20;**`LibraryItem.returnItem()`, while keeping `LibraryItem` responsible for validating its own state transitions.

Here's my reasoning.

### **1. Returning an item is a complete business operation**

Returning a book involves two coordinated changes:

- The `BorrowingTransaction` must record the return date.
- The `LibraryItem` must transition from `BORROWED` to `AVAILABLE`.

Neither change alone represents a properly completed return.

### **2. BorrowingService should coordinate the operation**

`BorrowingService` is the appropriate place to coordinate both objects because it owns the borrowing and returning workflows.

The intended flow is:

**BorrowingService.returnItem(transaction)**

**1. Validate**

Transaction is active and item is BORROWED.

**2. Update transaction**

Record the return date.

**3. Update item**

Change status to AVAILABLE.

Return completed

### **3. Encapsulation helps protect business rules**

If `returnItem()` remains publicly accessible, other classes can bypass the coordinated workflow.

Restricting access makes it harder for callers to accidentally create inconsistent states.

However, there's an important Java detail:

If `BorrowingService` and `LibraryItem` are in different packages, package-private access won't work. Your current project places them in:

- `library.model`
- `library.service`

Therefore, we'd need to consider a different access design rather than simply removing `public`.

### **4. One additional consideration**

Restricting access does not automatically guarantee atomicity.

If updating the transaction succeeds but updating the item fails, we can still have a partial operation. We should eventually design the operation so validation and state changes are coordinated safely.

**My conclusion:** Design B is the better direction for this project because it protects the integrity of borrowing records and makes `BorrowingService` the entry point for borrowing workflows.

I would keep this as a design decision for now and examine the Java access-control options before changing your code.

Let's proceed by examining the Java access-control options before modifying your implementation.

## **Step 1: Understand the package boundary**

Your current project has this structure:

```
library/
├── model/
│   ├── LibraryItem.java
│   └── BorrowingTransaction.java
│
└── service/
    └── BorrowingService.java
```

Java provides four access levels:

| Modifier        | Same class | Same package | Subclass in another package | Other classes |
| --------------- | ---------- | ------------ | --------------------------- | ------------- |
| `private`       | Yes        | No           | No                          | No            |
| package-private | Yes        | Yes          | No                          | No            |
| `protected`     | Yes        | Yes          | Yes\*                       | No            |
| `public`        | Yes        | Yes          | Yes                         | Yes           |

*Protected access from another package has additional restrictions involving inheritance.*

### **The problem**

If you change:

```
public void returnItem()
```

to:

```
void returnItem()
```

the method becomes package-private.

But `BorrowingService` is in `library.service`, while `LibraryItem` is in `library.model`.

Consequently, `BorrowingService` can no longer call it.

## **Step 2: Consider the design alternatives**

There are two reasonable directions:

**Option A — Move coordination into the model package**

Keep the state-changing methods package-private and introduce a coordinator in `library.model`.

**Option B — Keep the service package and use a public domain operation**

Keep `LibraryItem.returnItem()` public, but establish `BorrowingService` as the intended application entry point. Accept that Java access modifiers alone cannot prevent other callers from bypassing it.

Neither option is automatically perfect.

## **Your task**

Before choosing, consider this question:

**Should&#x20;**`BorrowingService`**&#x20;be allowed to directly manipulate the internal state of&#x20;**`LibraryItem`**, or should&#x20;**`LibraryItem`**&#x20;expose only operations that represent valid changes to its own state?**

I lean toward the second principle: an object should protect its own invariants, while the service coordinates the larger workflow.

What do you think?

For our Library Management System, I recommend Option B: Keep BorrowingService in the service package and let LibraryItem expose validated public operations.

This is the better choice for your current project structure.
Why I recommend Option B
Your classes have distinct responsibilities:
Class	Responsibility
LibraryItem	Protect its own state and enforce valid transitions.
BorrowingTransaction	Maintain borrowing and return records.
BorrowingService	Coordinate borrowing and returning operations.
This follows an important object-oriented principle:

An object should control its own state, while a service coordinates operations involving multiple objects.

What the design looks like
Keep this method public:
public void returnItem() {
    if (status != ItemStatus.BORROWED) {
        throw new IllegalStateException("Item is not currently borrowed.");
    }

    status = ItemStatus.AVAILABLE;
}


And let BorrowingService coordinate the operation:
public void returnItem(BorrowingTransaction transaction) {
    // Validate transaction and item.

    // Coordinate the return.
}


What about the direct-call problem?
This design does not completely prevent someone from calling LibraryItem.returnItem() directly.

However, we can establish a clear architectural rule:
- Application workflows must use BorrowingService.
- Domain objects enforce their own invariants.
- Direct state transitions should not be used to bypass application workflows.
In a larger system, we could introduce stronger architectural boundaries or redesign the domain model.

Our next step
I recommend keeping the existing access modifiers unchanged for now.

Instead, let's investigate a more important issue: how to prevent a partially completed return operation if one state change succeeds and the next fails.

This is the next design problem worth solving before adding more functionality.

Let's examine the next issue: partial state changes during a return operation.
Step 1: Understand the problem
Your current BorrowingService.returnItem() performs these operations:
transaction.recordReturn(LocalDate.now());
transaction.getLibraryItem().returnItem();


Consider this hypothetical situation:
1. The transaction successfully records its return date.
2. The item fails to transition to AVAILABLE.


The resulting state would be:
Object	State
BorrowingTransaction	Completed
LibraryItem	BORROWED
The system now has another inconsistency.
Step 2: Understand the design principle
We want to avoid modifying either object until we're confident that the operation can proceed.

This is called validation before mutation.

Your current implementation already does this:
if (!transaction.isActive()) {
    throw new IllegalStateException("This transaction has already been completed.");
}

if (transaction.getLibraryItem().getStatus() != ItemStatus.BORROWED) {
    throw new IllegalStateException("Item is not currently borrowed.");
}


That's a good start.

However, we should distinguish two things:
- Validation: Checking whether an operation is allowed.
- Atomicity: Ensuring that an operation either completes entirely or has no partial effect.
Validation alone does not guarantee atomicity, especially with concurrent operations or unexpected failures.

Step 3: Your design exercise
Before we discuss implementation, consider this question:

Suppose we introduce a method in BorrowingTransaction that validates whether a return date is acceptable without actually recording it.

For example:
validateReturnDate(LocalDate returnDate);


Then the service could:
1. Validate the transaction.
2. Validate the item.
3. Validate the return date.
4. Perform the state changes.
Would this improve the design? Why or why not?

Think about whether separating validation from mutation makes the return operation safer and easier to reason about.

Let's proceed. I'll explain the design decision first, then give you one implementation task.
Step 4: Separate validation from mutation
Yes, introducing validateReturnDate() can improve the design.

Currently, BorrowingTransaction.recordReturn() performs two responsibilities:
1. Checks whether the return date is valid.
2. Changes the transaction's state by recording the date.
We can separate those responsibilities.

In BorrowingTransaction:
public void validateReturnDate(LocalDate returnDate) {
    if (returnDate == null) {
        throw new IllegalArgumentException("Return date cannot be null.");
    }

    if (!isActive()) {
        throw new IllegalStateException("Transaction has already been completed.");
    }

    if (returnDate.isBefore(borrowDate)) {
        throw new IllegalArgumentException("Return date cannot be before borrow date.");
    }
}

Then recordReturn() can reuse that validation:
public void recordReturn(LocalDate returnDate) {
    validateReturnDate(returnDate);
    this.returnDate = returnDate;
}


This gives us a useful distinction:
Method	Responsibility
validateReturnDate()	Check whether the return is valid.
recordReturn()	Validate and update the transaction.
Step 5: Why this helps
The service can validate both objects before changing either one:
BorrowingService
1. Validate transaction

Is it active? Is the date valid?

2. Validate item

Is its status BORROWED?

3. Perform mutations

Record return date and release item.


This reduces the chance of partial updates caused by predictable validation failures.

It still does not guarantee true atomicity under concurrency or unexpected runtime failures. We can address that separately if needed.

Your task
Let's implement this gradually.

Open BorrowingTransaction.java.

Add a method named:
validateReturnDate(LocalDate returnDate)
Move the existing return-date validation logic from recordReturn() into this new method.

Do not change recordReturn() yet.

Send me your updated BorrowingTransaction.java, and I'll review it before we continue.

Your new validateReturnDate() method is correct. All three validation rules have been transferred accurately.

However, there's one small improvement we should make before continuing.
Step 1 review: Avoid duplicated validation logic
Currently, both methods contain essentially the same checks:
- Return date cannot be null.
- Transaction must still be active.
- Return date cannot precede the borrowing date.
If we maintain these checks in two places, a future change could update one method but accidentally leave the other unchanged.

We can avoid that duplication by having recordReturn() reuse validateReturnDate().

Your next task
Replace the validation statements inside recordReturn() with a call to:
validateReturnDate(returnDate);


Then retain the assignment that updates the transaction:
this.returnDate = returnDate;

The resulting responsibility should be:
- validateReturnDate() checks the rules.
- recordReturn() validates and records the return.
Make that small change and send me the updated method.

We won't modify BorrowingService until this is complete.


Correct. Your refactoring is clean and the duplicated validation logic is gone.

What improved?
Previously, recordReturn() maintained its own validation rules. Now it delegates that responsibility:

public void recordReturn(LocalDate returnDate) {
    validateReturnDate(returnDate);
    this.returnDate = returnDate;
}

This gives us one authoritative place for return-date validation.

Next step: Update BorrowingService
Now we want BorrowingService to validate the return date before modifying either object.

Open BorrowingService.java and locate returnItem().

Add this call after the existing transaction and item status checks:
transaction.validateReturnDate(LocalDate.now());


Do not remove or rearrange the existing state-changing statements yet.

Your task: Make that one change and send me the updated returnItem() method.

We'll review the sequence before changing anything else.


Your implementation is structurally correct. You've added the validation before the state changes.

However, I noticed one small improvement worth making.

Issue: Calling LocalDate.now() twice
Currently:

transaction.validateReturnDate(LocalDate.now());
transaction.recordReturn(LocalDate.now());

Both calls independently obtain the current date.

Usually they'll return the same date, but it's better to capture the date once and reuse it. This ensures both operations use exactly the same value.
Your next task
At the beginning of the return operation, create a local variable:
LocalDate returnDate = LocalDate.now();

Then pass returnDate to both methods.

Your intended sequence should be:
1. Capture the return date.
2. Validate that the transaction is active.
3. Validate that the item is borrowed.
4. Validate the return date.
5. Record the return.
6. Return the item.
Make that change and send me the updated method.

One important note: This improves consistency of the date used, but we haven't yet guaranteed atomicity of the two state changes. That's the next design question.

Good. Your updated method is correct, and both validation and recording now use the same returnDate.
Current return workflow
Step	Operation	Purpose
1	Capture returnDate	Use one consistent date
2	Check transaction	Reject completed transactions
3	Check item status	Reject items not borrowed
4	Validate return date	Protect transaction rules
5	Record return	Complete transaction
6	Return item	Make item available

One important design issue remains
Look at these final two statements:
transaction.recordReturn(returnDate);
transaction.getLibraryItem().returnItem();
Even after validation, the second operation could theoretically fail.

For example, if another operation changes the item's status between validation and mutation, the transaction could be completed while the item remains borrowed.

This is a concurrency problem.

However, our current application is a single-process, in-memory console application. We don't need to introduce complicated concurrency mechanisms prematurely.
Next step: Verify the refactoring
Run:
gradle test
We should confirm that all 36 tests still pass after introducing validateReturnDate() and changing the return workflow.

After that, we'll decide whether additional protection is justified for the current project scope.

All 36 tests still pass after the refactoring.

The new validateReturnDate() method works with the existing tests, and your return workflow remains functional.
Design decision: Should we add concurrency protection?
For this project, I recommend not adding it yet.

Your Library Management System currently has:
- A single-process console application.
- In-memory data.
- No database.
- No concurrent users or background operations.

Adding synchronization or transaction-management mechanisms now would introduce complexity without solving a current requirement.

We should document the limitation rather than overengineer the solution.

Updated design decisions
Concern	Decision
Item state transitions	Managed by LibraryItem
Transaction records	Managed by BorrowingTransaction
Borrowing and return workflows	Coordinated by BorrowingService
Return-date validation	Separated from mutation
Date consistency	One captured return date
Concurrency protection	Deferred
Test suite	36 tests passing

Next: Review the return workflow
Before moving on, I'd like you to answer one design question:

Why does BorrowingService call validateReturnDate() and then recordReturn(), even though recordReturn() already calls validateReturnDate() internally?

Think about the difference between validating an operation before any mutation and validating again when the transaction actually records the return.


The reason is validation before mutation, but there's an important nuance.

1. The first validation
transaction.validateReturnDate(returnDate);

This checks whether the return date is acceptable before either object is modified.

If validation fails, the transaction and item remain unchanged.

2. The second validation
transaction.recordReturn(returnDate);


Inside this method, validation happens again:
public void recordReturn(LocalDate returnDate) {
    validateReturnDate(returnDate);
    this.returnDate = returnDate;
}


This ensures BorrowingTransaction protects its own rules, even if another caller invokes recordReturn() directly.

3. Is calling validation twice necessary?
Not strictly in our current single-threaded application.

The second validation is important because recordReturn() must be safe independently. The first validation is useful because the service wants to validate the operation before modifying either object.

However, the two calls do not guarantee atomicity in a concurrent application.
My recommendation
Keep both calls for now.

They serve different design purposes:
- BorrowingService validates the complete workflow before mutation.
- BorrowingTransaction protects its own invariants whenever its public mutation method is called.
Key lesson: A service coordinates business operations, but domain objects should never depend on a service to protect their own validity.

The short answer is: the first validation protects the overall workflow; the second protects the transaction itself.
- BorrowingService.validateReturnDate() checks whether the return can proceed before any state changes.
- BorrowingTransaction.recordReturn() validates again to ensure its own rules are respected, regardless of who calls it.

The second validation is necessary for encapsulation. The first is useful for coordinating the workflow, although in our current single-threaded application it is technically redundant.

One refinement to our earlier conclusion: keeping both is a reasonable design choice, but it does not make the operation atomic.

We've completed this return-date validation refactoring. The next sensible step is to review the remaining design risks in BorrowingService, starting with transaction creation and ID management.

Let's continue the Library Management System design audit.

We've finished reviewing the return workflow. Now we'll examine transaction creation and ID management in BorrowingService.

Step 1: Understand the current implementation
Your service currently has:
private int nextTransactionId = 1;

And inside borrowItem():
String transactionId = String.valueOf(nextTransactionId++);


This generates IDs like:
T1
T2
T3
T4

However, there's a potential problem.
Scenario: Two service instances
Imagine creating two BorrowingService objects:
BorrowingService serviceA = new BorrowingService();
BorrowingService serviceB = new BorrowingService();

Both start with:
nextTransactionId = 1


If both create a borrowing transaction, they can generate the same ID.
Service	First transaction ID
serviceA	1
serviceB	1

This creates duplicate transaction IDs.
Step 2: Your design question
For our current application, transaction IDs should uniquely identify borrowing transactions.

Where should responsibility for generating unique transaction IDs belong?

A. Inside each BorrowingTransaction object.

B. Inside BorrowingService.

C. In a separate ID-generation component.

Choose one and explain your reasoning.

We'll evaluate your answer before changing any code.

I would choose C. A separate ID-generation component, if we're designing for a system that may grow.

However, for our current Library Management System, I would choose B. BorrowingService as the most appropriate and practical solution.

Why B is best for our current project
BorrowingService is responsible for creating borrowing transactions. Generating their IDs is closely related to that responsibility.

Keeping this:
private int nextTransactionId = 1;


is perfectly reasonable for our current single-service, in-memory application.

We don't need another class just to generate sequential IDs.
When would C become better?
A separate ID generator becomes useful when:
- Multiple services create transactions.
- Multiple application instances operate simultaneously.
- IDs must remain unique across application restarts.
- Transaction IDs are generated by a database or distributed system.
For example, a database sequence or UUID generator could handle this responsibility.
One important distinction
Even if we keep ID generation inside BorrowingService, we should ensure the application uses a single shared service instance.

Otherwise, two service instances can generate duplicate IDs.

Design decision
Concern	Decision
ID generation responsibility	BorrowingService
ID format	Sequential numeric string
Initial value	1
Multiple service instances	Not supported as independent ID generators
Persistent uniqueness	Deferred
Next, let's examine a subtle issue in your current borrowItem() implementation: when exactly should nextTransactionId increment? This matters when an operation fails.