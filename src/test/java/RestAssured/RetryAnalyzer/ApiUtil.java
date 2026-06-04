package RestAssured.RetryAnalyzer;

import io.restassured.response.Response;

public class ApiUtil {

    // Thread safe status code

    public static ThreadLocal<Integer>
            statusCode =
            new ThreadLocal<>();


    // Generic API method

    public static Response getResponseAndSetStatusCode(
            Response response) {

        // store status code

        statusCode.set(
                response.getStatusCode());

        return response;
    }


    // getter method

    public static int getStatusCode() {

        return statusCode.get();
    }
}