package rahulshettyacademy.Tests;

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

import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import rahulshettyacademy.pageobjects.LandingPage;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		String productname = "ADIDAS ORIGINAL";
		driver.get("https://rahulshettyacademy.com/client/");
		WebElement username = driver.findElement(By.id("userEmail"));
		WebElement password = driver.findElement(By.id("userPassword"));
		WebElement btn_login = driver.findElement(By.cssSelector("input[type='submit']"));
		username.sendKeys("abc@gmail.com");
		password.sendKeys("Roopa@123");
		btn_login.click();
	
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("mb-3")));
		List<WebElement> products = driver.findElements(By.className("mb-3"));

		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productname)).findFirst()
				.orElse(null);

		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".toast-message")));
		driver.findElement(By.xpath("//button[contains(@routerlink,'cart')]")).click();
		List<WebElement> cartProduts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = cartProduts.stream().anyMatch(item -> item.getText().equalsIgnoreCase(productname));
		Assert.assertTrue(match);
		WebElement btn_checkout = driver.findElement(By.xpath("//button[text()='Checkout']"));
		btn_checkout.click();
		String countSel = "Algeria";
		String c = String.valueOf(countSel.charAt(3));

		driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys(countSel.split(c)[0]);
		List<WebElement> countryList = driver.findElements(By.cssSelector(".ta-results span "));
		countryList.stream().filter(country -> country.getText().equalsIgnoreCase(countSel))
				.collect(Collectors.toList()).get(0).click();
		driver.findElement(By.cssSelector(".action__submit ")).click();
		String confrimMsg=driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confrimMsg.equalsIgnoreCase("Thankyou for the order."));
		System.out.println("Done");

	}


}
