package ConvertCsvToHashMap;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class CsvReader {

    public static Map<String, String>
    getTestData(String filePath,
                int rowNumber)
            throws Exception {

        Map<String, String> dataMap =
                new HashMap<>();

        BufferedReader br =
                new BufferedReader(
                        new FileReader(filePath));

        String headerLine =
                br.readLine();

        String[] headers =
                headerLine.split(",");

        String line;
        int currentRow = 1;

        while((line = br.readLine()) != null) {

            if(currentRow == rowNumber) {

                String[] values =
                        line.split(",");

                for(int i = 0;
                    i < headers.length;
                    i++) {

                    dataMap.put(
                            headers[i].trim(),
                            values[i].trim()
                    );
                }

                break;
            }

            currentRow++;
        }

        br.close();

        return dataMap;
    }


    //2. Add into Runtime Properties
    //
    //Inside Config class:
    Properties runTimeProperties;

    public void putHashmapStringTypeAsRunTimeProperty(
            HashMap<String, String> hashMap)
    {
        runTimeProperties.putAll(hashMap);
    }


    //3. Load CSV into Config

//    Config config = new Config();
//
//    Map<String, String> data =
//
//            CsvReader.getTestData(
//                    "TestData/UserDetails.csv",
//                    1
//            );
//
//config.putHashmapStringTypeAsRunTimeProperty(
//        new HashMap<>(data)
//            );
}