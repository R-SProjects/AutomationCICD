package rahulshettyacademy.Data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
	

@SuppressWarnings("deprecation")
public List<HashMap<String, String>> getJsonData() throws IOException {
String jsonContent=	FileUtils.readFileToString(new File(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy"));
//convert json string to hashmap using jackson utility
ObjectMapper mapper=new ObjectMapper();
List<HashMap<String, String>> jsonhashmap = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){});
return jsonhashmap;

}
}
