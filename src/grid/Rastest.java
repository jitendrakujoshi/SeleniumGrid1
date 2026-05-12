package grid;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Rastest {

    @Test
    public void HomePageClick() throws Exception {

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setBrowserName("firefox");

        WebDriver driver = new RemoteWebDriver(
                new URL("http://localhost:4444/wd/hub"),
                caps
        );

        // Open Selenium official website
        driver.get("https://www.selenium.dev");

        Thread.sleep(3000);

        // Print title
        System.out.println("Page Title: " + driver.getTitle());

       // driver.quit();
    }
}
