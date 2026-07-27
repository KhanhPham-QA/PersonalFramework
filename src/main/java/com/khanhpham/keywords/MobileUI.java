package com.khanhpham.keywords;

import com.khanhpham.constants.DataConfig;
import com.khanhpham.drivers.DriverManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


import java.time.Duration;
import java.util.List;

public class MobileUI {

    private static final int TIME_OUT_DEFAULT = Integer.parseInt(DataConfig.TIMEOUT_EXPLICIT_DEFAULT);

    public static void clickElement (WebElement locator, int seconds){
        System.out.println("Ready to click element: " + locator);
        WaitUtils.waitForElementToBeClick(locator,seconds).click();
        System.out.println("Click element success with locator: " + locator + " within: " + seconds + "s");
    }

    public static void clickElement (WebElement locator){
        clickElement(locator,TIME_OUT_DEFAULT);
    }

    public static void clickElement (By locator, int seconds){
        System.out.println("Ready to click element: " + locator);
        WaitUtils.waitForElementToBeClick(locator,seconds).click();
        System.out.println("Click element success with locator: " + locator + " within: " + seconds + "s");
    }

    public static void clickElement (By locator){
        clickElement(locator,TIME_OUT_DEFAULT);
    }

    //---------------------------------------------------------------------------------------/

    public static void clearElement (WebElement locator, int seconds){
        System.out.println("Ready to clear values for element: " + locator);
        WebElement element = WaitUtils.waitForElementVisibility(locator,seconds);
        element.click();
        element.clear();
        System.out.println("Clear all values for element success with locator: " + locator + " within: " + seconds + "s");
    }

    public static void clearElement (WebElement locator){
        clearElement(locator,TIME_OUT_DEFAULT);
    }

    public static void clearElement (By locator, int seconds){
        System.out.println("Ready to clear values for element: " + locator);
        WebElement element = WaitUtils.waitForElementVisibility(locator,seconds);
        element.click();
        element.clear();
        System.out.println("Clear all values for element success with locator: " + locator + " within: " + seconds + "s");
    }

    public static void clearElement (By locator){
        clearElement(locator,TIME_OUT_DEFAULT);
    }

    //---------------------------------------------------------------------------------------/

    public static void sendValueForElement (WebElement locator, String value, int seconds){
        System.out.println("Ready to send value: " + value + " for element: " + locator);
        WebElement element = WaitUtils.waitForElementVisibility(locator,seconds);
        element.click();
        element.clear();
        element.sendKeys(value);
        System.out.println("Send value: " + value + " for element success with locator: " + locator + " within: " + seconds + "s");
    }

    public static void sendValueForElement (WebElement locator, String value){
        sendValueForElement(locator, value, TIME_OUT_DEFAULT);
    }

    public static void sendValueForElement (By locator, String value, int seconds){
        System.out.println("Ready to send value: " + value + " for element: " + locator);
        WebElement element = WaitUtils.waitForElementVisibility(locator,seconds);
        element.click();
        element.clear();
        element.sendKeys(value);
        System.out.println("Send value: " + value + " for element success with locator: " + locator + " within: " + seconds + "s");
    }

    public static void sendValueForElement (By locator, String value){
        sendValueForElement(locator, value, TIME_OUT_DEFAULT);
    }

    //---------------------------------------------------------------------------------------/

    public static String getTextElement (WebElement locator, int seconds){
        System.out.println("Ready to get text for element: " + locator);
        WebElement element = WaitUtils.waitForElementVisibility(locator,seconds);
        String result = element.getText();
        System.out.println("Get text for element success with locator: " + locator + " within: " + seconds + "s");
        return result;
    }

    public static String getTextElement (WebElement locator){
        return getTextElement(locator, TIME_OUT_DEFAULT);
    }

