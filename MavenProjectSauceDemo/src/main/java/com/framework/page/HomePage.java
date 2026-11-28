package com.framework.page;

import org.openqa.selenium.By;

public class HomePage extends BasePage {

	By lnkLogin = By.id("customer_login_link");
	
	public void clickLogin()
	{
		driver.findElement(lnkLogin).click();
	}

	
	
}
