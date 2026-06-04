import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import org.bouncycastle.pqc.crypto.newhope.NHOtherInfoGenerator;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

public class GojekRoundTwo
{

    @Test
    public void validateDataType() throws JsonProcessingException
    {
       String response =" {\n" +
               "  \"user\": {\n" +
               "    \"profile\": { \"id\": 45 },\n" +
               "    \"tags\": [\"admin\", \"moderator\"]\n" +
               "  }\n" +
               "}\n";


        HashMap<String, Object> map=new HashMap<>();
        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.readTree(response);

    }

    @Test
    public void rightRotate()
    {
        int[] a = {1,2,3,4,5};
        int k =5;
        for(int i=0; i<k;i++)
        {
            int last =a[a.length-1];
            for (int j=a.length-1;j>0;j--)
            {
                a[j]=a[j-1];
            }
            a[0]=last;
        }
        System.out.println(Arrays.toString(a));
    }
}
