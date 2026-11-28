package com.crm.fileutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
public static String fromProperties(String key) throws IOException {
	Properties prop = new Properties();
	FileInputStream file = new FileInputStream("C:\\Users\\SHUBHAM LOHAKARE\\eclipse-workspace\\com.crm.advancedprem4\\src\\test\\java\\com\\crm\\advancedprem4\\Basic\\filename.properties");
	prop.load(file);
	return prop.getProperty(key); 
}

public static String singleDataFromExcel(String sheet, int row, int colom) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\dwslogin.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet(sheet);
	return sh.getRow(row).getCell(colom).toString();
}

public static String[][] multipleDataFromExcel(String sheet, int PhysicalColom) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\dwslogin.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet(sheet);
	int row = sh.getPhysicalNumberOfRows();
	int colom = sh.getRow(PhysicalColom).getPhysicalNumberOfCells();
	System.out.println("row size :"+row);
	System.out.println("colm size :"+colom);
	String[][]str = new String[row][colom];
	for (int i = 0; i < 2; i++) {
		for (int j = 0; j < 2; j++) {
			str[i][j] = sh.getRow(i).getCell(j).toString();
		}
    }
	return str;
}
}