package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	public WebDriver ldriver;
	public Login(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}

@FindBy(xpath="//input[@id='user_name']") @CacheLookup private WebElement username;
@FindBy(xpath="//input[@id='username_password']") @CacheLookup private WebElement password;
@FindBy(xpath="//input[@id='bigbutton']") @CacheLookup private WebElement login;
public void Name(String Name) {
	username.sendKeys(Name);
}
public void Key(String Key) {
	password.sendKeys(Key);
}
public void Log() {
	login.click();
}

}
