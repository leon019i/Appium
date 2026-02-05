package FirstAppium.Appium;

import java.net.MalformedURLException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import org.testng.Assert;
import io.appium.java_client.AppiumBy;

public class LongPress extends BaseTest {

    @Test
    public void LongPressGesture() throws MalformedURLException, InterruptedException {

        // Step 1: Click on "Views" menu item using accessibility ID
        // AccessibilityId is a reliable locator strategy for mobile elements
        driver.findElement(AppiumBy.accessibilityId("Views")).click();

        // Step 2: Click on "Expandable Lists" option using XPath
        // XPath locates the TextView element with content-desc="Expandable Lists"
        driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"Expandable Lists\"]")).click();

        // Step 3: Click on "1. Custom Adapter" option using accessibility ID
        driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter")).click();

        // Step 4: Find the "People Names" element that we want to long press
        // Store it in a WebElement variable for later use
        WebElement t = driver.findElement(By.xpath("//android.widget.TextView[@text='People Names']"));

        // Step 5: Perform long press gesture on the element
        // - Cast driver to JavascriptExecutor to use executeScript method
        // - "mobile: longClickGesture" is an Appium mobile gesture command
        // - Cast WebElement to RemoteWebElement to access getId() method
        // - getId() returns the internal element ID that Appium uses
        // - duration: 2000ms (2 seconds) - how long to hold the press
        longPressAction(t);


        Thread.sleep(2000);


//        Assertion
        String menueText = driver.findElement(By.id("android:id/title")).getText();
        Assert.assertEquals(menueText, "Sample menu");
        Assert.assertTrue(driver.findElement(By.id("android:id/title")).isDisplayed());


    }
}