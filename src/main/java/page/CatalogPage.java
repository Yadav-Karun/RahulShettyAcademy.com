package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.CommonActions;
import pojo.TestData;

public class CatalogPage extends CommonActions {

	public CatalogPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(css = "div[class*='mb-3']")
	List<WebElement> catalogProductsList;

	@FindBy(xpath = "//button[@class='btn w-10 rounded']")
	List<WebElement> addToCartButton;

	@FindBy(css = ".ng-animating")
	WebElement spinner;

	By toastMessage = By.cssSelector("#toast-container");

	@FindBy(xpath = "//button[@routerlink='/dashboard/cart']")
	WebElement cartLink;

	public void listOfProduct(TestData input) {
		for (int i = 0; i < catalogProductsList.size(); i++) {
			String productName = catalogProductsList.get(i).getText();
			for (String jsonProduct : input.getProduct()) {
				if (productName.contains(jsonProduct)) {
					waitForElementToDisappear(spinner);
					WebElement buttonAddToCart = addToCartButton.get(i);
					isClickable(buttonAddToCart);
					buttonAddToCart.click();
					waitForElementToDisappear(spinner);
					waitForElementToDisappear(toastMessage);
					break;
				}
			}
		}
		cartLink.click();
	}

	public CartPage goToCartPage() {
		CartPage cart = new CartPage(driver);
		return cart;
	}
}
