package RestAssured;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;

import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class Test
{
    String token;
    String invId;

    public HashMap<String, Object> getData()
    {
    HashMap<String, Object> map = new HashMap<>();
    map.put("InvId", "123");
    map.put("amount", 1000);
    return map;
}

    @org.testng.annotations.Test
    public void createInvoice()
    {
        Response response=given().header("Authorization", "Bearer "+token).contentType(ContentType.JSON).body(getData())
                .when()
                .post("http://qa.aspireapp.com/invoice");
        int actualStatusCode=response.getStatusCode();
        Assert.assertEquals(actualStatusCode, 201);
        invId=response.jsonPath().getString("invId");

    }

    @org.testng.annotations.Test
    public void getInvoice()
    {
        Response response=given().header("Authorization", "Bearer "+token).contentType(ContentType.JSON)
                .when()
                .get("http://qa.aspireapp.com/invoice/{invId}");
        int actualStatusCode=response.getStatusCode();
        Assert.assertEquals(actualStatusCode, 200);
        Assert.assertEquals(actualStatusCode, 200);
        Assert.assertEquals(response.jsonPath().getString("invId"), invId);
        Assert.assertEquals(response.jsonPath().getString("amount"), 1000);

    }
}
