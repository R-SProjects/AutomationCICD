package rahulshettyacademy.Tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOutpage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class ErrorValidationTest extends BaseTest {
	@Test(groups={"ErrorHandling"},retryAnalyzer =rahulshettyacademy.TestComponents.Retry.class)
	public void loginErrorValidations() throws IOException {
		landingPage.loginApplication("abc@gmail.com", "Roodpa@123");
		Assert.assertEquals(landingPage.getLoginErrorMessage(), "Incorrects email or password.");

	}

	@Test
	public void ProductErrorValidation() throws IOException {
		String productname = "ADIDAS ORIGINAL";
		ProductCatalogue prodCatalogue = landingPage.loginApplication("efg@gmail.com", "Roopa@123");
		prodCatalogue.addProdductToCart(productname);
		CartPage cartpage = prodCatalogue.goToCartPage();
		Boolean match = cartpage.verifyCartProducts("ADIDAS ORIGINAL");
		Assert.assertTrue(match);

	}
}
