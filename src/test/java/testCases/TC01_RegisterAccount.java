package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.RegistrationPage;

public class TC01_RegisterAccount extends BaseClass{
	
	
	@Test
	public void accountregistration()
	{
		try {
		logger.info("Test Case Starting");
		HomePage hp = new HomePage(driver);
		hp.clickmyacc();
		hp.clickreg();
		
		RegistrationPage rg = new RegistrationPage(driver);
		
		String s = alphaNum();
		rg.firstname(randomstring().toUpperCase());
		rg.lastname(randomstring().toUpperCase());
		rg.enteremail(randomstring() +"@gmail.com");
		rg.entertel(randomnumeric());
		rg.enterpwd(s);
		rg.pwdcon(s);
		rg.clickchk();
		rg.clicksubmit();
		logger.info("Test Case End");
		}
		catch(Exception e) {
			Assert.fail();
			logger.error("Test Failed");
			
		}
		
						
	}
	
	

}

