package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.CommonActions;

public class ConfirmationMessage extends CommonActions {

	public ConfirmationMessage(WebDriver driver) {
		super(driver);
	}
	@FindBy(css = "h1")
	WebElement message;
	
	By messageBy = By.cssSelector("h1");
	
	public String getMessage() {
		waitForAllElement(messageBy);
		String messageConfirmation = message.getText();
		return messageConfirmation;
	}
}
