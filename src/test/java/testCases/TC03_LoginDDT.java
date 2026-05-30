package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyaccPage;
import utilities.DataProviders;

public class TC03_LoginDDT extends BaseClass {
	
	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class)
	public void loginDDT(String email, String pwd, String exp)
	{
		logger.info("Test Case Started");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickmyacc();
		hp.clicklogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.emailent(email);
		lp.password(pwd);
		lp.loginbutton();
		
		MyaccPage mp = new MyaccPage(driver);
		boolean verifypage=mp.headmyacc();
		Assert.assertEquals(verifypage, true, "Login Faild");
		System.out.println("Test Case Passed");
		
		if(exp.equalsIgnoreCase("valid"))
		{
			if(verifypage==true)
			{
				mp.logout();
				Assert.assertTrue(true);
			}
			else {
				Assert.assertTrue(false);
			}
			
		if(exp.equalsIgnoreCase("invalid"))
		{
			if(verifypage==true)
			{
				mp.logout();
				Assert.assertTrue(false);
			}
			else {
				Assert.assertTrue(true);
			}
		}
		}
		
		}catch(Exception e){
			Assert.fail();
		}
		

		logger.info("Test Case Completed");
		
	}

}
