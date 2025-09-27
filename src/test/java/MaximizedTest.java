import driver.Driver;
import org.apache.logging.log4j.LogManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class MaximizedTest {
  private static final org.apache.logging.log4j.Logger log = LogManager.getLogger();
  private static WebDriver driver;
  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

  @BeforeAll
  static void setDriver() {
    ChromeOptions options = new ChromeOptions();
    driver = new Driver().getDriver("chrome", options);
    driver.manage().window().maximize();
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
  public void openMaxWindow(){
    var inputName = driver.findElement(By.xpath("//input[@id='name']"));
    var inputEmail = driver.findElement(By.xpath("//input[@id='email']"));
    var greenMessage = driver.findElement(By.xpath("//div[@id='messageBox']"));
    var send = driver.findElement(By.xpath("//button[@type='submit']"));
    log.info("Ищем поле для ввода имени");
    inputName.sendKeys("asdasd");
    inputEmail.sendKeys("asdf@sdfg.rt");
    send.click();
    String message = greenMessage.getText();
    assertEquals("Форма отправлена с именем: asdasd и email: asdf@sdfg.rt", message);
  }


}
