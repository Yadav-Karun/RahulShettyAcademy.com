package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.CommonActions;
import pojo.TestData;

public class LoginPage extends CommonActions {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(css = "input[id='userEmail']")
	WebElement userEmail;

	@FindBy(css = "input[id='userPassword']")
	WebElement userPassword;

	@FindBy(css = "input[id='login']")
	WebElement login;

	By wrongPassword = By
			.xpath("//div[@aria-label='Incorrect email or password.']/ancestor::div[@id='toast-container']");

	@FindBy(css = "a[class='forgot-password-link']")
	WebElement forgotPassword;

	@FindBy(css = "input[type='email']")
	WebElement email;

	@FindBy(css = "input[id='confirmPassword']")
	WebElement confirmPassword;

	@FindBy(css = "button[type='submit']")
	WebElement save;

	@FindBy(css = "a[href='#/auth/login']")
	WebElement goToLoginPage;

	public void loginDetails(TestData input) {
		userEmail.sendKeys(input.getEmail());
		userPassword.sendKeys(input.getPassword());
		login.click();
		if (isVisible(wrongPassword)) {
			forgotPassword.click();
			email.sendKeys(input.getEmail());
			userPassword.sendKeys(input.getPassword());
			confirmPassword.sendKeys(input.getConfirmPassword());
			save.click();
			goToLoginPage.click();
			
			// Retry login with new password
			userEmail.clear();
			userPassword.clear();
			userEmail.sendKeys(input.getEmail());
			userPassword.sendKeys(input.getConfirmPassword());
			login.click();
		}
	}
	
	public CatalogPage goToCatalogPage() {
		CatalogPage Catalog = new CatalogPage(driver);
		return Catalog;
	}
}
