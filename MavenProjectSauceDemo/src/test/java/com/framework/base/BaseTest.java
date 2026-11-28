package com.framework.base;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;

import com.framework.config.ConfigReader;
import com.framework.driver.DriverManager;
import com.framework.page.BasePage;

public class BaseTest extends BasePage{
	
	protected String url;
	protected WebDriver driver;


	@BeforeClass
	public void setUp(@Optional("") String browser)
	{
		url = ConfigReader.getProperty("baseurl");
		driver = DriverManager.initiateDriver(browser);
		DriverManager.setDriver(driver);
		driver.get(url);
	}

	@AfterClass
	public void testDown()
	{
		driver.quit();
	}

}
