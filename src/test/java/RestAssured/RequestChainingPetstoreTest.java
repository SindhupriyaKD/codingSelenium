package RestAssured;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.Random;

public class RequestChainingPetstoreTest {

    RequestSpecification reqSpec;
    int petId;
    int idCreated;

    @BeforeClass
    public void setup() {
        reqSpec = new RequestSpecBuilder()
                .setBaseUri("https://petstore.swagger.io/v2")
                .addHeader("Content-Type", "application/json")
                .build();
    }

    // 🔹 1. Create Pet
    @Test(priority = 1)
    public void createPet() {

        Random random = new Random();
        petId = random.nextInt(1000);

        String payload = "{\n" +
                "  \"id\": " + petId + ",\n" +
                "  \"name\": \"doggie\",\n" +
                "  \"photoUrls\": [\"string\"],\n" +
                "  \"status\": \"available\"\n" +
                "}";

        Response response = given()
                .spec(reqSpec)
                .body(payload)
                .when()
                .post("/pet");

        response.then()
                .statusCode(200)
                .log().all();
        idCreated=response.jsonPath().getInt("id");
        Assert.assertEquals(petId, idCreated);
        System.out.println("Created Pet ID: " + petId);
    }

    // 🔹 2. Get Pet by ID
    @Test(priority = 2, dependsOnMethods = "createPet")
    public void getPet() {

        given()
                .spec(reqSpec)
                .pathParam("petId", idCreated)
                .when()
                .get("/pet/{petId}")
                .then()
                .statusCode(200)
                .body("id", equalTo(petId))
                .body("name", equalTo("doggie"))
                .log().all();
        Assert.assertEquals(petId, idCreated);
    }

    // 🔹 3. Update Pet
    @Test(priority = 3)
    public void updatePet() {

        String updatedPayload = "{\n" +
                "  \"id\": " + petId + ",\n" +
                "  \"name\": \"doggie-updated\",\n" +
                "  \"photoUrls\": [\"string\"],\n" +
                "  \"status\": \"sold\"\n" +
                "}";

        given()
                .spec(reqSpec)
                .body(updatedPayload)
                .when()
                .put("/pet")
                .then()
                .statusCode(200)
                .body("name", equalTo("doggie-updated"))
                .body("status", equalTo("sold"))
                .log().all();
    }

    // 🔹 4. Delete Pet
    @Test(priority = 4)
    public void deletePet() {

        given()
                .spec(reqSpec)
                .pathParam("petId", petId)
                .when()
                .delete("/pet/{petId}")
                .then()
                .statusCode(200)
                .log().all();
    }

    // 🔹 5. Verify Deletion
    @Test(priority = 5)
    public void verifyPetDeleted() {

        given()
                .spec(reqSpec)
                .pathParam("petId", petId)
                .when()
                .get("/pet/{petId}")
                .then()
                .statusCode(404); // Not found
    }
}