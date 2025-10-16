package page;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.CommonActions;
import pojo.TestData;

public class CartPage extends CommonActions {

	public CartPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//div[@class='cartSection'] //h3")
	List<WebElement> cartProductList;

	@FindBy(css = "li[class='totalRow'] button")
	WebElement checkOut;

	By cartProducts = By.cssSelector("div.cartSection h3");

	public List<String> listOfProduct(TestData input) {
		List<String> missingProducts = new ArrayList<>();
		waitForCartProductsToLoad(cartProducts);

		for (String jsonProduct : input.getProduct()) {
			boolean found = false;
			for (WebElement cartProduct : cartProductList) {
				String cartProductName = cartProduct.getText().trim();
				if (cartProductName.toLowerCase().contains(jsonProduct.trim().toLowerCase())) {
					found = true;
					break;
				}
			}
			if (!found) {
				missingProducts.add(jsonProduct);
			}
		}
		return missingProducts;
	}
	
	public PaymentPage goToPaymentPage() throws InterruptedException {
		scrollIntoView(checkOut);
		customWait(1);
		checkOut.click();
		
		PaymentPage payment = new PaymentPage(driver);
		return payment;
	}
}