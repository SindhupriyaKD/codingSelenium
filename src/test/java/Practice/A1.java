package Practice;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class A1
{
    int petId;
    int createdPet;
    RequestSpecification req;

    @BeforeClass
    public void setUp()
    {
        req= new RequestSpecBuilder().setBaseUri("https://petstore.swagger.io/v2/").addHeader("Content-Type", "application/json").build().log().all();
    }

    @Test(priority = 1)
    public void createUser()
    {
        Random random = new Random();
        petId = random.nextInt(1000);

        String payload = "{\n" +
                "  \"id\": " + petId + ",\n" +
                "  \"name\": \"doggie\",\n" +
                "  \"photoUrls\": [\"string\"],\n" +
                "  \"status\": \"available\"\n" +
                "}";

        Response response =given().spec(req).body(payload)
                .when().post("/pet");

                response.then().statusCode(200).contentType("application/json").log().all();
                createdPet=response.jsonPath().getInt("id");
        Assert.assertEquals(petId, createdPet);
    }

    @Test(priority = 2, dependsOnMethods = "createUser")
    public void getUser()
    {
        Response response =given().spec(req).pathParam("petId", createdPet)
                .when().get("/pet/{petId}");

        response. then().contentType("application/json").statusCode(200).body("id", equalTo(createdPet)).log().all();
    }

    @Test(priority = 3)
    public void deleteUser()
    {
        Response response=given().spec(req).pathParam("petId", createdPet)
                .when().delete("pet/{petId}");
        response.then().statusCode(200);
    }

    @Test(priority = 4)
    public void verifyPetDeleted()
    {
        Response response=given().spec(req).pathParam("petId", createdPet)
                .when().get("/pet/{petId}");
        response.then().statusCode(404);
    }


    public void maxTokenLength()
    {
        Response response=given().when().get();
        List<Integer> tokens = response.jsonPath().getList("tokenLength");
        int max1= 0;
        for (int t:tokens)
        {
            if (max1<t)
            {
                max1=t;
            }
        }

        int max = Collections.max(tokens);
        System.out.println(max);
    }

    @DataProvider(name = "data")
    public Object[][] getData()
    {
       return new Object[][]{
                {"div","fif","200"},
                {"Sid","sim", 401}
        };
    }

    @Test(dataProvider = "data", dataProviderClass = A1.class)
    public void test(String username, String password, int statuscode)
    {
        Response response=given()
                .when().post("");
        int actualStatusCode=response.getStatusCode();
        Assert.assertEquals(statuscode, actualStatusCode);
    }
}
