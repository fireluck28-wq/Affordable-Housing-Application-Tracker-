# Affordable Housing Application Tracker

A Java desktop application that manages applications to affordable-housing schemes. It checks each applicant's eligibility against household income, household size, and existing property ownership, ranks eligible applicants, and notifies subscribers when an application status changes.

- **Module:** Software Construction (CSC61204 / CSC62604)
- **Scenario:** 4 — Affordable Housing Application Tracker
- **UN Sustainable Development Goal:** SDG 11 — Sustainable Cities and Communities (Target **11.1** — adequate, safe and affordable housing)

---

## Features

- Submit and track affordable-housing applications
- Evaluate eligibility against household income, household size, and existing ownership using **per-scheme rules** (Strategy pattern)
- Rank eligible applicants by priority
- Broadcast status-change alerts to subscribers (Observer pattern)
- Optional external income-statistics data from the data.gov.my Data Catalogue API

## Tech Stack

| Layer | Technology |
|-------|------------|
| Language | Java |
| Build tool | Maven |
| Testing | JUnit 5 |
| Design patterns | Strategy (eligibility rules), Observer (status-change alerts) |

---

## Project Structure

```
src/
├── main/java/housing/
│   ├── Main.java                        # application entry point
│   ├── User.java                        # base user type
│   ├── Applicant.java                   # applicant role
│   ├── Administrator.java               # administrator role
│   ├── HousingApplication.java          # a single housing application
│   ├── HousingScheme.java               # a housing scheme and its criteria
│   ├── EligibilityRule.java             # Strategy interface for eligibility
│   ├── PPREligibilityRule.java          # eligibility rule for scheme PPR
│   ├── RMPREligibilityRule.java         # eligibility rule for scheme RMPR
│   ├── EligibilityService.java          # applies the chosen eligibility rule
│   ├── ApplicationService.java          # core application workflow
│   ├── PriorityService.java             # ranks eligible applicants
│   ├── ApplicationRepository.java       # stores applications
│   ├── ApplicationNotificationService.java  # Observer subject (alerts)
│   └── StatusObserver.java              # Observer interface
└── test/java/housing/                   # JUnit 5 unit tests
```

---

## Getting Started

### Prerequisites

- **JDK 8 or newer** (check with `java -version`)
- **Maven 3.6 or newer** (check with `mvn -version`)

### Clone the repository

```bash
git clone https://github.com/fireluck28-wq/Affordable-Housing-Application-Tracker-.git
cd Affordable-Housing-Application-Tracker-
```

### Build the project

```bash
mvn clean compile
```

### Run the tests

```bash
mvn test
```

### Run the application

```bash
mvn exec:java -Dexec.mainClass="housing.Main"
```

---

## Building the Executable JAR

Package the application into an executable JAR:

```bash
mvn clean package
```

The JAR is created in the `target/` directory. Run it directly:

```bash
java -jar target/<artifact-id>.jar
```

*(If `mvn package` does not produce a runnable JAR, ensure the `exec` / `shade` plugin is configured in `pom.xml`, or use the `mvn exec:java` command above to launch the app.)*

---

## Testing

The project ships with **13 JUnit 5 test classes** under `src/test/java/housing/`, covering the domain models, the eligibility rules (Strategy), the priority ranking, and the notification service (Observer). Run them with:

```bash
mvn test
```

---

## Design Patterns

| Pattern | Where | Purpose |
|---------|-------|---------|
| **Strategy** | `EligibilityRule`, `PPREligibilityRule`, `RMPREligibilityRule` | Swap eligibility rules per housing scheme without changing the service code |
| **Observer** | `StatusObserver`, `ApplicationNotificationService` | Notify subscribers automatically when an application's status changes |

---

## Team

Software Construction group — Taylor's University, September 2026.
