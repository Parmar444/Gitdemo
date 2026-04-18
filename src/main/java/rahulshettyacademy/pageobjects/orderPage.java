package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.testng.Assert;

import rahulshetty.abtract.abstractcmponenets;

public class orderPage extends abstractcmponenets{
	
	public orderPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	

	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> productsNames;
	
	@FindBy (css=".totalRow button")
	WebElement checkoutButton;
	
	
	
	public boolean verifyOrderDisplay(String productName)
	
	{
		boolean match = productsNames.stream().anyMatch(cartProductName -> cartProductName.getText().equalsIgnoreCase(productName));
		//Assert.assertTrue(match);
		return match;
	}
	
	//WebElement checkoutButton = driver.findElement(By.cssSelector(".totalRow button"));
	//safeClick(driver, checkoutButton);
	
	
}
