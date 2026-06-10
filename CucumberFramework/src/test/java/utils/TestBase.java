package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestBase {

	public WebDriver driver;

	public WebDriver WebDriverManager() throws IOException {

		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") +"/src/test/resources/global.properties");
		Properties pro = new Properties();
		pro.load(fis);
		String url = pro.getProperty("QAUrl");
		String browser_properties = pro.getProperty("browser");
		String browser_maven = System.getProperty("browser");
		
		String browser = browser_maven != null ? browser_maven : browser_properties;
		
		/*
		 * ChromeOptions options = new ChromeOptions();
		 * 
		 * options.setBinary(
		 * "C:\\Users\\suraj\\AppData\\Local\\Google\\Chrome\\Application\\chrome.exe");
		 * 
		 * //options.addArguments("--headless=new");
		 * options.addArguments("--disable-gpu");
		 * options.addArguments("--window-size=1920,1080");
		 * options.addArguments("--remote-allow-origins=*");
		 * options.addArguments("--ignore-certificate-errors");
		 * options.addArguments("--allow-running-insecure-content");
		 * 
		 * driver = new ChromeDriver(options)
		 */
		 ;

		if (driver == null) {

			if (pro.getProperty("browser").equalsIgnoreCase("chrome")) {
				System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+"/src/test/resources/chromedriver.exe");
				driver = new ChromeDriver();
			}

			else if (pro.getProperty("browser") == "firefox") {

			}

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			driver.manage().window().maximize();
			driver.get(url);
			System.out.println(driver.getCurrentUrl());

			System.out.println(driver.getTitle());
			//Thread.sleep(5000);
			//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			

		}
		return driver;
	}
}
