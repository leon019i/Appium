package FirstAppium.Appium;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import org.testng.Assert;  // ✅ CORRECT IMPORT

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumBasics extends BaseTest {

	@Test
	public void Appium() throws MalformedURLException 
	{
	
		// Code to start server
		// AndroidDriver,IOSDriver
		// Appium code - > Appium -> Mobile
		// Actual automation
		// Xpath,id,accessabilityId,classname,androidautomator

		// driver.findElement(By.xpath(null))
		
		
		// Navigate: Preference -> Preference dependencies
        driver.findElement(AppiumBy.accessibilityId("Preference")).click();
        
        // Click on "3. Preference dependencies"
        driver.findElement(By.xpath("//android.widget.TextView[@content-desc='3. Preference dependencies']")).click();
        
        // Click the checkbox
        driver.findElement(By.id("android:id/checkbox")).click();
        
        // Click the second RelativeLayout
        driver.findElement(By.xpath("(//android.widget.RelativeLayout)[2]")).click();
        
        // Verify WiFi settings alert title
        String alertTitle = driver.findElement(By.id("android:id/alertTitle")).getText();
        Assert.assertEquals(alertTitle, "WiFi settings");
        
        // Set WiFi name
        driver.findElement(By.id("android:id/edit")).sendKeys("Louay Wifi");
        
        // Click OK button (second button)
        driver.findElements(AppiumBy.className("android.widget.Button")).get(1).click();

	
	}

}