package com.framework.page;

import org.openqa.selenium.By;

public class LoginPage extends BasePage{

	By txtemail = By.id("customer_email_wrong");
	By txtpwd = By.id("customer_password");
	By btnSignin = By.xpath("//input[@value='Sign In']");
	
	public void loginAs(String email, String pwd)
	{
		driver.findElement(txtemail).sendKeys(email);
		driver.findElement(txtpwd).sendKeys(pwd);
		driver.findElement(btnSignin).click();
	}

	public boolean isLoginPageDisplayed()
	{
		return driver.findElement(txtemail).isDisplayed() &&
				driver.findElement(txtpwd).isDisplayed() &&
				driver.findElement(btnSignin).isDisplayed();

	}

	
}
