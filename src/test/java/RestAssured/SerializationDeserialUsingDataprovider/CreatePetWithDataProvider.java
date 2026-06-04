package RestAssured.SerializationDeserialUsingDataprovider;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import java.util.Arrays;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CreatePetWithDataProvider {

    @Test(dataProvider = "petData", dataProviderClass = PetDataProvider.class)
    public void createPetTest(int id,
                              int categoryId,
                              String categoryName,
                              String petName,
                              java.util.List<String> photoUrls,
                              String status) {

        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        // Create Category
        Category category = new Category(categoryId, categoryName);

        // Create Tag
        Tags tag = new Tags(1, "testTag");

        // Create Pet Object
        Pet pet = new Pet(
                id,
                category,
                petName,
                photoUrls,
                Arrays.asList(tag),
                status
        );

        // POST Request
        given()
                .contentType(ContentType.JSON)
                .body(pet)
                .when()
                .post("/pet")
                .then()
                .statusCode(200)
                .body("id", equalTo(id))
                .body("name", equalTo(petName))
                .body("status", equalTo(status))
                .log().all();
    }
}