package RestAssured.SerializationDeserialUsingDataprovider;

import org.testng.annotations.DataProvider;

import java.util.Arrays;

public class PetDataProvider {

    @DataProvider(name = "petData")
    public Object[][] getPetData() {

        return new Object[][] {

                {
                        201,
                        1,
                        "Dogs",
                        "doggie1",
                        Arrays.asList("url1"),
                        "available"
                },

                {
                        202,
                        2,
                        "Cats",
                        "kitty",
                        Arrays.asList("url2"),
                        "pending"
                }
        };
    }
}