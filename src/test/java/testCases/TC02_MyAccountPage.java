package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyaccPage;

public class TC02_MyAccountPage extends BaseClass {
	
	@Test
	public void verifyheadmyacc()
	{
		logger.info("Test case started");
		
		try {
		HomePage hp = new HomePage(driver);
		hp.clickmyacc();
		hp.clicklogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.emailent(p.getProperty("email"));
		lp.password(p.getProperty("password"));
		lp.loginbutton();
		
		MyaccPage mp = new MyaccPage(driver);
		boolean verifypage=mp.headmyacc();
		Assert.assertEquals(verifypage, true, "Login Faild");
		System.out.println("Test Case Passed");
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("test case finished");
		
	}
	

}
