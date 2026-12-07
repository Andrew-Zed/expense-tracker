# Expense Tracker

A Spring Boot web application for recording and reviewing personal expenses. The
application uses Thymeleaf for server-rendered pages and Google Cloud Firestore
for active persistence.

## Features

- View expense count, total spending, and average expense on the dashboard.
- Create expenses in the Food, Transportation, Entertainment, and Shopping
  categories.
- Edit an expense's description, amount, and category.
- Delete expenses after confirming the action in a modal.
- View expenses and their categories in a responsive table.

## Requirements

- JDK 25
- Maven
- A Firebase service account with access to the project's Firestore database

## Configuration and Run

Place the Firebase service-account JSON file at
`firebase/service-account.json`. This file is ignored by Git and must never be
committed.

Start the application from the repository root:

```sh
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080).

## Routes

| Method | Path | Purpose |
| --- | --- | --- |
| `GET` | `/` | Dashboard totals and averages |
| `GET` | `/expenses` | Expense list and Edit/Delete actions |
| `GET` | `/expenses/new` | New-expense form |
| `POST` | `/expenses/save` | Save a new expense |
| `GET` | `/expenses/edit/{id}` | Load an expense for editing |
| `POST` | `/expenses/update` | Save changes to an expense |
| `POST` | `/expenses/delete/{id}` | Delete an expense |

The Edit and Delete actions request confirmation before continuing.

## Firestore Data

Expenses are stored in the `expenses` collection. Firestore generates each
document ID. The document fields are:

| Field | Type | Description |
| --- | --- | --- |
| `description` | String | User-provided expense description |
| `amount` | Number | Expense amount |
| `categoryId` | String | Category identifier (`1`–`4`) |

Category IDs map to Food (`1`), Transportation (`2`), Entertainment (`3`), and
Shopping (`4`).

## Project Structure

| Location | Responsibility |
| --- | --- |
| `ExpenseTrackerApplication` | Spring Boot entry point |
| `config` | Firebase and retained SQLite configuration |
| `controller` | Spring MVC routes and view models |
| `model` | Expense and category domain models |
| `repository` | Firestore data access and retained SQLite DAO |
| `src/main/resources/templates` | Thymeleaf views |

The web application uses Firestore. The SQLite implementation is retained from
an earlier module and is not wired into the web routes.

## Logging and Tests

Application messages use SLF4J through Spring Boot's default logging backend.
Expense descriptions and amounts are not written to routine application logs.

Run the Maven verification lifecycle with:

```sh
mvn test
```

The project targets Java 25. Automated test coverage is not yet implemented.

## Future Work

- Add automated controller and repository tests.
- Define a shared repository interface and a clear strategy for selecting or
  migrating between Firestore and SQLite.
- Add user authentication, budgets, and export/reporting features.

## Demo

[Software Demo Video](https://youtu.be/AF0-OPX35Ac)
