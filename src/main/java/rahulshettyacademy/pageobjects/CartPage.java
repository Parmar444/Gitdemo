package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.testng.Assert;

import rahulshetty.abtract.abstractcmponenets;

public class CartPage extends abstractcmponenets{
	
	public CartPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	

	
	@FindBy(xpath="//li//div//h3")
	List<WebElement> cartProducts;
	
	@FindBy (css=".totalRow button")
	WebElement checkoutButton;
	
	
	
	public boolean verifyProducts(String productName)
	
	{
		boolean match = cartProducts.stream().anyMatch(cartProductName -> cartProductName.getText().equalsIgnoreCase(productName));
		//Assert.assertTrue(match);
		return match;
	}
	
	//WebElement checkoutButton = driver.findElement(By.cssSelector(".totalRow button"));
	//safeClick(driver, checkoutButton);
	
	public CheckOutPage getcheckout()
	{
		safeClick( driver, checkoutButton);
		CheckOutPage checkout = new CheckOutPage(driver);
		return checkout;

	}

}
