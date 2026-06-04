package RestAssured;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DDT
{
    @DataProvider(name = "userData")
    public Object[][] getData()
    {
        return new Object[][]{
                {"John","QA", 201},
                {"Alice", "Dev", 201},
                {"", "Tester", 400} // negative case
        };
    }

    @Test(dataProvider = "userData")
    public void createUserTest(String name, String job, int expectedStatus)
    {
        String payload = "{ \"name\": \"" + name + "\", \"job\": \"" + job + "\" }";
        given()
                .baseUri("https://reqres.in/api")
                .header("Content-Type", "application/json")
                .body(payload)
                .when()
                .post("/users")
                .then()
                .statusCode(expectedStatus)
                .log().all();
    }
}
