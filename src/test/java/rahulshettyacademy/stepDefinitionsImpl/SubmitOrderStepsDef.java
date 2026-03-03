package rahulshettyacademy.stepDefinitionsImpl;

import java.io.IOException;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOutpage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitOrderStepsDef extends BaseTest {
	public LandingPage landingpage;
	public ProductCatalogue prodCatalogue;
	public CartPage cartpage;
	public ConfirmationPage confirmationpage;

	@Given("The user laned on the ecommercesite")
	public void the_user_laned_on_the_ecommercesite() throws IOException {
		landingPage = launchApplication();
	}

	@Given("^The user logged in with (.+) and (.+)$")
	public void the_user_logged_in_with_username_and_password(String username, String password) {
		prodCatalogue = landingPage.loginApplication(username, password);
	}

	@When("^The user adds (.+) to the cart$")
	public void when_The_user_adds_product_to_the_cart(String prodName) {
		prodCatalogue.addProdductToCart(prodName);
	}

	@And("^checkout the (.+) and submit the order$")
	public void checkout_the_product_and_submit_the_order(String prodName) {
		cartpage = prodCatalogue.goToCartPage();
		Boolean match = cartpage.verifyCartProducts(prodName);
		Assert.assertTrue(match);
		CheckOutpage checkoutpage = cartpage.goToCheckout();
		String countSel = "Malawi";
		checkoutpage.selectCountry(countSel);
		confirmationpage = checkoutpage.submitOrder();
	}

	@Then("{string} message is displayed on Confirmationpage")
	public void thank_you_message_is_displayed_on_Confirmationpage(String string) {
		String confirmMsg = confirmationpage.getConfirmationmessage();
		Assert.assertTrue(confirmMsg.equalsIgnoreCase(string));
	}

	@Then("{string} message is displayed on loginpage")
	public void error_message_is_displayed_on_loginpage(String string) {
		Assert.assertEquals(landingPage.getLoginErrorMessage(), string);
		driver.close();	}
}
