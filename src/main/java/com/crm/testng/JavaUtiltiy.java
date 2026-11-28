package com.crm.testng;

import java.time.LocalDateTime;


import java.time.format.DateTimeFormatter;
import java.util.Random;

public class JavaUtiltiy {

	public static String todayDate(String pattern){
		DateTimeFormatter format  = DateTimeFormatter.ofPattern(pattern);
		return (LocalDateTime.now()).format(format);
	}
	public static String plusDate(String pattern,int days){
		DateTimeFormatter format  = DateTimeFormatter.ofPattern(pattern);
		return ((LocalDateTime.now()).plusDays(days)).format(format);
	}
	public static String dynamicEmail(long bond , String name) {
		Random r = new Random();
		Long num = r.nextLong(bond);
		return name + num + "@gmail.com";
	}
	public static String dyDateAndTime(String name) {
		String dateTime = LocalDateTime.now().toString().replaceAll(":", "-");
		return name + dateTime;
	}

}

