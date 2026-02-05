package FirstAppium.Appium;

import com.google.common.collect.ImmutableMap;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

/**
 * ScrollDemo - Demonstrates scrolling functionality in Appium
 * This class shows how to scroll to an element that is not currently visible on screen
 */
public class DragDropDemo extends BaseTest {

    @Test
    public void DragDropDemoTest() throws InterruptedException {

        // Navigate to the Views section which contains demo entries.
        // Using accessibility id is reliable on Android (maps to content-desc).
        driver.findElement(AppiumBy.accessibilityId("Views")).click();

        // From Views, open the "Drag and Drop" demo.
        driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();

        // Locate the draggable source element by its resource-id.
        // Do not call .click() here because we need the WebElement instance to obtain its element id.
        WebElement source = driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_1"));

        // Perform the native mobile drag gesture.
        // The executor expects the id of the element (hence the RemoteWebElement cast).
        // endX and endY are absolute screen coordinates where the element should be dragged to.
        ((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) source).getId(),
                "endX", 619,  // adjust for target device resolution
                "endY", 630   // adjust for target device resolution
        ));

        // Small pause to allow the UI to update. Use an explicit wait in real tests.
        Thread.sleep(2000);

        // Verify the demo's result text displays the expected "Dropped!" message.
        String Result = driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_result_text")).getText();
        Assert.assertEquals(Result, "Dropped!");
    }
}