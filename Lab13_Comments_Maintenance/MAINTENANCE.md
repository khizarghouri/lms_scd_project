# LMS Project - Maintenance Guide

## Prerequisites
JDK 17 or later, Apache Maven 3.9+, Git.

## Build
mvn clean install

## Test
mvn test

## Run
java -cp target/classes com.hitms.lms.Main

## Generate API documentation
mvn javadoc:javadoc        (output: target/site/apidocs/index.html)

## Project layout
src/main/java/com/hitms/lms/model      LibraryItem, Book, DVD, Magazine, Loan, LoanObserver
src/main/java/com/hitms/lms/service    LibraryService, FineCalculator, LibraryItemFactory
src/main/java/com/hitms/lms/db         LibraryDatabase (Singleton)
src/main/java/com/hitms/lms/exception  BookUnavailableException
src/test/java                          JUnit 5 tests

## Notes for contributors
- All checked exceptions must extend Exception and carry a clear message.
- New LibraryItem subtypes must be registered in LibraryItemFactory.
- Run "mvn checkstyle:check" before opening a pull request.
- Keep Javadoc in sync with the code: update comments in the same commit as the change.
- Work on a feature branch and merge through a reviewed pull request (GitHub Flow).
