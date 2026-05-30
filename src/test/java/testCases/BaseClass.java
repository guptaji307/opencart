package testCases;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
public WebDriver driver;

public Logger logger;
public Properties p;
	
	@BeforeClass
	@Parameters({"os","browsername"})
	public void setup(String os, String br) throws IOException
	{
		logger = LogManager.getLogger(this.getClass());
		
		//loading properties file
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p = new Properties();
		p.load(file);
		
		
		switch(br.toLowerCase())
		{
		case "chrome" : driver = new ChromeDriver(); break;
		case "edge" : driver = new EdgeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		default : System.out.println("Invalid browser.."); return;
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appurl"));
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
	}
	
	@AfterClass
	public void teardown()
	{
		driver.close();
	}
	
	public String randomstring()
	{
		String rndstring = RandomStringUtils.randomAlphabetic(5);
		return rndstring;
	}
	
	public String randomnumeric()
	{
		String rndnum = RandomStringUtils.randomNumeric(5);
		return rndnum;
	}
	
	public String alphaNum()
	{
		String alnum = RandomStringUtils.randomNumeric(5);
		String rndstring = RandomStringUtils.randomAlphabetic(5);
		return (alnum+ "@" +rndstring);
	}

}
