# SCD-lab - SEC321L Software Construction Lab (Java), Fall 2026

Student: **Khizar** | Roll No: **24BSSW015** | Instructor: Madina Ali | HITMS

Source code of all 14 lab sessions of the Library Management System (LMS) project.
Every folder is an independent Maven project (JDK 17+). Open any folder in IntelliJ IDEA / VS Code,
or run `mvn clean install` / `mvn test` inside it.

| Folder | Lab | Topic |
|---|---|---|
| `Lab01_Intro` | 1 | HelloWorld, Jansi package, Checkstyle plugin |
| `Lab02_Coding_Standards` | 2 | Naming conventions, Javadoc, comments |
| `Lab03_Modular_Programming` | 3 | Method decomposition, util/service packages, cohesion and coupling |
| `Lab04_Error_Handling_Debugging` | 4 | Exceptions, custom exceptions, debugging, logging |
| `Lab05_Git_Fundamentals` | 5 | LMS project used for Git (init, .gitignore, branches) |
| `Lab06_Git_Remote_Collaboration` | 6 | LMS project after merge-conflict resolution |
| `Lab07_OOP_Inheritance_Polymorphism` | 7 | Abstract LibraryItem, Book, DVD, Magazine |
| `Lab08_Design_Patterns` | 8 | Singleton, Factory, Observer |
| `Lab09_Testing_JUnit` | 9 | JUnit 5 unit tests |
| `Lab10_CICD` | 10 | Tests + GitHub Actions workflow (reference copy) |
| `Lab11_Refactoring` | 11 | FineCalculator refactoring |
| `Lab12_Javadoc_API_Docs` | 12 | Complete Javadoc, `mvn javadoc:javadoc` |
| `Lab13_Comments_Maintenance` | 13 | Audited comments + `MAINTENANCE.md` (`before_audit/` = version before the audit) |
| `Lab14_Final_LMS_Project` | 14 | Complete final LMS (packages model / service / db / exception) with tests |

## Run the final project
```
cd Lab14_Final_LMS_Project
mvn clean install
mvn test
java -cp target/classes com.hitms.lms.Main
```

## Continuous integration
`.github/workflows/ci.yml` (repository root) builds and tests `Lab14_Final_LMS_Project` on every push to `main`.
(GitHub only runs workflows located in the root `.github/workflows` folder; the copies inside `Lab10_CICD` and
`Lab14_Final_LMS_Project` are for reference.)

## Upload to GitHub
```
git init -b main
git add .
git commit -m "Add SEC321L Software Construction Lab 1-14 source code"
git remote add origin https://github.com/khizarghouri/SCD-lab.git
git push -u origin main
```
