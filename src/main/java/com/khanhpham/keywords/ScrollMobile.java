package com.khanhpham.keywords;

import com.khanhpham.constants.DataConfig;
import com.khanhpham.drivers.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ScrollMobile {

    private static final int TIME_SCROLL = Integer.parseInt(DataConfig.TIMEOUT_SCROLL_DEFAULT);
    private static final int NUMBER_RETRY = Integer.parseInt(DataConfig.NUMBER_RETRY);

    private static Point calCenterElement (Point location, Dimension size){
        return new Point(location.getX() + size.getWidth() / 2, location.getY() + size.getHeight() / 2);
    }

    public static void scrollCenterElementDownToUp (WebElement element){
        try {
            Point location = element.getLocation();
            Dimension size = element.getSize();
            Point getCenterElement = calCenterElement(location,size);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH,"finger");
            Sequence sequence = new Sequence(finger,1);
            sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),getCenterElement));
            sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            sequence.addAction(finger.createPointerMove(Duration.ofSeconds(TIME_SCROLL), PointerInput.Origin.viewport(),getCenterElement.getX(),getCenterElement.getY() - 200));
            sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            DriverManager.getDriver().perform(Collections.singleton(sequence));
        }catch (Exception e){
            throw new RuntimeException("Scroll from down to up in center element: " + element + " is failed");
        }
    }

    public static void scrollCenterElementUpToDown (WebElement element){
        try {
            Point location = element.getLocation();
            Dimension size = element.getSize();
            Point getCenterElement = calCenterElement(location,size);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH,"finger");
            Sequence sequence = new Sequence(finger,1);
            sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),getCenterElement));
            sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            sequence.addAction(finger.createPointerMove(Duration.ofSeconds(TIME_SCROLL), PointerInput.Origin.viewport(),getCenterElement.getX(),getCenterElement.getY() + 200));
            sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            DriverManager.getDriver().perform(Collections.singleton(sequence));
        }catch (Exception e){
            throw new RuntimeException("Scroll from up to down in center element: " + element + " is failed");
        }
    }

    public static void scrollCenterElementLeftToRight (WebElement element){
        try {
            Point location = element.getLocation();
            Dimension size = element.getSize();
            Point getCenterElement = calCenterElement(location,size);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH,"finger");
            Sequence sequence = new Sequence(finger,1);
            sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),getCenterElement));
            sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            sequence.addAction(finger.createPointerMove(Duration.ofSeconds(TIME_SCROLL), PointerInput.Origin.viewport(),getCenterElement.getX() + 150,getCenterElement.getY()));
            sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            DriverManager.getDriver().perform(Collections.singleton(sequence));
        }catch (Exception e){
            throw new RuntimeException("Scroll from left to right in center element: " + element + " is failed");
        }
    }

    public static void scrollCenterElementRightToLeft(WebElement element){
        try {
            Point location = element.getLocation();
            Dimension size = element.getSize();
            Point getCenterElement = calCenterElement(location,size);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH,"finger");
            Sequence sequence = new Sequence(finger,1);
            sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),getCenterElement));
            sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            sequence.addAction(finger.createPointerMove(Duration.ofSeconds(TIME_SCROLL), PointerInput.Origin.viewport(),getCenterElement.getX() - 150,getCenterElement.getY()));
            sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            DriverManager.getDriver().perform(Collections.singleton(sequence));
        }catch (Exception e){
            throw new RuntimeException("Scroll from right to left in center element: " + element + " is failed");
        }
    }

    public static void scrollBasedOnDistanceDownToUp (){
        try {
            Dimension size = DriverManager.getDriver().manage().window().getSize();

            int startX = (int) (size.getWidth() * 0.5);
            int startY = (int) (size.getHeight() * 0.5);
            int endX = startX;
            int endY = (int) (size.getHeight() * 0.25);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH,"finger");
            Sequence sequence = new Sequence(finger,1);
            sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),startX,startY));
            sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            sequence.addAction(finger.createPointerMove(Duration.ofSeconds(TIME_SCROLL), PointerInput.Origin.viewport(),endX,endY));
            sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            DriverManager.getDriver().perform(Collections.singleton(sequence));
        }catch (Exception e){
            throw new RuntimeException("Scroll from down to up is failed");
        }

    }

    public static void scrollBasedOnDistanceUpToDown (){
        try {
            Dimension size = DriverManager.getDriver().manage().window().getSize();

            int startX = (int) (size.getWidth() * 0.5);
            int startY = (int) (size.getHeight() * 0.5);
            int endX = startX;
            int endY = (int) (size.getHeight() * 0.75);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH,"finger");
            Sequence sequence = new Sequence(finger,1);
            sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),startX,startY));
            sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            sequence.addAction(finger.createPointerMove(Duration.ofSeconds(TIME_SCROLL), PointerInput.Origin.viewport(),endX,endY));
            sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            DriverManager.getDriver().perform(Collections.singleton(sequence));
        }catch (Exception e){
            throw new RuntimeException("Scroll from up to down in element is failed");
        }

    }

    public static void scrollBasedOnDistanceLeftToRight (){
        try {
            Dimension size = DriverManager.getDriver().manage().window().getSize();

            int startX = (int) (size.getWidth() * 0.5);
            int startY = (int) (size.getHeight() * 0.5);
            int endX = (int) (size.getWidth() * 0.75);
            int endY = startY;

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH,"finger");
            Sequence sequence = new Sequence(finger,1);
            sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),startX,startY));
            sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            sequence.addAction(finger.createPointerMove(Duration.ofSeconds(TIME_SCROLL), PointerInput.Origin.viewport(),endX,endY));
            sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            DriverManager.getDriver().perform(Collections.singleton(sequence));
        }catch (Exception e){
            throw new RuntimeException("Scroll from left to right in element is failed");
        }

    }

    public static void scrollBasedOnDistanceRightToLeft (){
        try {
            Dimension size = DriverManager.getDriver().manage().window().getSize();

            int startX = (int) (size.getWidth() * 0.5);
            int startY = (int) (size.getHeight() * 0.5);
            int endX = (int) (size.getWidth() * 0.25);
            int endY = startY;

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH,"finger");
            Sequence sequence = new Sequence(finger,1);
            sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),startX,startY));
            sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            sequence.addAction(finger.createPointerMove(Duration.ofSeconds(TIME_SCROLL), PointerInput.Origin.viewport(),endX,endY));
            sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            DriverManager.getDriver().perform(Collections.singleton(sequence));
        }catch (Exception e){
            throw new RuntimeException("Scroll from right to left in element is failed");
        }

    }

    public static void scrollGestureUp (){
        Dimension size = DriverManager.getDriver().manage().window().getSize();

        Map<String, Object> scrollGesture = new HashMap<>();
        scrollGesture.put("left", size.getWidth() * 0.5);
        scrollGesture.put("top", size.getHeight() * 0.25);
        scrollGesture.put("width", size.getWidth() * 0.4);
        scrollGesture.put("height", size.getHeight() * 0.65);
        scrollGesture.put("direction", "down");
        scrollGesture.put("speed", 2500);
        scrollGesture.put("percent",1);
        DriverManager.getDriver().executeScript("mobile: scrollGesture",scrollGesture);

    }

    public static void scrollGestureDown (){
        Dimension size = DriverManager.getDriver().manage().window().getSize();

        Map<String, Object> scrollGesture = new HashMap<>();
        scrollGesture.put("left", size.getWidth() * 0.5);
        scrollGesture.put("top", size.getHeight() * 0.75);
        scrollGesture.put("width", size.getWidth() * 0.4);
        scrollGesture.put("height", size.getHeight() * 0.15);
        scrollGesture.put("direction", "up");
        scrollGesture.put("speed", 2500);
        scrollGesture.put("percent",1);
        DriverManager.getDriver().executeScript("mobile: scrollGesture",scrollGesture);

    }

    public static boolean scrollDownToUpFindElement (By locator, int numberRetry){

        System.out.println("Ready to find the element: " + locator);
        try {
            for (int i = 0; i < numberRetry; i++){
                if (MobileUI.isElementDisplay(locator, 0)){
                    System.out.println("Element is show on the screen within: " + (i + 1) + " of times");
                    return true;
                }
                System.out.println("Turn " + (i + 1) + " not found -> Scrolling down...");
                scrollBasedOnDistanceDownToUp();
                System.out.println("--> Scroll turn " + (i + 1) + " completed.");
            }
        } catch (Exception e){
            System.out.println("An error occurring to try scrolling finding element");
            return false;
        }
        System.out.println("❌ Element don't show on the screen after " + numberRetry + " retries");
        return false;
    }

    public static boolean scrollDownToUpFindElement (By locator){
        return scrollDownToUpFindElement(locator, NUMBER_RETRY);
    }

    public static boolean scrollUpToDownFindElement (By locator, int numberRetry){

        System.out.println("Ready to find the element: " + locator);
        try {
            for (int i = 0; i < numberRetry; i++){
                if (MobileUI.isElementDisplay(locator, 0)){
                    System.out.println("Element is show on the screen within: " + (i + 1) + " of times");
                    return true;
                }
                System.out.println("Turn " + (i + 1) + " not found -> Scrolling down...");
                scrollBasedOnDistanceUpToDown();
                System.out.println("--> Scroll turn " + (i + 1) + " completed.");
            }
        } catch (Exception e){
            System.out.println("An error occurring to try scrolling finding element");
            return false;
        }
        System.out.println("❌ Element don't show on the screen after " + numberRetry + " retries");
        return false;
    }

    public static boolean scrollUpToDownFindElement (By locator){
        return scrollUpToDownFindElement(locator, NUMBER_RETRY);
    }

    public static boolean scrollLeftToRightFindElement (By locator, int numberRetry){

        System.out.println("Ready to find the element: " + locator);
        try {
            for (int i = 0; i < numberRetry; i++){
                if (MobileUI.isElementDisplay(locator, 0)){
                    System.out.println("Element is show on the screen within: " + (i + 1) + " of times");
                    return true;
                }
                System.out.println("Turn " + (i + 1) + " not found -> Scrolling down...");
                scrollBasedOnDistanceLeftToRight();
                System.out.println("--> Scroll turn " + (i + 1) + " completed.");
            }
        } catch (Exception e){
            System.out.println("An error occurring to try scrolling finding element");
            return false;
        }
        System.out.println("❌ Element don't show on the screen after " + numberRetry + " retries");
        return false;
    }

    public static boolean scrollLeftToRightFindElement (By locator){
        return scrollLeftToRightFindElement(locator, NUMBER_RETRY);
    }

    public static boolean scrollRightToLeftFindElement (By locator, int numberRetry){

        System.out.println("Ready to find the element: " + locator);
        try {
            for (int i = 0; i < numberRetry; i++){
                if (MobileUI.isElementDisplay(locator, 0)){
                    System.out.println("Element is show on the screen within: " + (i + 1) + " of times");
                    return true;
                }
                System.out.println("Turn " + (i + 1) + " not found -> Scrolling down...");
                scrollBasedOnDistanceRightToLeft();
                System.out.println("--> Scroll turn " + (i + 1) + " completed.");
            }
        } catch (Exception e){
            System.out.println("An error occurring to try scrolling finding element");
            return false;
        }
        System.out.println("❌ Element don't show on the screen after " + numberRetry + " retries");
        return false;
    }

    public static boolean scrollRightToLeftFindElement (By locator){
        return scrollRightToLeftFindElement(locator, NUMBER_RETRY);
    }



}
