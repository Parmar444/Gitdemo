package rahulshetty.abtract;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.orderPage;

public class abstractcmponenets {
	
	protected WebDriver driver;
	public abstractcmponenets(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
	}
	public  void safeClick(WebDriver driver, WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Scroll element into view
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		// Wait until clickable
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(element));
		// Perform JS click
		js.executeScript("arguments[0].click();", element);
	}
	
	@FindBy(xpath= "//button[@routerlink='/dashboard/cart']")
	WebElement cartHeader;
	
	@FindBy(xpath= "//button[@routerlink='/dashboard/myorders']")
	WebElement orderHeader;
	

	public void waitForElementToAppear(By findBy)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));

	}
	
	public CartPage gotocartpage()
	{
		safeClick(driver, cartHeader);
		CartPage cartPage = new CartPage(driver);
		 return cartPage;
		
	}
	
	public orderPage gotoorderpage()
	{
		safeClick(driver, orderHeader);
		orderPage orderPage = new orderPage(driver);
		 return orderPage;
		
	}
	
	public void waitForElementToDisappear(WebElement ele  )
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOf(ele));
		
		
	}
	
	public void waitForElementToappear(WebElement confirmationMessage)
	
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(confirmationMessage));
	}
	public void waitForWebElementToAppear(WebElement findby)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(findby));

	}
}
