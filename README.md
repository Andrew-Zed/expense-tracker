# **Expense Tracker**

## **Overview**

As a software engineer, I am continually expanding my knowledge of data storage technologies and database integration. For this module, I learned how to work with a cloud-hosted NoSQL database using Google Firebase Firestore.

This project is a Spring Boot web application that lets users add expenses and view the expense list in a Thymeleaf interface backed by Google Cloud Firestore. The Firestore DAO also provides update, delete, and summary operations.

Expenses are stored in the `expenses` collection with a description, amount, and category ID. The web form currently supports Food, Transportation, Entertainment, and Shopping categories.

[Software Demo Video](https://youtu.be/AF0-OPX35Ac)

## **Persistence**

The active backend is Firestore. Expenses are stored in the `expenses` collection with a Firestore-generated document ID and fields for description, amount, and category ID.

To run the application, provide a Firebase service account file at `firebase/service-account.json`. This credential file is ignored by Git and must not be committed.

The original SQLite implementation is retained in `DatabaseManager` and `ExpenseDAO`, but is not currently selected by the application. Supporting both backends in a future iteration will require a shared repository interface and an explicit strategy for synchronizing or selecting storage.

## **Project Structure**

* `controller` — Spring MVC request handling
* `model` — expense and category domain models
* `repository` — Firestore and retained SQLite data access
* `config` — Firebase and SQLite configuration
* `src/main/resources/templates` — Thymeleaf pages

### **Development Environment**

Tools used:

* Java 25
* Maven
* Spring Boot
* Thymeleaf
* Firebase Admin SDK
* SQLite JDBC Driver (retained from the previous module)
* IntelliJ IDEA
* Git
* GitHub
* DBeaver

Language:

* Java

Libraries:

* SQLite JDBC Driver
* Firebase Admin SDK

### **Useful Websites**

* https://sqlite.org
* https://github.com/xerial/sqlite-jdbc
* https://docs.oracle.com/en/java/
* https://www.baeldung.com/java-connect-sqlite
* https://dbeaver.io/

* https://firebase.google.com/
* https://firebase.google.com/docs/firestore
* https://firebase.google.com/docs/admin/setup
* https://cloud.google.com/firestore
* https://docs.oracle.com/en/java/
* https://maven.apache.org/


### **Future Work**

* Add an abstraction that allows selecting Firestore or SQLite storage
* Define how data is migrated or synchronized when both backends are enabled
* Generate monthly and yearly reports
* Add data validation and exception handling improvements
* Add export to CSV functionality


* Add an abstraction layer to switch between SQLite and Firestore
* Support simultaneous persistence to both SQLite and Firestore
* Add user authentication with Firebase Authentication
* Implement real-time Firestore listeners
* Add data validation and improved exception handling
* Generate monthly and yearly spending reports
* Export expenses to CSV and PDF formats
* Add budget tracking and category spending limits