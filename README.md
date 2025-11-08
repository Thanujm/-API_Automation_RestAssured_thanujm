
## Tech Stack
- Java 11
- Maven
- Rest Assured
- TestNG
- Allure Reports

## Steps to Run
```bash

mvn clean test   (to run the testcase)

```
## for generating report use this cmd 

```
allure serve allure-results (to generate the report)

```

## Create (POST /api/users)

We send user details (name, job) to the API to create a new user. The API returns 201 Created along with a new user ID which we store for later steps.

## Read (GET /api/users/2)

We request details of an existing user using their user ID.The API returns 200 OK with the user’s information.

## Update (PUT /api/users/{userId})

We update the user’s details (changing job title) using the stored ID.The API returns 200 OK and echoes back the updated data along with an updated timestamp.

## Delete (DELETE /api/users/{userId})

We delete the previously created user using the stored ID.The API returns 204 No Content, confirming the deletion request was accepted.


