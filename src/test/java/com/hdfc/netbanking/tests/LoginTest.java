package com.hdfc.netbanking.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.hdfc.netbanking.base.BaseTest;
import com.hdfc.netbanking.base.DriverFactory;
import com.hdfc.netbanking.pages.LoginPage;
import com.hdfc.netbanking.utils.ConfigReader;


public class LoginTest extends BaseTest{

	//@Test(retryAnalyzer = com.hdfc.netbanking.listeners.RetryAnalyzer.class)
	@Test
	public void verifyApplicationLaunch() {
		
		LoginPage loginPage=new LoginPage(DriverFactory.getDriver());
		loginPage.loginWithCustomerId(ConfigReader.getProperty("customerId"));
		loginPage.waitForAuthPage();

		Assert.assertTrue(
		    DriverFactory.getDriver().getCurrentUrl().contains("auth")
		);

	}
}
