package firstlect.TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer{
    
	int count=0;
	int maxTry=1; //no of times we are going to run a code
	
	
	@Override
	public boolean retry(ITestResult result) { //failed will reach here
		if(count<maxTry) {
			count++;
			return true;  //as long as this method returns tru, it keeps rerunning, because this method expects false to not run
		}
		return false;
	}

}
//we use this wherever we think test is flaky and could be a sstem error and can be rechecked once again