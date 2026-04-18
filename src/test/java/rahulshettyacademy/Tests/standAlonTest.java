package rahulshettyacademy.Tests;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import rahulshettyacademy.pageobjects.LandingPage;

public class standAlonTest {

	// ✅ Helper method for safe clicking
	public static void safeClick(WebDriver driver, WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Scroll element into view
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		// Wait until clickable
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(element));
		// Perform JS click
		js.executeScript("arguments[0].click();", element);
	}

	public static void main(String[] args) throws InterruptedException {

		String productName = "ZARA COAT 3";
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
LandingPage landing = new LandingPage(driver);
		driver.findElement(By.id("userEmail")).sendKeys("nikulparmar666@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Phoneb00k@");
		driver.findElement(By.id("login")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		// Get all products
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

		// Find the desired product
		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
				.orElse(null);

		// Locate "Add to Cart" button
		WebElement addToCartBtn = prod.findElement(By.cssSelector(".card-body button:last-of-type"));
		safeClick(driver, addToCartBtn);

		// Wait for toast notification
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));

		// Wait until animation disappears
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

		// Navigate to cart using safe click
		WebElement cartButton = driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']"));
		safeClick(driver, cartButton);

		// Verify product in cart
		List<WebElement> cartProducts = driver.findElements(By.xpath("//li//div//h3"));
		boolean match = cartProducts.stream()
				.anyMatch(cartProductName -> cartProductName.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);

		// Proceed to checkout using safe click
		WebElement checkoutButton = driver.findElement(By.cssSelector(".totalRow button"));
		safeClick(driver, checkoutButton);

		WebElement selectmonth = driver.findElement(By.xpath("//select[@class='input ddl'] [1]"));
		Select dropdown = new Select(selectmonth);
		dropdown.selectByIndex(3);

		WebElement cvvcode = driver.findElement(By.xpath("//div[text()='CVV Code ']"));
		driver.findElement(with(By.tagName("input")).below(cvvcode)).sendKeys("123");

		WebElement nameoncard = driver.findElement(By.xpath("//div[text()='Name on Card ']"));
		driver.findElement(with(By.tagName("input")).below(nameoncard)).sendKeys("test");

		driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("Ind");
		List<WebElement> options = driver
				.findElements(By.xpath("//button[@class='ta-item list-group-item ng-star-inserted']"));
		//options.stream().anyMatch(countryname->countryname.click().equalsIgnoreCase("India"));
		
		options.stream()
	       .filter(country -> country.getText().equalsIgnoreCase("India"))
	       .findFirst()
	       .ifPresent(WebElement::click);

		driver.findElement(By.xpath("//a[text()='Place Order ']")).click();
		
		WebElement thankyou= driver.findElement(By.cssSelector(".hero-primary"));
		//Assert.assertEquals(  "Thankyou for the order.",thankyou );
		Assert.assertEquals(thankyou.getText(), "THANKYOU FOR THE ORDER.");
		driver.close();


	}
}
