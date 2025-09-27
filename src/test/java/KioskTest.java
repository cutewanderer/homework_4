import driver.Driver;
import org.apache.logging.log4j.LogManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class KioskTest {

  private static final org.apache.logging.log4j.Logger log = LogManager.getLogger();
  private static WebDriver driver;

  @BeforeAll
  static void setup(){
    ChromeOptions options = new ChromeOptions();
    driver = new Driver().getDriver("chrome", options);
    driver.manage().window().fullscreen();
  }

  @BeforeEach
  public void startDriver(){
    driver.get("https://otus.home.kartushin.su/training.html");
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
  }
  @AfterEach
  public void endDriver(){
    if(driver!= null){
      driver.close();
    }
  }

  @Test
  public void openModalWindow(){
    WebElement openModalButton = driver.findElement(By.id("openModalBtn"));
    WebElement itModalWindow = driver.findElement(By.xpath("//h2[text()='Это модальное окно']"));
    openModalButton.click();
    log.info("Нажали на открытие модалки");
    assertTrue(itModalWindow.isDisplayed(), "Должна отображаться надпись");
    log.info("Надпись отображается");
  }
}

