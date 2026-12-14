# MediTrack Starter

A starter skeleton for the Airtribe Backend Java track **Module 10 project, MediTrack (Clinic & Appointment Management System)**.

It contains a complete design: every package, class, field and method signature, each with a JavaDoc comment that says what the method must do. **The method bodies are left for you to write.** Each one is marked `// TODO` and throws `UnsupportedOperationException`, so the project compiles but does nothing until you implement it. Use it as a map of one way to structure the project, and write your own code.

## Contents

- [What is already there](#what-is-already-there)
- [What you write](#what-you-write)
- [How to compile and run](#how-to-compile-and-run)
- [Finding the TODOs](#finding-the-todos)
- [Suggested order](#suggested-order)
- [Project structure](#project-structure)
- [Class diagram](#class-diagram)
- [Where each requirement goes](#where-each-requirement-goes)
- [Deliverables still to do](#deliverables-still-to-do)

## What is already there

| Complete | Why it is given |
|---|---|
| `constants/Constants` | Plain values (tax rate, clinic hours, file names) that everything else uses. |
| `exception/AppointmentNotFoundException` (checked), `exception/InvalidDataException` (unchecked) | Needed by almost every class. |
| Enums: `Specialization`, `AppointmentStatus` (with its allowed status changes), `AppointmentType`, `AppointmentEvent`, `IdGenerator.IdType` | Small and self-contained, and a good model for the rest. |
| Abstract methods of the interfaces (`Payable`, `Searchable`, `BillingStrategy`, `AppointmentObserver`) | They define the contracts. Their `default` and `static` methods are still TODO. |
| Getters that only return a field, and the `super(...)` / `this(...)` calls at the start of constructors | Needed for the skeleton to compile. |

## What you write

Everything marked `TODO`:

- constructor bodies, setters with validation, `equals`/`hashCode`, `clone()`, `getSummary()`;
- field initialisers that need logic (regex patterns, comparators, formatters, lists) are set to `null` with a `/* TODO: initialise */` comment;
- `static { }` blocks;
- every service, utility, persistence and notification method;
- the console menu in `Main`, the concepts demo, and the tests in `TestRunner`.

Fields that were `final` and are now set in a TODO constructor have lost their `final` keyword so the skeleton compiles. Put `final` back where it belongs as you implement them (for example, everything in `BillSummary` should be `final`).

## How to compile and run

Requires **JDK 17 or newer**. Run from the project root.

**PowerShell**

```powershell
javac --release 17 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out com.airtribe.meditrack.Main
java -cp out com.airtribe.meditrack.test.TestRunner
```

**Command Prompt**

```bat
dir /s /b src\*.java > sources.txt
javac --release 17 -d out @sources.txt
java -cp out com.airtribe.meditrack.Main
```

**Bash**

```bash
javac --release 17 -d out $(find src -name "*.java")
java -cp out com.airtribe.meditrack.Main
```

Until you implement `Main.main`, running it prints `UnsupportedOperationException: TODO: Main.main`. That message always names the method you still need to write.

## Finding the TODOs

- **IntelliJ IDEA:** *View > Tool Windows > TODO* lists every one, grouped by file.
- **PowerShell:** `Get-ChildItem -Recurse src -Filter *.java | Select-String "TODO"`
- **Bash:** `grep -rn "TODO" src`

## Suggested order

Each step only needs the ones before it, so you can compile and try things as you go.

1. **Validation and dates:** `util/Validator`, `util/DateUtil`.
2. **Base classes:** `entity/MedicalEntity`, `Person`, `Doctor`, `Patient`, `EmergencyContact`.
3. **Appointments and bills:** `entity/Appointment`, `Bill`, `FollowUpBill`, `EmergencyBill`, `BillSummary`, `interfaces/Payable`, `interfaces/Searchable`.
4. **Storage and IDs:** `util/DataStore`, `util/IdGenerator`, `config/AppConfig`.
5. **Services:** `service/PatientService`, `DoctorService`, `AppointmentService`, `BillingService`, then `ClinicContext`.
6. **Console:** `util/ConsoleInput`, then `Main`.
7. **Bonus features:** `billing/*` (strategies and factory), `notification/*` (observer and reminders), `util/CSVUtil` and `persistence/*` plus `service/PersistenceService` (files), `util/AIHelper` (symptom matching and free slots), `service/AnalyticsService` (streams).
8. **Tests and demo:** `test/TestRunner`, `ConceptsDemo`.

## Project structure

```text
src/main/java/com/airtribe/meditrack/
├── Main.java, ClinicContext.java, ConceptsDemo.java
├── constants/    Constants
├── config/       AppConfig (eager Singleton)
├── entity/       MedicalEntity, Person, Doctor, Patient, EmergencyContact, Appointment,
│                 Bill, FollowUpBill, EmergencyBill, BillSummary, and the enums
├── interfaces/   Searchable, Payable
├── service/      PatientService, DoctorService, AppointmentService, BillingService,
│                 AnalyticsService, PersistenceService
├── billing/      BillingStrategy and three strategies, BillFactory
├── notification/ AppointmentObserver, AppointmentEvent, ConsoleNotificationObserver, ReminderService
├── persistence/  CsvMapper and one mapper per entity, DataSnapshot
├── exception/    AppointmentNotFoundException, InvalidDataException
├── util/         Validator, DateUtil, CSVUtil, IdGenerator (lazy Singleton), DataStore<T>,
│                 AIHelper, ConsoleInput
└── test/         TestRunner
```

The brief names a package `interface`, but `interface` is a reserved word in Java and cannot be used as a package name, so it is called `interfaces` here.

## Class diagram

```mermaid
classDiagram
    direction TB
    class MedicalEntity {
        <<abstract>>
        -int id
        +getId() int
        +getSummary()* String
    }
    class Searchable {
        <<interface>>
        +getSearchableFields() List~String~
    }
    class Payable {
        <<interface>>
        +calculateAmount() double
        +generateBill() BillSummary
    }
    class Person {
        <<abstract>>
        +getRole()* String
    }
    class BillSummary {
        <<immutable>>
    }
    MedicalEntity <|-- Person
    MedicalEntity <|-- Appointment
    MedicalEntity <|-- Bill
    Person <|-- Doctor
    Person <|-- Patient
    Searchable <|.. Person
    Payable <|.. Bill
    Bill <|-- FollowUpBill
    Bill <|-- EmergencyBill
    Patient *-- EmergencyContact
    Appointment --> Patient
    Appointment --> Doctor
    Bill --> Appointment
    Bill ..> BillSummary : generates
    Bill --> BillingStrategy
    BillingStrategy <|.. StandardBillingStrategy
    BillingStrategy <|.. SeniorCitizenBillingStrategy
    BillingStrategy <|.. InsuranceBillingStrategy
```

## Where each requirement goes

| Brief item | Implement in |
|---|---|
| Encapsulation and centralised validation | private fields and setters in `entity/*`, rules in `util/Validator` |
| Inheritance, `super`/`this`, constructor chaining | `MedicalEntity` → `Person` → `Doctor`, `Patient` |
| Overloading `searchPatient()` by ID, name, age | `PatientService.searchPatient(int)`, `(String)`, `(int, int)`, `(Predicate)` |
| Overriding `generateBill()`, dynamic dispatch | `Bill`, `FollowUpBill`, `EmergencyBill` |
| Abstract class and interfaces with default methods | `MedicalEntity`, `Person`; `Payable`, `Searchable` |
| Deep vs shallow copy | `Patient.clone()` / `shallowCopy()`, `Appointment.clone()` / `shallowCopy()` |
| Immutable class | `BillSummary` |
| Enums, static blocks | the enums (done); `static` blocks in `AppConfig`, `DateUtil`, `AIHelper` |
| CRUD, appointments, billing, search, menu | `service/*`, `Main` |
| Generic `DataStore<T>` | `util/DataStore` |
| Bonus A: CSV and serialization, `--loadData` | `util/CSVUtil`, `persistence/*`, `service/PersistenceService`, `Main` |
| Bonus B: Singleton, Factory, Observer | `AppConfig`, `IdGenerator`, `billing/BillFactory`, `notification/*` |
| Bonus C: doctor recommendation and slot suggestions | `util/AIHelper` |
| Bonus D: streams and lambdas | `service/AnalyticsService`, `DoctorService.filterBySpecialization` |
| Manual tests | `test/TestRunner` |

## Deliverables still to do

The brief also asks for these, which are not part of this skeleton:

- `docs/Setup_Instructions.md` (with screenshots of your own setup)
- `docs/JVM_Report.md` (class loader, runtime data areas, execution engine, JIT vs interpreter, Write Once Run Anywhere)
- `docs/Design_Decisions.md`
- a README with setup, usage and sample run output from your own program
- optional: UML diagram, walkthrough video, JavaDoc HTML (`javadoc -d docs/javadoc -sourcepath src/main/java -subpackages com.airtribe.meditrack`)
