package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
@FindBy(xpath = "//input[@id='input-email']")
WebElement inemail;
	
@FindBy(xpath ="//input[@id='input-password']")
WebElement inpwd;

@FindBy(xpath="//input[@value='Login']")
WebElement clicklogin;

public void emailent(String entemail)
{
	inemail.sendKeys(entemail);
}

public void password(String entpwd)
{
	inpwd.sendKeys(entpwd);
}
	
public void loginbutton()
{
	clicklogin.click();
}
	

}
