package RestAssured;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class RequestChaining
{

    String baseUrl = "https://reqres.in/api";
    int userId;

    @Test(priority = 1)
    public void createUser()
    {

        String payload = "{ \"name\": \"John\", \"job\": \"QA\" }";

        Response response = given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .body(payload)
                .when()
                .post("/users");

        response.then()
                .statusCode(201)
                .log().all();

        // Extract ID for chaining
        userId = response.jsonPath().getInt("id");

        System.out.println("Created User ID: " + userId);
    }

    @Test(priority = 2)
    public void getUser()
    {

        given()
                .baseUri(baseUrl)
                .pathParam("id", userId)
                .when()
                .get("/users/{id}")
                .then()
                .statusCode(200)
                .log().all();
    }

    @Test(priority = 3)
    public void updateUser()
    {

        String updatedPayload = "{ \"name\": \"John Updated\", \"job\": \"Lead QA\" }";

        given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .pathParam("id", userId)
                .body(updatedPayload)
                .when()
                .put("/users/{id}")
                .then()
                .statusCode(200)
                .body("name", equalTo("John Updated"))
                .log().all();
    }

    @Test(priority = 4)
    public void deleteUser()
    {

        given()
                .baseUri(baseUrl)
                .pathParam("id", userId)
                .when()
                .delete("/users/{id}")
                .then()
                .statusCode(204)
                .log().all();
    }

    @Test(priority = 4)
    public void deleteUsr()
    {

        given()
                .baseUri(baseUrl)
                .pathParam("id", userId)
                .when()
                .delete("/users/{id}")
                .then()
                .statusCode(204)
                .body("name", anyOf(equalTo("sindhu"),equalTo("priya")))
                .log().all();
    }
}
