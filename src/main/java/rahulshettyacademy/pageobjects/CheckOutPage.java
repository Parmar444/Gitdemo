
package rahulshettyacademy.pageobjects;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

//import rahulshetty.abstractcomponents.AbstractComponents;
import rahulshetty.abtract.abstractcmponenets;

public class CheckOutPage extends abstractcmponenets {

    public CheckOutPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // ✅ Month dropdown
    @FindBy(xpath = "(//select[@class='input ddl'])[1]")
    private WebElement selectMonth;

    // ✅ CVV label (used for relative locator)
    @FindBy(xpath = "(//input[@type='text'])[2]")
    private WebElement cvvLabel;

    // ✅ Name on Card label (used for relative locator)
    @FindBy(xpath = "(//input[@type='text'])[3]")
    private WebElement nameOnCardLabel;

    // ✅ Country input
    @FindBy(xpath = "//input[@placeholder='Select Country']")
    private WebElement countryInput;

    // ✅ Country suggestions
    @FindBy(xpath = "//button[@class='ta-item list-group-item ng-star-inserted']")
    private List<WebElement> countryOptions;

    // ✅ Place Order button
    @FindBy(xpath = "//a[text()='Place Order ']")
    private WebElement placeOrderButton;

    // ✅ Thank you message
    @FindBy(css = ".hero-primary")
    private static WebElement confirmationMessage;

    /* ================= Actions ================= */

    public void selectExpiryMonth(int index) {
        Select dropdown = new Select(selectMonth);
        dropdown.selectByIndex(index);
    }

    public void enterCVV(String cvv) {
        
    	cvvLabel.sendKeys(cvv);
    }

    public void enterNameOnCard(String name) {
    	nameOnCardLabel.sendKeys(name);
    }

    public void selectCountry(String countryName) {
        countryInput.sendKeys(countryName.substring(0, 3));

        countryOptions.stream()
                .filter(country -> country.getText().equalsIgnoreCase(countryName))
                .findFirst()
                .ifPresent(WebElement::click);
    }

    public void placeOrder() {
        safeClick(driver, placeOrderButton);
    }

    public String getConfirmationMessage() {
        return confirmationMessage.getText();
    }
}
