package driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.AbstractDriverOptions;

public class Driver {
  public WebDriver getDriver(String browserType, AbstractDriverOptions options) {
    WebDriver driver;

    switch (browserType.toLowerCase()) {
      case "chrome":
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver((ChromeOptions) options);
        break;

      case "firefox":
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver((FirefoxOptions) options);
        break;

      default:
        throw new IllegalArgumentException("Неподдерживаемый браузер" + browserType);
    }
    return driver;
  }
}
