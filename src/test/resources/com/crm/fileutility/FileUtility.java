package com.crm.fileutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
public static String fromProperties(String key) throws IOException {
	Properties prop = new Properties();
	FileInputStream file = new FileInputStream("C:\\Users\\SHUBHAM LOHAKARE\\eclipse-workspace\\com.crm.advancedprem4\\src\\test\\java\\com\\crm\\advancedprem4\\Basic\\filename.properties");
	prop.load(file);
	return prop.getProperty(key); 
}
}
