# **Expense Tracker**

## **Overview**

As a software engineer, I am continually expanding my knowledge of data storage technologies and database integration. For this module, I learned how to work with a cloud-hosted NoSQL database using Google Firebase Firestore.

This software is a Java console application that allows users to manage personal expenses stored in Google Cloud Firestore. The application demonstrates cloud database connectivity and supports the creation, retrieval, modification, and deletion of expense records.

The software also demonstrates the use of related collections within Firestore. Expenses are associated with categories through a category identifier, providing a logical relationship between the data collections.

[Software Demo Video](https://youtu.be/AF0-OPX35Ac)

## **Persistence**

The active backend is Firestore. Expenses are stored in the `expenses` collection with a Firestore-generated document ID and fields for description, amount, and category ID.

To run the application, provide a Firebase service account file at `firebase/service-account.json`. This credential file is ignored by Git and must not be committed.

The original SQLite implementation is retained in `DatabaseManager` and `ExpenseDAO`, but is not currently selected by the application. Supporting both backends in a future iteration will require a shared repository interface and an explicit strategy for synchronizing or selecting storage.

### **Development Environment**

Tools used:

* Java 25
* Maven
* SQLite JDBC Driver
* Firebase Admin SDK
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
* Add a graphical user interface


* Add an abstraction layer to switch between SQLite and Firestore
* Support simultaneous persistence to both SQLite and Firestore
* Add user authentication with Firebase Authentication
* Implement real-time Firestore listeners
* Add data validation and improved exception handling
* Generate monthly and yearly spending reports
* Export expenses to CSV and PDF formats
* Build a graphical user interface
* Add budget tracking and category spending limits