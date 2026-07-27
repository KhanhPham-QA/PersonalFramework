package com.khanhpham.keywords;

import com.khanhpham.constants.DataConfig;
import com.khanhpham.drivers.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WaitUtils {

    private static final int TIME_OUT_DEFAULT = Integer.parseInt(DataConfig.TIMEOUT_EXPLICIT_DEFAULT);

    public static WebElement waitForElementVisibility (WebElement locator, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.visibilityOf(locator));
        } catch (TimeoutException e) {
            throw new RuntimeException("Element: " + locator + " can't display within: " + seconds + "s");
        }
    }

    public static WebElement waitForElementVisibility (WebElement locator){
        return waitForElementVisibility(locator,TIME_OUT_DEFAULT);
    }

    public static WebElement waitForElementVisibility (By locator, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            throw new RuntimeException("Element: " + locator + " can't display within: " + seconds + "s");
        }
    }

    public static WebElement waitForElementVisibility (By locator){
        return waitForElementVisibility(locator,TIME_OUT_DEFAULT);
    }

    //--------------------------------------------------------------------------------------------------------\

    public static boolean waitForElementInVisibility (WebElement locator, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.invisibilityOf(locator));
        } catch (TimeoutException e) {
            throw new RuntimeException("Element: " + locator + " is displaying within: " + seconds + "s");
        }
    }

    public static boolean waitForElementInVisibility (WebElement locator){
        return waitForElementInVisibility(locator,TIME_OUT_DEFAULT);
    }

    public static boolean waitForElementInVisibility (By locator, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            throw new RuntimeException("Element: " + locator + " is displaying within: " + seconds + "s");
        }
    }

    public static boolean waitForElementInVisibility (By locator){
        return waitForElementInVisibility(locator,TIME_OUT_DEFAULT);
    }

    //--------------------------------------------------------------------------------------------------------\

    public static WebElement waitForElementToBeClick (WebElement locator, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (TimeoutException e) {
            throw new RuntimeException("Element: " + locator + " can't click within: " + seconds + "s");
        }
    }

    public static WebElement waitForElementToBeClick (WebElement locator){
        return waitForElementToBeClick(locator,TIME_OUT_DEFAULT);
    }

    public static WebElement waitForElementToBeClick (By locator, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (TimeoutException e) {
            throw new RuntimeException("Element: " + locator + " can't click within: " + seconds + "s");
        }
    }

    public static WebElement waitForElementToBeClick (By locator){
        return waitForElementToBeClick(locator,TIME_OUT_DEFAULT);
    }

    //--------------------------------------------------------------------------------------------------------\

    public static List<WebElement> waitForNumberElementDisplay (By locator, int number, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.numberOfElementsToBe(locator,number));
        } catch (TimeoutException e) {
            throw new RuntimeException("All elements have locator : " + locator + " can't display within: " + seconds + "s");
        }
    }

    public static List<WebElement> waitForNumberElementDisplay (By locator, int number){
        return waitForNumberElementDisplay(locator,number,TIME_OUT_DEFAULT);
    }

    //--------------------------------------------------------------------------------------------------------\

    public static boolean waitForAttributeOfElementToBe (WebElement locator, String attributeName, String value, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.attributeToBe(locator,attributeName,value));
        } catch (TimeoutException e) {
            throw new RuntimeException("Value: " + value + " of attribute : " + attributeName + " in element : " + locator + " can't display within: " + seconds + "s");
        }
    }

    public static boolean waitForAttributeOfElementToBe (WebElement locator, String attributeName, String value){
        return waitForAttributeOfElementToBe(locator, attributeName, value, TIME_OUT_DEFAULT);
    }

    public static boolean waitForAttributeOfElementToBe (By locator, String attributeName, String value, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.attributeToBe(locator,attributeName,value));
        } catch (TimeoutException e) {
            throw new RuntimeException("Value: " + value + " of attribute : " + attributeName + " in element : " + locator + " can't display within: " + seconds + "s");
        }
    }

    public static boolean waitForAttributeOfElementToBe (By locator, String attributeName, String value){
        return waitForAttributeOfElementToBe(locator, attributeName, value, TIME_OUT_DEFAULT);
    }

    //--------------------------------------------------------------------------------------------------------\

    public static boolean waitForTextOfElementDisplay (WebElement locator, String text, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.textToBePresentInElement(locator,text));
        } catch (TimeoutException e) {
            throw new RuntimeException("Text: " + text + " of element : " + locator + " can't display within: " + seconds + "s");
        }
    }

    public static boolean waitForTextOfElementDisplay (WebElement locator, String text){
        return waitForTextOfElementDisplay(locator, text, TIME_OUT_DEFAULT);
    }

    public static boolean waitForTextOfElementDisplay (By locator, String text, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator,text));
        } catch (TimeoutException e) {
            throw new RuntimeException("Text: " + text + " of element : " + locator + " can't display within: " + seconds + "s");
        }
    }

    public static boolean waitForTextOfElementDisplay (By locator, String text){
        return waitForTextOfElementDisplay(locator, text, TIME_OUT_DEFAULT);
    }

    //--------------------------------------------------------------------------------------------------------\

    public static boolean waitForElementToBeSelected (WebElement locator, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.elementToBeSelected(locator));
        } catch (TimeoutException e) {
            throw new RuntimeException("Element : " + locator + " can't selected: " + seconds + "s");
        }
    }

    public static boolean waitForElementToBeSelected (WebElement locator){
        return waitForElementToBeSelected(locator, TIME_OUT_DEFAULT);
    }

    public static boolean waitForElementToBeSelected (By locator, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.elementToBeSelected(locator));
        } catch (TimeoutException e) {
            throw new RuntimeException("Element : " + locator + " can't selected: " + seconds + "s");
        }
    }

    public static boolean waitForElementToBeSelected (By locator){
        return waitForElementToBeSelected(locator, TIME_OUT_DEFAULT);
    }

    //--------------------------------------------------------------------------------------------------------\

    public static WebElement waitForElementVisibilityInDom (By locator, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (TimeoutException e) {
            throw new RuntimeException("Element : " + locator + " can't show in DOM: " + seconds + "s");
        }
    }

    public static WebElement waitForElementVisibilityInDom (By locator){
        return waitForElementVisibilityInDom(locator, TIME_OUT_DEFAULT);
    }

    //--------------------------------------------------------------------------------------------------------\

    public static boolean waitForAttributeContain (WebElement locator, String attributeName, String value, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.attributeContains(locator,attributeName,value));
        } catch (TimeoutException e) {
            throw new RuntimeException("Value: " + value + " of attribute : " + attributeName + "in element: " + locator + " can't display within: " + seconds + "s");
        }
    }

    public static boolean waitForAttributeContain (WebElement locator, String attributeName, String value){
        return waitForAttributeContain(locator, attributeName, value, TIME_OUT_DEFAULT);
    }

    public static boolean waitForAttributeContain (By locator, String attributeName, String value, int seconds){
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
            return wait.until(ExpectedConditions.attributeContains(locator,attributeName,value));
        } catch (TimeoutException e) {
            throw new RuntimeException("Value: " + value + " of attribute : " + attributeName + "in element: " + locator + " can't display within: " + seconds + "s");
        }
    }

    public static boolean waitForAttributeContain (By locator, String attributeName, String value){
        return waitForAttributeContain(locator, attributeName, value, TIME_OUT_DEFAULT);
    }

}
