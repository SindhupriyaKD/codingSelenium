package RestAssured.SerializationDeserialUsingDataprovider;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import java.util.Arrays;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CreatePetTest {

    @Test
    public void createPet() {

        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        // Create Category object
        Category category = new Category(1, "Dogs");

        // Create Tags object
        Tags tag1 = new Tags(1, "friendly");

        // Create Pet object
        Pet pet = new Pet(
                101,
                category,
                "doggie",
                Arrays.asList("string"),
                Arrays.asList(tag1),
                "available"
        );

        // POST Request
        given()
                .contentType(ContentType.JSON)
                .body(pet)
                .when()
                .post("/pet")
                .then()
                .statusCode(200)
                .body("name", equalTo("doggie"))
                .body("status", equalTo("available"))
                .log().all();
    }
}