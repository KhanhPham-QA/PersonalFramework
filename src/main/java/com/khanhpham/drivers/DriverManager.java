package com.khanhpham.drivers;

import io.appium.java_client.AppiumDriver;

public class DriverManager {

    private static ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();

    public static void setDriver (AppiumDriver driverOfDevice){
        driver.set(driverOfDevice);
    }

    public static AppiumDriver getDriver (){
        return driver.get();
    }

    public static void quickDriver (){
        if (driver.get() != null){
            getDriver().quit();
            driver.remove();
        }
    }
}
