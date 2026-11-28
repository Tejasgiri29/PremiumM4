package utilities;

import java.io.FileInputStream;

import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	 static Properties prop;

	    public static void loadProperties() throws IOException {

	        FileInputStream fis = new FileInputStream(
	                "C:\\Users\\SHUBHAM LOHAKARE\\eclipse-workspace\\com.crm.advancedprem4\\src\\test\\resources\\com\\crm\\fileutility\\selenium.properties");

	        prop = new Properties();
	        prop.load(fis);
	    }
	    public static String getProperty(String key) {

	        return prop.getProperty(key);
	    }
}
