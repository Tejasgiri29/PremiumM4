package com.crm.advancedprem4.Basic;

import org.testng.annotations.Test;

import com.crm.testng.DwsBaseclass2;

public class DwsWebPageTest extends DwsBaseclass2 {

    @Test
    public void testDwsHomePage() {

        System.out.println("DWS Home Page Test");
        System.out.println(driver.getTitle());
    }

    @Test
    public void testAnotherOperation() {

        System.out.println("Another DWS Test");
    }
}