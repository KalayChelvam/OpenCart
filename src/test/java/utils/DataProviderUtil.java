package utils;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;

public class DataProviderUtil {
	
	
	@DataProvider(name = "fetchData")
	public static Object[][] getData(Method m ) throws IOException {
		
		String nodeName = m.getName();
		List<Map<String, String>> data = JsonUtils.jsonDataReader(nodeName);
		
		Object[][] dataArray = new Object[data.size()][1];
		for (int i=0; i<data.size(); i++) {
			dataArray[i][0] = data.get(i);
		}
		
		return dataArray;
	}

}
