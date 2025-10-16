package tests;

import java.io.File;
import java.io.IOException;
import java.util.List;
import org.testng.Assert;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import page.CartPage;
import page.CatalogPage;
import page.ConfirmationMessage;
import page.LoginPage;
import page.PaymentPage;
import page.RegisterPage;
import pojo.TestData;
import testbase.BaseTest;

public class RahulShettyAcademy extends BaseTest {

	@Test(dataProvider = "sendData", retryAnalyzer = retry.RetryAnalyzer.class)
	public void E2ETesting(TestData input) throws IOException, InterruptedException {
		RegisterPage register = launchApplication();
		register.registerationDetails(input);

		LoginPage login = register.goToLoginPage();
		login.loginDetails(input);

		CatalogPage catalog = login.goToCatalogPage();
		catalog.listOfProduct(input);

		CartPage cart = catalog.goToCartPage();
		cart.listOfProduct(input);
		List<String> missingProducts = cart.listOfProduct(input);
		Assert.assertTrue(missingProducts.isEmpty(), "Products not found in cart: " + missingProducts);

		PaymentPage payment = cart.goToPaymentPage();
		payment.paymentForm(input);

		ConfirmationMessage confirm = payment.goToConfirmationPage();
		String message = confirm.getMessage();
		Assert.assertTrue(input.getConfirmationMessage().trim().equalsIgnoreCase(message.trim()));
	}

	@DataProvider
	public Object[][] sendData() throws IOException {
		List<TestData> data = getJsonData(
				System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator
						+ "resources" + File.separator + "testdata" + File.separator + "InputData.json");

		Object[][] result = new Object[data.size()][1];

		for (int i = 0; i < data.size(); i++) {
			result[i][0] = data.get(i);
		}

		return result;
	}
}