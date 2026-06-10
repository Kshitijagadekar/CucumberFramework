package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import pageObjects.OfferPage;
import pageObjects.PageObjectManager;
import utils.TestContexSetup;

public class OfferPageStepDefinition {
	
	public String offerPageProduct;
	public TestContexSetup TestContexSetup;
	public PageObjectManager pageObjectManager;
	public LandingPage landingpage;
	
	public OfferPageStepDefinition(TestContexSetup TestContexSetup) {
		this.TestContexSetup = TestContexSetup; 
	}
	
	
	@Then("^user search for (.+) same shortname in offer page$")
	public void user_search_for_same_shortname_in_offer_page(String shortname) throws InterruptedException {
		
		switchToOfferPage();
		OfferPage offerpage = TestContexSetup.pageObjectManager.OfferPage();
		offerpage.searchItem(shortname);
		
	   //TestContexSetup.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortname);
	   Thread.sleep(2000);
	   offerPageProduct = offerpage.getProductName();
	   
	  // offerPageProduct = TestContexSetup.driver.findElement(By.cssSelector("tr td:nth-child(1)")).getText();
	}
	
	public void switchToOfferPage() {
		
		//if switched to offer page --> then skiped below part
		//if(TestContexSetup.driver.getCurrentUrl().equalsIgnoreCase("https://rahulshettyacademy.com/seleniumPractise/#/offers"))
		//TestContexSetup.driver.findElement(By.linkText("Top Deals")).click();
		//pageObjectManager = new PageObjectManager(TestContexSetup.driver);
		
		LandingPage landingpage = TestContexSetup.pageObjectManager.getLandingPage();
		
		//LandingPage landingpage = new LandingPage(TestContexSetup.driver);
		landingpage.selectTopDealPage();
		TestContexSetup.genericUtils.SwitchWindowToChild();
	}
	
	@Then("validate product name in offer page matches with Landing Page")
	public void validate_product_name_in_offer_page_matches_with_Landing_Page() {
		
		Assert.assertEquals(offerPageProduct, TestContexSetup.landingPageproductname );;
	}

}
