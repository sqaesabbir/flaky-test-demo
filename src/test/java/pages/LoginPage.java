package pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
public class LoginPage {
  private final WebDriver driver;
  private final By email=By.id("email"), password=By.id("password"), loginBtn=By.id("login");
  public LoginPage(WebDriver d){driver=d;}
  public void loginSleep(String e,String p) throws Exception{
    driver.findElement(email).sendKeys(e); driver.findElement(password).sendKeys(p);
    Thread.sleep(3000); driver.findElement(loginBtn).click(); // fragile
  }
  public void loginExplicitWait(String e,String p){
    driver.findElement(email).sendKeys(e); driver.findElement(password).sendKeys(p);
    new WebDriverWait(driver,Duration.ofSeconds(10))
      .until(ExpectedConditions.elementToBeClickable(loginBtn)).click(); // stable
  }
}