    public static String getTextElement (By locator, int seconds){
        System.out.println("Ready to get text for element: " + locator);
        WebElement element = WaitUtils.waitForElementVisibility(locator,seconds);
        String result = element.getText();
        System.out.println("Get text for element success with locator: " + locator + " within: " + seconds + "s");
        return result;
    }

    public static String getTextElement (By locator){
        return getTextElement(locator, TIME_OUT_DEFAULT);
    }

    //---------------------------------------------------------------------------------------/

    public static String getAttributeElement (WebElement locator, String attributeName, int seconds){
        System.out.println("Ready to get attribute: " + attributeName + " for element: " + locator);
        WebElement element = WaitUtils.waitForElementVisibility(locator,seconds);
        String result = element.getAttribute(attributeName);
        System.out.println("Get attribute: " + attributeName + " for element success with locator: " + locator + " within: " + seconds + "s");
        return result;
    }

    public static String getAttributeElement (WebElement locator, String attributeName){
        return getAttributeElement(locator, attributeName, TIME_OUT_DEFAULT);
    }

    public static String getAttributeElement (By locator, String attributeName, int seconds){
        System.out.println("Ready to get attribute: " + attributeName + " for element: " + locator);
        WebElement element = WaitUtils.waitForElementVisibility(locator,seconds);
        String result = element.getAttribute(attributeName);
        System.out.println("Get attribute: " + attributeName + " for element success with locator: " + locator + " within: " + seconds + "s");
        return result;
    }

    public static String getAttributeElement (By locator, String attributeName){
        return getAttributeElement(locator, attributeName, TIME_OUT_DEFAULT);
    }

    //---------------------------------------------------------------------------------------/

    public static boolean isElementDisplay (WebElement locator, int seconds){
        System.out.println("Checking element: " + locator + " is displaying ?");
        try {
            WebElement element = WaitUtils.waitForElementVisibility(locator,seconds);
            boolean result = element.isDisplayed();
            System.out.println("Element: " + locator + " is displaying success within: " + seconds + "s");
            return result;
        } catch (Exception e){
            System.out.println("An error occurring with element: " + locator + " can't display within: " +seconds + "s");
            return false;
        }
    }

    public static boolean isElementDisplay (WebElement locator){
        return isElementDisplay(locator, TIME_OUT_DEFAULT);
    }

    public static boolean isElementDisplay (By locator, int seconds){
        System.out.println("Checking element: " + locator + " is displaying ?");
        try {
            WebElement element = WaitUtils.waitForElementVisibility(locator,seconds);
            boolean result = element.isDisplayed();
            System.out.println("Element: " + locator + " is displaying success within: " + seconds + "s");
            return result;
        } catch (Exception e){
            System.out.println("An error occurring with element: " + locator + " can't display within: " +seconds + "s");
            return false;
        }
    }

    public static boolean isElementDisplay (By locator){
        return isElementDisplay(locator, TIME_OUT_DEFAULT);
    }

    //---------------------------------------------------------------------------------------/

    public static boolean isElementEnable (WebElement locator, int seconds){
        System.out.println("Checking element: " + locator + " is enable ?");
        try {
            WebElement element = WaitUtils.waitForElementVisibility(locator,seconds);
            boolean result = element.isEnabled();
            System.out.println("Element: " + locator + " is enable success within: " + seconds + "s");
            return result;
        } catch (Exception e){
            System.out.println("An error occurring with element: " + locator + " can't enable within: " +seconds + "s");
            return false;
        }
    }

    public static boolean isElementEnable (WebElement locator){
        return isElementEnable(locator, TIME_OUT_DEFAULT);
    }

    public static boolean isElementEnable (By locator, int seconds){
        System.out.println("Checking element: " + locator + " is enable ?");
        try {
            WebElement element = WaitUtils.waitForElementVisibility(locator,seconds);
            boolean result = element.isEnabled();
            System.out.println("Element: " + locator + " is enable success within: " + seconds + "s");
            return result;
        } catch (Exception e){
            System.out.println("An error occurring with element: " + locator + " can't enable within: " +seconds + "s");
            return false;
        }
    }

