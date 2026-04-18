package rahulshettyacademy.Tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponnents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.productCatalog;
import rahulshettyacademy.TestComponnents.Retry;

public class ErrorValidationsTest extends BaseTest {

	@Test(groups = {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void LoginErrorvalidation() throws IOException {

		String productName = "ZARA COAT 3";

		landing.loginApplication("nikulparmar666@gmail.com", "Phonebk@");

		Assert.assertEquals("Incorrect email  password.", landing.getErrorMessage());

	}

	@Test
	public void productErrorvalidaton() throws IOException {

		String productName = "ZARA COAT 3";

		productCatalog catalog = landing.loginApplication("nikulparmar666@gmail.com", "Phoneb00k@");
		// productCatalog catalog = new productCatalog(driver);
		List<WebElement> products = catalog.getproductList();
		catalog.addProducttoCart(productName);
		CartPage cartPage = catalog.gotocartpage();

		Boolean match = cartPage.verifyProducts("ZARA COAT 33");
		Assert.assertFalse(match);

	}

}
