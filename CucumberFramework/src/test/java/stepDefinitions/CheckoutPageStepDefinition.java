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
import pageObjects.CheckoutPage;
import pageObjects.LandingPage;
import utils.TestContexSetup;

public class CheckoutPageStepDefinition {
	
	public WebDriver driver; 
	public String landingPageproductname;
	public String offerPageProduct;
	public TestContexSetup TestContexSetup;
	public CheckoutPage checkoutPage;
	
	public CheckoutPageStepDefinition(TestContexSetup TestContexSetup) {
		this.TestContexSetup = TestContexSetup; 
		this.checkoutPage = TestContexSetup.pageObjectManager.getCheckoutPage();
	}
	
	@Then ("verify user has ability to enter promo code and place the order")
	public void verify_user_has_ability_to_enter_promo_code_and_place_the_order() {
		
	
		Assert.assertTrue(checkoutPage.VerifyPromo());
		Assert.assertTrue(checkoutPage.VerifyPlaceOrder());
	}
	
	@Then("^user proceeds to checkout and validate the (.+) items in checkout page$")
	public void user_proceeds_to_checkout(String name) throws InterruptedException {
		
		checkoutPage.CheckoutItems();
		Thread.sleep(2000);
		
	}
	

	
	
	

}
