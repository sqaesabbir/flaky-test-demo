package tests;
import org.testng.annotations.Test;
import static org.testng.Assert.*;
import java.util.Random;
public class LoginFlakyTest {
  boolean clickLogin(boolean explicitWait, Random r){
    int bannerDelayMs = r.nextInt(4000);
    if(!explicitWait) return bannerDelayMs < 3000;
    return true;
  }
  // Demo of flaky pattern - excluded from CI suite, run manually to observe flake
  @Test(invocationCount=20, groups="flaky-demo", enabled=false)
  public void sleepBasedLogin(){ assertTrue(clickLogin(false,new Random()),"element click intercepted by overlay"); }
  @Test(invocationCount=20)
  public void explicitWaitLogin(){ assertTrue(clickLogin(true,new Random())); }
}
