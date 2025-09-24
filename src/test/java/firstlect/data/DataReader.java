package firstlect.data;

import java.util.HashMap;
import java.util.List;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
	
	
	public List<HashMap<String,String>> getJsonDataToHashMap() throws IOException {
		
		String jsonContent= FileUtils.readFileToString(new File(System.getProperty("user.dir") + "C:\\workspace_testNG\\SeleniumFrameworkDesign\\src\\test\\java\\firstlect\\data\\PurchaseOrder.json"),
				StandardCharsets.UTF_8);
		//reads json file converts to string
		// jsonContent has string format 
		// now we will convert string to hashmap using jackson databind
		ObjectMapper mapper=new ObjectMapper();
		List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){
		//this data is a list will have two hashmaps	 
		});
		return data;

}
}
