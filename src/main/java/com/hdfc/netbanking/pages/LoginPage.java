package com.hdfc.netbanking.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import com.hdfc.netbanking.utils.WaitUtils;
import org.openqa.selenium.support.FindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class LoginPage {
	
	WebDriver driver;
	WaitUtils waitUtils;

	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		 this.waitUtils = new WaitUtils(driver);
		PageFactory.initElements(driver, this);
	}
	private static Logger log = LogManager.getLogger(LoginPage.class);


	public void switchToLoginFrame() {
	    log.info("Switching to login frame");
		driver.switchTo().frame("login_page");
	}
	
	@FindBy(name="fldLoginUserId")
	private WebElement customerIdTxt;
	
	@FindBy(linkText="CONTINUE")
	private WebElement continueBtn;
	
	
	public void enterCustomerId(String customerId) {
	    log.info("Entering Customer ID");
		customerIdTxt.sendKeys(customerId);
	}
	
	public void clickContinue() {
	    log.info("Clicking Continue button");
		continueBtn.click();
	}
	
	public void waitForAuthPage() {
	    waitUtils.waitForUrlContains("auth");
	}

	
	
	public void loginWithCustomerId(String customerId) {
	    log.info("Starting login flow with Customer ID");
		switchToLoginFrame();
		enterCustomerId(customerId);
	    clickContinue();
	}
}
