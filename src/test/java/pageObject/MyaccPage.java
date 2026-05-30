package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyaccPage extends BasePage{

	public MyaccPage(WebDriver driver)
	{
		super(driver);
	}
	
@FindBy(xpath="//h2[normalize-space()='My Account']")
WebElement myaccpage;

@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
WebElement logoutbtn;


public boolean headmyacc()
{
	return myaccpage.isDisplayed();
}

public void logout()
{
	logoutbtn.click();
}
}
