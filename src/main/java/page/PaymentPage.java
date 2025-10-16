package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import base.CommonActions;
import pojo.TestData;

public class PaymentPage extends CommonActions {

	public PaymentPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//div[contains(@class,'title') and contains(.,'CVV Code')]/following::input[1]")
	WebElement cvv;
	
	@FindBy(css = "div[class='form-group'] input[class='input txt text-validated']")
	WebElement country;
	
	@FindBy(xpath = "//button[@class='ta-item list-group-item ng-star-inserted'][2]")
	WebElement selectCountry;
	
	@FindBy(xpath = "//a[@class='btnn action__submit ng-star-inserted']")
	WebElement placeOrder;
	
	public void paymentForm(TestData input) {
		cvv.sendKeys(input.getCvv());
		country.sendKeys(input.getCountry());
		waitForElementToAppear(selectCountry);
		selectCountry.click();
		isClickable(placeOrder);
		placeOrder.click();
	}
	
	public ConfirmationMessage goToConfirmationPage() {
		ConfirmationMessage confirm = new ConfirmationMessage(driver);
		return confirm;
	}
}