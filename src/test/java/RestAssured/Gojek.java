package RestAssured;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class Gojek
{

    @Test
    public void getBooksApiValidation()
    {
        Response response=given().baseUri("https://demoqa.com").contentType(ContentType.JSON)
                .when().get("/BookStore/v1/Books");
        validateAllBooksFields(response);
    }

    public void validateAllBooksFields(Response response)
    {
       int statusCode= response.getStatusCode();
        Assert.assertEquals(statusCode, 200);
        // Validating 1st isbn is String.
        Long isbnValue=response.jsonPath().getLong("books[0].isbn");
        Assert.assertTrue(isbnValue instanceof Long);

        // Get the List of Author

        List<String> authorList = response.jsonPath().getList("books.author");
        // Print all Author
//        for (String author:authorList)
//        {
//            System.out.println(author);
//        }

        //Verify Author  is String
        List<String> authorName=response.jsonPath().getList("books.author");
        for (String author:authorName)
        {
            System.out.println(author);
            Assert.assertTrue(String.class.isInstance(author));
        }
        Assert.assertTrue(List.class.isInstance(authorName));


        // Verify page is Integer
        List<Integer> pages = response.jsonPath().getList("books.pages");
        for (int page:pages)
        {
            System.out.println(page);

        }
        Assert.assertTrue(List.class.isInstance(pages));



    }

    public void validateFieldDataTypes(Response response, String path, Class<?> dataType)
    {

    }


    @Test
    public  void getAuthorNameWithPageAndPublisherCondition()
    {
        Response response=given().baseUri("https://demoqa.com").contentType(ContentType.JSON)
                .when().get("/BookStore/v1/Books");
        validateAuthorNameWithPageAndPublisherCondition(response);
    }

    public void validateAuthorNameWithPageAndPublisherCondition(Response response)
    {
        // print author name with pages b/w 200 and 300 and published date is > 2015

        //get published year
        String date=response.jsonPath().get("books[0].publish_date");
        int year=Instant.parse(date).atZone(ZoneOffset.UTC).getYear();


        response.jsonPath().getList("books. findAll { it.pages >200 && it.pages < 300 && year>2015 }.author");
    }

    public void validateBooksResponse() {

        Response response =
                given()
                        .baseUri("https://bookstore.toolsqa.com")
                        .header("Content-Type", "application/json")
                        .when()
                        .get("/BookStore/v1/Books")
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        JsonPath js = response.jsonPath();

        // Validate books array exists
        List<Map<String, Object>> books = js.getList("books");

        Assert.assertNotNull(books);
        Assert.assertTrue(books.size() > 0);

        System.out.println("Total Books : " + books.size());

        for (Map<String, Object> book : books) {

            String isbn = (String) book.get("isbn");
            String title = (String) book.get("title");
            String author = (String) book.get("author");
            Integer pages = (Integer) book.get("pages");
            String publishDate = (String) book.get("publish_date");
            String website = (String) book.get("website");

            // Null validations
            Assert.assertNotNull(isbn, "ISBN is null");
            Assert.assertNotNull(title, "Title is null");
            Assert.assertNotNull(author, "Author is null");

            // Empty validations
            Assert.assertFalse(isbn.trim().isEmpty());
            Assert.assertFalse(title.trim().isEmpty());
            Assert.assertFalse(author.trim().isEmpty());

            // Datatype validations
            Assert.assertTrue(isbn instanceof String);
            Assert.assertTrue(title instanceof String);
            Assert.assertTrue(author instanceof String);
            Assert.assertTrue(pages instanceof Integer);

            // Pages validation
            Assert.assertTrue(pages > 0,
                    "Invalid pages count");

            // Website validation
            Assert.assertTrue(
                    website.startsWith("http://")
                            || website.startsWith("https://"));

            // Business Validation
            int year = Instant.parse(publishDate)
                    .atZone(ZoneOffset.UTC)
                    .getYear();

            if (pages > 200
                    && pages < 300
                    && year > 2016) {

                System.out.println(
                        "Author : " + author +
                                " | Pages : " + pages +
                                " | Year : " + year);
            }
        }
    }
}
