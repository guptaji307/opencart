package pageObject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {
	
	public HomePage(WebDriver driver) {
		
		super(driver);
		//PageFactory.initElements(driver, this);
	}
	
@FindBy(xpath="//span[contains(text(),'My Account')]")
WebElement myaccount;

@FindBy(xpath="//a[text()=\"Register\"]")
WebElement register;

@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")
WebElement login;


public void clickmyacc()
{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(myaccount));
	myaccount.click();
}

public void clickreg()
{
	register.click();
}

public void clicklogin()
{
	login.click();
}

}
