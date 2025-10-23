package utils;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonUtils {
	
	public static List<Map<String, String>> jsonDataReader(String nodeName) throws IOException {
		
		try {
			ObjectMapper mapper = new ObjectMapper();
			
			JsonNode node = mapper.readTree(new File("src/test/java/data/NewSignUp.json"));
			JsonNode dataNode = node.path(nodeName);
			
			return mapper.convertValue(dataNode, new TypeReference<List<Map<String, String>>>(){});
		
		}  catch (IOException e) {
			
			throw new RuntimeException("Failed to read JSON data: " + e.getMessage());
		}
	}

}
