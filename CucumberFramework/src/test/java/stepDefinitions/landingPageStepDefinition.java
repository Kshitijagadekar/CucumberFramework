package stepDefinitions;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import utils.TestContexSetup;

public class landingPageStepDefinition {
	
	public WebDriver driver; 
	public String landingPageproductname;
	public String offerPageProduct;
	public TestContexSetup TestContexSetup;
	public LandingPage landingpage;
	
	public landingPageStepDefinition(TestContexSetup TestContexSetup) {
		this.TestContexSetup = TestContexSetup; 
		this.driver = TestContexSetup.driver;
		//this.driver = TestContexSetup.driver;
		this.landingpage = TestContexSetup.pageObjectManager.getLandingPage();
	}
	
	@Given("User is on GreenCart Landing page")
	public void user_is_on_green_cart_landing_page() throws InterruptedException{
	    
		Thread.sleep(10000);
		System.out.println("Current url :"+ driver.getCurrentUrl());
		System.out.println("Page Title : "+driver.getTitle());
		System.out.println("Page source Length :" +driver.getPageSource().length());
		
		//System.out.println(driver.getTitle());
	   //WebDriverWait wait = new WebDriverWait(TestContexSetup.driver, Duration.ofSeconds(10));
	  // wait.until(ExpectedConditions.titleContains("GreenKart"));
		//System.out.println("Page Title is: " + landingpage.getTitleLandingPage());
	
	//	Assert.assertTrue(driver.getTitle().contains("GreenKart"));
		Assert.assertEquals(landingpage.getTitleLandingPage(), "GreenKart - veg and fruits kart");
		
		//Assert.assertTrue(landingpage.getTitleLandingPage().contains("GreenKart - veg and fruits kart"));
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\suraj\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		//TestContexSetup.driver = new ChromeDriver();
		//TestContexSetup.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		
		
	}
	@When("^user search with shortname (.+) and extracted actual name of product$")
	public void user_search_with_shortname_and_extracted_actual_name_of_product(String shortname) throws InterruptedException {
	  
		
		landingpage.searchItem(shortname);
		
		//TestContexSetup.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortname);
		Thread.sleep(2000);
		TestContexSetup.landingPageproductname = landingpage.getProductName().split("-")[0].trim();
		System.out.println(TestContexSetup.landingPageproductname  + " is extracted from HomePage");
		
	}
	
	@When("Added {string} items of the selected product to cart")
	public void added_items_product(String quantity) {
		
		landingpage.Increment(Integer.parseInt(quantity));
		landingpage.addToCart();
	}
	

}
