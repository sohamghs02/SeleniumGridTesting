package gridtesting;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class demoSelGridtest {
	@Parameters("browser")
  @Test
  public void gridTesting(String browser) throws Exception {
		WebDriver driver;
		if(browser.equalsIgnoreCase("chrome")) {
			ChromeOptions options = new ChromeOptions();
			driver = new RemoteWebDriver(
					new URL("http://localhost:4444"),
					options);
		}

		else if(browser.equalsIgnoreCase("edge")) {
			EdgeOptions options = new EdgeOptions();
			driver = new RemoteWebDriver(
					new URL("http://localhost:4444"),
					options);
		}
		else {
			throw new IllegalArgumentException("Browser not supported");
		}

      driver.get("https://www.google.com");
      System.out.println(driver.getTitle());

      driver.quit();
  }
}
