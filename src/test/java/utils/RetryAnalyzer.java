package utils;
import org.testng.*;
public class RetryAnalyzer implements IRetryAnalyzer {
  private int count=0; private static final int MAX=1;
  public boolean retry(ITestResult r){ return count++ < MAX; }
}
