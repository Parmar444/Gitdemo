
package rahulshettyacademy.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponnents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.orderPage;
import rahulshettyacademy.pageobjects.productCatalog;

public class submitordertest extends BaseTest {

    String productName = "ZARA COAT 3";

    @Test(dataProvider = "getData", groups = { "Purchase" })
    public void submitOrder(HashMap<String, String> input) throws IOException {

        productCatalog catalog =
                landing.loginApplication(input.get("email"), input.get("password"));

        List<WebElement> products = catalog.getproductList();
        catalog.addProducttoCart(input.get("productName"));

        CartPage cartPage = catalog.gotocartpage();
        Boolean match = cartPage.verifyProducts(input.get("productName"));
        Assert.assertTrue(match);

        CheckOutPage checkout = cartPage.getcheckout();
        checkout.selectExpiryMonth(3);
        checkout.selectCountry("India");
        checkout.enterCVV("123");
        checkout.enterNameOnCard("Test");
        checkout.placeOrder();

        Assert.assertEquals(
                checkout.getConfirmationMessage(),
                "THANKYOU FOR THE ORDER."
        );
    }

    @Test(dependsOnMethods = { "submitOrder" })
    public void orderHistoryTest() {

        productCatalog catalog =
                landing.loginApplication("nikulparmar666@gmail.com", "Phoneb00k@");

        orderPage orderpage = catalog.gotoorderpage();
        Assert.assertTrue(orderpage.verifyOrderDisplay(productName));
    }


@DataProvider
public Object[][] getData() throws IOException {

    List<HashMap<String, String>> data =
            BaseTest.getJsonDataToMap(
                    System.getProperty("user.dir")
                    + "/src/test/java/rahulshettyacademy/data/PurchaseOrder.json"
            );

    return new Object[][] {
            { data.get(0) },
            { data.get(1) }
    };

    }
}

//HashMap< String, String> map = new HashMap<String, String>();
//
//map.put("email", "nikulparmar666@gmail.com");
//map.put("password", "Phoneb00k@");
//map.put("productName", "ZARA COAT 3");
//
//HashMap< String, String> map1 = new HashMap<String, String>();
//
//map1.put("email", "nik@gmail.com");
//map1.put("password", "Phone@123");
//map1.put("productName", "ADIDAS ORIGINAL");

//@DataProvider
//	public Object[][] getData() 
//	{
//		return new Object[][] {{"nikulparmar666@gmail.com","Phoneb00k@","ZARA COAT 3"},{"nik@gmail.com","Phone@123","ADIDAS ORIGINAL"}}
// }
