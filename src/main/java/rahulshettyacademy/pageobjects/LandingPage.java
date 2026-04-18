package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import rahulshetty.abtract.abstractcmponenets;

public class LandingPage extends abstractcmponenets{
	WebDriver driver;

	public LandingPage(WebDriver driver) {
		// initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

//WebElement username= 	driver.findElement(By.id("userEmail"));
//pagefactory
	@FindBy(id = "userEmail")
	WebElement username;
	// driver.findElement(By.id("userPassword")).sendKeys("Phoneb00k@");

	@FindBy(id = "userPassword")
	WebElement passwordele;

	// driver.findElement(By.id("login")).click();
	@FindBy(id = "login")
	WebElement submit;
	
	@FindBy(css= "[class*='flyInOut']")
	WebElement errormessage;

	public productCatalog loginApplication(String email, String password) {

		username.sendKeys(email);
		passwordele.sendKeys(password);
		submit.click();
		productCatalog catalog = new productCatalog(driver);
		return catalog;
	}

	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}
	public String getErrorMessage()
	{
		waitForWebElementToAppear(errormessage);
		return	errormessage.getText();
		 
	}

}
