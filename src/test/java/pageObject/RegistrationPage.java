package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebElement;

public class RegistrationPage extends BasePage {
	
	public RegistrationPage(WebDriver driver) {
		
		super(driver);
	}
	
@FindBy(xpath="//input[@id=\"input-firstname\"]")
WebElement FName;

@FindBy(xpath="//input[@id=\"input-lastname\"]")
WebElement LName;

@FindBy(xpath="//input[@id=\"input-email\"]")
WebElement email;	

@FindBy(xpath="//html[1]/body[1]/div[2]/div[1]/div[1]/form[1]/fieldset[1]/div[5]/div[1]/input[1]")
WebElement tel;

@FindBy(xpath="//input[@id=\"input-password\"]")
WebElement pwd;

@FindBy(xpath="//input[@id='input-confirm']")
WebElement conpwd;

@FindBy(xpath="//input[@name='agree']")
WebElement checkbox;

@FindBy(xpath="//input[@value='Continue']")
WebElement con;


public void firstname(String firstn)
{
	FName.sendKeys(firstn);
}

public void lastname(String lastn)
{
	LName.sendKeys(lastn);
}

public void enteremail(String emailid)
{
	email.sendKeys(emailid);
}

public void entertel(String telno)
{
	tel.sendKeys(telno);
}

public void enterpwd(String password)
{
	pwd.sendKeys(password);
}

public void pwdcon(String pwd)
{
	conpwd.sendKeys(pwd);
}

public void clickchk()
{
	checkbox.click();
}

public void clicksubmit()
{
	con.click();
}


}
