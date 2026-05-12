package grid;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class GoogleTest1 {
	@Test
	public void HomePageClick() throws MalformedURLException
	{
		DesiredCapabilities caps = new DesiredCapabilities() ;
        caps.setBrowserName("chrome");

		WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444/"),caps);
		driver.get("https://google.com");
		System.out.println(driver.getTitle());
		driver.findElement(By.name("q")).sendKeys("jitendra joshi");
		
		// {"browserName":"chrome","platformName":"Windows 11"}
		// https://github.com/jitendrakujoshi/SeleniumGrid1.git
	}

}
