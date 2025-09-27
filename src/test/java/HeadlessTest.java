import driver.Driver;
import org.apache.logging.log4j.LogManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class HeadlessTest {
  private static final org.apache.logging.log4j.Logger log = LogManager.getLogger();
  private static WebDriver driver;

  @BeforeAll
  static void setup(){
    ChromeOptions options = new ChromeOptions();
    options.addArguments("-headless");
    driver = new Driver().getDriver("chrome", options);
  }

  @BeforeEach
  public void startDriver(){
    driver.get("https://otus.home.kartushin.su/training.html");
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
  }

  @Test
  public void firstTest() {
    WebElement label = driver.findElement(By.id("textInput"));
    label.sendKeys("ОТУС");
    assertEquals("ОТУС",label.getAttribute("value"));
    log.info("Совпадает");
  }

  @AfterEach
  public void endDriver(){
    if(driver!= null){
      driver.close();
    }
  }

//    List<WebElement> findColor = driver.findElements(By.xpath("/html/body/div/div[1]/label"));
//    System.out.println(findColor.size() + " кол-во цветов");
//
//    String x = label.getAttribute("value");
//    System.out.println(x + " текст которы вписали");
//
//    String y = label.getCssValue("padding");
//    System.out.println(y + " отступ");
//
//    WebElement checkBox = driver.findElement(By.id("checkbox"));
//    checkBox.click();
//    driver.switchTo().alert().accept();
//
//    assertTrue(checkBox.isSelected());

}
