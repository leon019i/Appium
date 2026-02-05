package FirstAppium.Appium;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Assignment extends BaseTest {

    @Test
    public void AssignmentTest() {
        // Step 1: Click on "Views" menu item using accessibility ID
        // AccessibilityId is a reliable locator strategy for mobile elements
        driver.findElement(AppiumBy.accessibilityId("App")).click();


        driver.findElement(AppiumBy.accessibilityId("Alert Dialogs")).click();

        driver.findElement(AppiumBy.id("io.appium.android.apis:id/two_buttons")).click();

        driver.findElement(By.id("android:id/button1")).click();

//--------------------------------------------------------------



    }
}
