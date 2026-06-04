package RestAssured;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;

public class BookUtility
{
    public static List<String> getAuthorNamesByPages(Response response, String condition)
    {
        String query= "books.findAll { it.pages "+ condition + " }.author";
        return response.jsonPath().getList(query);
    }

    @Test
    public void printAuthor()
    {
        Response response=given()
                .baseUri("https://demoqa.com")
                .when()
                .get("/BookStore/v1/Books");
        List<String> author=getAuthorNamesByPages(response, "==200|| it.pages ==300");
        for (String a:author)
        System.out.println(a);
        List<String> authors= getAuthorNamesByPages(response, ">250");
        System.out.println(authors);
    }
}
