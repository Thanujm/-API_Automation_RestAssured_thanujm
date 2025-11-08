package com.example.api.tests;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.example.api.specs.RequestSpec;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import static io.restassured.RestAssured.given;
import io.restassured.response.Response;

@Epic("API Automation")
@Feature("User CRUD")
public class UserCRUDTest {

    private static String userId;

    @Test(priority = 1)
    @Description("Create a new user and verify response values")
    public void createUser() {

        String payload = "{ \"name\": \"Thanuj\", \"job\": \"SQA Engineer\" }";

        Response response = given(RequestSpec.getRequestSpec())
                .log().all()
                .body(payload)
                .when()
                .post("/api/users")
                .then()
                .log().all()
                .statusCode(201)
                .extract().response();

        userId = response.path("id");

        Assert.assertNotNull(userId, "User ID should not be null");
        Assert.assertEquals(response.path("name"), "Thanuj");

        System.out.println("User created successfully with ID: " + userId);
    }

    @Test(priority = 2)
    @Description("Verify user details for existing static user")
    public void getUser() {

        Response response = given(RequestSpec.getRequestSpec())
                .log().all()
                .when()
                .get("/api/users/2")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response();

        Assert.assertEquals(response.path("data.id").toString(), "2");

        System.out.println("User details for ID 2 fetched successfully.");
    }

    @Test(priority = 3, dependsOnMethods = "getUser")
    @Description("Update user and verify updated value")
    public void updateUser() {

        String payload = "{ \"name\": \"Thanuj\", \"job\": \"Senior QA Engineer\" }";

        Response response = given(RequestSpec.getRequestSpec())
                .log().all()
                .body(payload)
                .when()
                .put("/api/users/" + userId)
                .then()
                .log().all()
                .statusCode(200)
                .extract().response();

        Assert.assertEquals(response.path("job"), "Senior QA Engineer");

        System.out.println("User job updated successfully to Senior QA Engineer");
    }

    @Test(priority = 4, dependsOnMethods = "updateUser")
    @Description("Delete the user and verify successful deletion")
    public void deleteUser() {

        Response response = given(RequestSpec.getRequestSpec())
                .log().all()
                .when()
                .delete("/api/users/" + userId)
                .then()
                .log().all()
                .statusCode(204)
                .extract().response();

        Assert.assertEquals(response.statusCode(), 204);

        System.out.println("User deleted successfully.");
    }
}