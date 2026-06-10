package stepDefinitions;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.TestContexSetup;

public class Hooks {
	
	public TestContexSetup ContexSetup;
	
	public Hooks(TestContexSetup TestContexSetup) {
		this.ContexSetup = TestContexSetup;
	}
	
	@Before
    public void BeforeScenario() throws IOException {

		ContexSetup.driver =  ContexSetup.testBase.WebDriverManager();
    }
	
	
	
	@After
	public void AfterScenario() throws IOException {
		//ContexSetup.testBase.WebDriverManager().quit();
		 ContexSetup.driver.quit();
	}
	
	@AfterStep
	public void AddScreenshot(Scenario scenario) throws IOException {
		
		WebDriver driver = ContexSetup.testBase.WebDriverManager();
		
		if(scenario.isFailed()) {
		File sourcepath = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		 byte[] filecontent = FileUtils.readFileToByteArray(sourcepath);
		scenario.attach(filecontent, "image/png", "image");
		}
	}

}
