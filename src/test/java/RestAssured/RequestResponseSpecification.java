package RestAssured;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class RequestResponseSpecification
{
    @Test
    public void testAPI() {

        RequestSpecification reqSpec = new RequestSpecBuilder()
                .setBaseUri("https://reqres.in/api")
                .addHeader("Content-Type", "application/json")
                .build();

        ResponseSpecification resSpec = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .build();

        given()
                .spec(reqSpec)
                .when()
                .get("/users?page=2")
                .then()
                .spec(resSpec)
                .log().all();
    }
}
