package rahulshettyacademy.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshetty.abtract.abstractcmponenets;

public class productCatalog extends abstractcmponenets {
	WebDriver driver;

	public productCatalog(WebDriver driver) {
		// initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	

//List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
//pagefactory
	@FindBy(css = ".mb-3")
	List<WebElement> products;
	@FindBy(css = ".ng-animating")
	WebElement spinner;
	// driver.findElement(By.id("userPassword")).sendKeys("Phoneb00k@");
	By addtocart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");

	public List<WebElement> getproductList() {
		return products;
	}

	public WebElement getProductByname(String productName) {
		WebElement prod = getproductList().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
				.orElse(null);
		return prod;

	}

	public void addProducttoCart(String productName) {
		WebElement prod = getProductByname(productName);
		WebElement addToCartButton= prod.findElement(addtocart);
		safeClick(driver, addToCartButton);
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(spinner);
		
		
	}
}
