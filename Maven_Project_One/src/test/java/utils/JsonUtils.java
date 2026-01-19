package utils;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.FileReader;

public class JsonUtils
{
   private static JsonObject jsonData;

   static
   {
try
{
    jsonData = JsonParser.parseReader(new FileReader("src/test/resources/Testdata/rediff_test_data.json")).getAsJsonObject();
}
catch (Exception e)
{
    throw new RuntimeException("Failed to load Json Test data", e);
}
   }
   public static String getRegisterData(String key)
   {
       return jsonData.getAsJsonObject("register").get(key).getAsString();
   }

}
