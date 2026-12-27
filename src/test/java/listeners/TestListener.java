package listeners;
import org.testng.*;
public class TestListener implements ITestListener {
  public void onTestFailure(ITestResult r){ System.out.println("FAILED: "+r.getName()); }
  public void onTestSuccess(ITestResult r){ System.out.println("PASSED: "+r.getName()); }
}
