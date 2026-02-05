package FirstAppium.Appium;

import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

/**
 * ScrollDemo - Demonstrates scrolling functionality in Appium
 * This class shows how to scroll to an element that is not currently visible on screen
 */
public class ScrollDemo extends BaseTest {
    
    @Test
    public void ScrollDemoTest() throws InterruptedException {
        
        // Step 1: Click on "Views" menu item using accessibility ID
        // This navigates to the Views section which contains a long scrollable list
        driver.findElement(AppiumBy.accessibilityId("Views")).click();

        // Step 2: Scroll down to find "WebView" element using UiAutomator
        // 
        // UiScrollable - Android UI Automator class for scrollable containers
        // UiSelector() - Creates a new selector (defaults to the first scrollable container)
        // scrollIntoView() - Scrolls until the specified element is visible
        // text("WebView") - Finds the element with text "WebView"
        //
        // How it works:
        // 1. UiScrollable finds the scrollable container on the screen
        // 2. It automatically scrolls down (or up) until "WebView" text is visible
        // 3. If the element is already visible, no scrolling occurs
        // 4. Returns the found element once it's in view
        //
        // Note: This is Android-specific and uses the UiAutomator2 framework
        driver.findElement(
            AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"));"
            )
        );
        
        Thread.sleep(2000);
        
        // After this, "WebView" element is now visible on screen and can be interacted with
        // You can add .click() after findElement() to click on it:
        // driver.findElement(AppiumBy.androidUIAutomator("...")).click();
    }
}