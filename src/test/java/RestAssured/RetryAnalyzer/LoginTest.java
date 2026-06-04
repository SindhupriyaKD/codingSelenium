package RestAssured.RetryAnalyzer;

import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class LoginTest
{

    @Test(
            retryAnalyzer =
                    RetryLogic.class)

    public void loginTest()
    {

        Response response =

                given()

                        .header("Content-Type",
                                "application/json")

                        .body("{\"user\":\"admin\"}")

                        .when()

                        .post(
                                "https://reqres.in/api/login");


        // store status code

        ApiUtil.getResponseAndSetStatusCode(response);


        System.out.println(
                "Status Code : "
                        + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(),200);


        response.then()
                .statusCode(200);
    }
}