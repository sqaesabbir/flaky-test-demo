package utils;
import org.openqa.selenium.*; import org.openqa.selenium.support.ui.*; import java.time.Duration;
public class WaitUtils {
  public static WebElement waitClickable(WebDriver d,By by){
    return new WebDriverWait(d,Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(by)); }
}