    public static boolean isElementEnable (By locator){
        return isElementEnable(locator, TIME_OUT_DEFAULT);
    }

    //---------------------------------------------------------------------------------------/

    public static boolean isElementSelected (WebElement locator, int seconds){
        System.out.println("Checking element: " + locator + " is selected ?");
        try {
            WebElement element = WaitUtils.waitForElementVisibility(locator,seconds);
            boolean result = element.isSelected();
            System.out.println("Element: " + locator + " is selected success within: " + seconds + "s");
            return result;
        } catch (Exception e){
            System.out.println("An error occurring with element: " + locator + " can't selected within: " +seconds + "s");
            return false;
        }
    }

    public static boolean isElementSelected (WebElement locator){
        return isElementSelected(locator, TIME_OUT_DEFAULT);
    }

    public static boolean isElementSelected (By locator, int seconds){
        System.out.println("Checking element: " + locator + " is selected ?");
        try {
            WebElement element = WaitUtils.waitForElementVisibility(locator,seconds);
            boolean result = element.isSelected();
            System.out.println("Element: " + locator + " is selected success within: " + seconds + "s");
            return result;
        } catch (Exception e){
            System.out.println("An error occurring with element: " + locator + " can't selected within: " +seconds + "s");
            return false;
        }
    }

    public static boolean isElementSelected (By locator){
        return isElementSelected(locator, TIME_OUT_DEFAULT);
    }

    public static void hideKeyboard (){
        try {
            AppiumDriver driver = DriverManager.getDriver();
            if (((AndroidDriver) driver).isKeyboardShown()){
                System.out.println("Ready to hide keyboard on device");
                ((AndroidDriver) driver).hideKeyboard();
                System.out.println("Hide keyboard success");
            } else {
                System.out.println("Hide keyboard failed because keyboard don't display");
            }
        } catch (Exception e) {
            System.out.println("An error occurred when try to hide / close keyboard" + " - " + e.getMessage());
        }
    }

    public static void turnOffNotification (){
        try {
            AppiumDriver driver = DriverManager.getDriver();
            List<WebElement> notifies = DriverManager.getDriver().findElements(By.id("com.android.systemui:id/notification_panel"));
            if (!(notifies.isEmpty()) && notifies.get(0).isDisplayed()){
                System.out.println("Ready to turn off notification");
                ((AndroidDriver) driver).navigate().back();
                System.out.println("Turn off notification success");
            } else {
                System.out.println("Notification is closing");
            }
        } catch (Exception e) {
            System.out.println("An error occurred when try to turn off notification" + " - " + e.getMessage());
        }
    }

    public static void turnOnNotification (){
        try {
            AppiumDriver driver = DriverManager.getDriver();
            List<WebElement> notifies = DriverManager.getDriver().findElements(By.id("com.android.systemui:id/notification_panel"));
            if ((notifies.isEmpty()) || !(notifies.get(0).isDisplayed())){
                System.out.println("Ready to turn on notification");
                ((AndroidDriver) driver).openNotifications();
                System.out.println("Turn on notification success");
            } else {
                System.out.println("Notification is turning on");
            }
        } catch (Exception e) {
            System.out.println("An error occurred when try to turn on notification" + " - " + e.getMessage());
        }
    }

    public static void getAppToShowMainScreen (String appPackage){
        AppiumDriver driver = DriverManager.getDriver();
        try {
            System.out.println("Ready to get the app show on main screen");
            ((AndroidDriver) driver).activateApp(appPackage);
            System.out.println("Get app to show on main screen success");
        } catch (Exception e) {
            System.out.println("An error occurred when try to get app show on main screen" + " - " + e.getMessage());
        }
    }

