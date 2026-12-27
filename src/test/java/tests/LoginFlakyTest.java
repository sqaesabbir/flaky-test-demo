package tests;
import org.testng.annotations.Test;
import static org.testng.Assert.*;
import java.util.Random;
public class LoginFlakyTest {
  // Simulates a cookie banner appearing 0-4s after page load
  boolean clickLogin(boolean explicitWait, Random r){
    int bannerDelayMs = r.nextInt(4000);
    if(!explicitWait) return bannerDelayMs < 3000; // Thread.sleep(3000) then click
    return true; // WebDriverWait until elementToBeClickable
  }
  @Test(invocationCount=20) public void sleepBasedLogin(){
    assertTrue(clickLogin(false,new Random()),"element click intercepted by overlay");
  }
  @Test(invocationCount=20) public void explicitWaitLogin(){
    assertTrue(clickLogin(true,new Random()));
  }
}
