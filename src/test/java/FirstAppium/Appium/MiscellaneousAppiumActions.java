package FirstAppium.Appium;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.DeviceRotation;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class MiscellaneousAppiumActions extends BaseTest {

    @Test
    public void Miscellaneous() throws MalformedURLException, InterruptedException {
        // Navigate: Preference -> Preference dependencies
//        Activity activity = new Activity("io.appium.android.apis", "io.appium.android.apis.preference.PreferenceDependencies");
//        driver.startActivity(activity);
        ((JavascriptExecutor) driver).executeScript("mobile: startActivity",
                ImmutableMap.of("intent", "io.appium.android.apis/io.appium.android.apis.preference.PreferenceDependencies"));


        // Click on "3. Preference dependencies"
//        driver.findElement(By.xpath("//android.widget.TextView[@content-desc='3. Preference dependencies']")).click();

        // Click the checkbox
        driver.findElement(By.id("android:id/checkbox")).click();

        // Rotate the device to landscape mode
        DeviceRotation landScape = new DeviceRotation(0, 0, 90);
        driver.rotate(landScape);

        // Click the second RelativeLayout
        driver.findElement(By.xpath("(//android.widget.RelativeLayout)[2]")).click();


        // Verify WiFi settings alert title
        String alertTitle = driver.findElement(By.id("android:id/alertTitle")).getText();
        Assert.assertEquals(alertTitle, "WiFi settings");

        String text_ = "Louay Wifi";
//        driver.setClipboardText(test);

        // Set WiFi name
//        driver.findElement(By.id("android:id/edit")).sendKeys(driver.getClipboardText());
        driver.findElement(By.id("android:id/edit")).sendKeys(text_);

        driver.pressKey(new KeyEvent(AndroidKey.ENTER));
        // Click OK button (second button)
        driver.findElements(AppiumBy.className("android.widget.Button")).get(1).click();

        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        Thread.sleep(2000);
        driver.pressKey(new KeyEvent(AndroidKey.HOME));


    }

}