package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.CommonActions;
import pojo.TestData;

public class RegisterPage extends CommonActions {

	public RegisterPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(css = "input[id='firstName']")
	WebElement firstName;

	@FindBy(css = "input[id='lastName']")
	WebElement lastName;

	@FindBy(css = "input[id='userEmail']")
	WebElement userEmail;

	@FindBy(css = "input[id='userMobile']")
	WebElement userMobile;

	@FindBy(css = "select[class*='custom-select']")
	WebElement Occupation;

	@FindBy(css = "input[value='Male']")
	WebElement gender;

	@FindBy(css = "input[id='userPassword']")
	WebElement userPassword;

	@FindBy(css = "input[id='confirmPassword']")
	WebElement confirmPassword;

	@FindBy(css = "input[class='ng-untouched ng-pristine ng-invalid']")
	WebElement eighteenPlus;

	@FindBy(css = "input[id='login']")
	WebElement register;

	By alreadyExist = By.xpath("//div[contains(@class, 'toast-message')]");

	public void goToWebsite() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/register");
	}

	public void registerationDetails(TestData input) throws InterruptedException {
		goToWebsite();

		firstName.sendKeys(input.getFirstName());
		lastName.sendKeys(input.getLastName());
		userEmail.sendKeys(input.getEmail());
		userMobile.sendKeys(input.getMobileNumber());
		Occupation.click();
		gender.click();
		userPassword.sendKeys(input.getPassword());
		confirmPassword.sendKeys(input.getConfirmPassword());
		eighteenPlus.click();
		register.click();
		
		if (isVisible(alreadyExist)) {
			driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		}
	}
	
	public LoginPage goToLoginPage() {
		LoginPage login = new LoginPage(driver);
		return login;
	}
}