package com.crm.advancedprem4.Basic;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfiragationAnnotation {
	@BeforeSuite 
	public void beforeSuit() {
		System.out.println("before suit");
	}
	@BeforeTest
	public void beforeTest() {
		System.out.println("before test"); 
	}
	@BeforeClass
	public void beforeClass() {
		System.out.println("before class");
	}
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("before method");
	}
	@Test
	public void test1() {
		System.out.println("Test1");
	}
	@Test
	public void test2() {
		System.out.println("Test2");
	}
	@Test
	public void test3() {
		System.out.println("Test3");
	}
	@AfterMethod
	public void afterMethod() {
		System.out.println("after method");
	}
	@AfterClass
	public void afterClass() {
		System.out.println("after class"); 
	}
	@AfterTest
	public void afterTest() {
		System.out.println("after test");
	}
	@AfterSuite
	public void afterSuit() {
		System.out.println("after suit");
	}

}