    public static void killApp (String appPackage){
        AppiumDriver driver = DriverManager.getDriver();
        try {
            System.out.println("Ready to kill app");
            ((AndroidDriver) driver).terminateApp(appPackage);
            System.out.println("Kill app success");
        } catch (Exception e) {
            System.out.println("An error occurred when try to kill app" + " - " + e.getMessage());
        }
    }

    public static void pushAppBackgroundWithin (int seconds){
        AppiumDriver driver = DriverManager.getDriver();
        try {
            System.out.println("Ready to push app into background within: " + seconds + "s");
            ((AndroidDriver) driver).runAppInBackground(Duration.ofSeconds(seconds));
            System.out.println("Push app into background success within" + seconds + "s");
        } catch (Exception e) {
            System.out.println("An error occurred when try to push app into background" + " - " + e.getMessage());
        }
    }

    public static boolean isAppInstall (String appPackage){
        AppiumDriver driver = DriverManager.getDriver();
        try {
            System.out.println("Checking the app is install ?");
            if (((AndroidDriver) driver).isAppInstalled(appPackage)){
                System.out.println("The app installed");
                return true;
            } else {
                System.out.println("The app have still not install");
                return false;
            }
        } catch (Exception e) {
            System.out.println("An error occurred when try to check app installed" + " - " + e.getMessage());
            return false;
        }
    }

    public static String getTextFromClipboard (){
        AppiumDriver driver = DriverManager.getDriver();
        try {
            System.out.println("Ready to get text form clipboard");
            String result = ((AndroidDriver) driver).getClipboardText();
            System.out.println("Get text form clipboard success");
            return result;
        } catch (Exception e) {
            System.out.println("An error occurred when try to get text from clipboard" + " - " + e.getMessage());
            return "";
        }
    }

    public static void setTextIntoClipboard (String text) {
        AppiumDriver driver = DriverManager.getDriver();
        try {
            System.out.println("Ready to set text into clipboard");
            ((AndroidDriver) driver).setClipboardText(text);
            System.out.println("Set text: " + text + " success into the clipboard");
        } catch (Exception e) {
            System.out.println("An error occurred when try to set text into clipboard" + " - " + e.getMessage());
        }
    }

    public static void clickBackAndroid () {
        AppiumDriver driver = DriverManager.getDriver();
        try {
            System.out.println("Ready to click back button of Android");
            ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.BACK));
            System.out.println("Click back button success");
        } catch (Exception e) {
            System.out.println("An error occurred when try to click back button" + " - " + e.getMessage());
        }
    }

    public static void clickHomeAndroid () {
        AppiumDriver driver = DriverManager.getDriver();
        try {
            System.out.println("Ready to click home button of Android");
            ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.HOME));
            System.out.println("Click home button success");
        } catch (Exception e) {
            System.out.println("An error occurred when try to click home button" + " - " + e.getMessage());
        }
    }

    public static void clickEnterAndroid () {
        AppiumDriver driver = DriverManager.getDriver();
        try {
            System.out.println("Ready to click enter button of Android");
            ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.ENTER));
            System.out.println("Click enter button success");
        } catch (Exception e) {
            System.out.println("An error occurred when try to click enter button" + " - " + e.getMessage());
        }
    }

    public static void acceptAlert (){
        AppiumDriver driver = DriverManager.getDriver();
        try {
            System.out.println("Ready to click accept in the Popup / Alert");
            driver.switchTo().alert().accept();
            System.out.println("Accept Popup / Alert success");
        } catch (Exception e){
            System.out.println("An error occurred when try to click accept Popup / Alert" + " - " + e.getMessage());
        }
    }

    public static void dismissAlert (){
        AppiumDriver driver = DriverManager.getDriver();
        try {
            System.out.println("Ready to click dismiss in the Popup / Alert");
            driver.switchTo().alert().dismiss();
            System.out.println("Dismiss Popup / Alert success");
        } catch (Exception e){
            System.out.println("An error occurred when try to click dismiss Popup / Alert" + " - " + e.getMessage());
        }
    }


}
