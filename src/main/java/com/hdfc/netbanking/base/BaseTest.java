package com.hdfc.netbanking.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.hdfc.netbanking.utils.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseTest {
	protected static Logger log = LogManager.getLogger(BaseTest.class);

	@BeforeMethod
	public void setup() {
	    log.info("Initializing WebDriver");
		DriverFactory.initDriver();
	    log.info("Launching application");

		DriverFactory.getDriver().manage().window().maximize();
		DriverFactory.getDriver().get(ConfigReader.getProperty("baseUrl"));
		
	}
	
	@AfterMethod
	public void tearDown() {
	    log.info("Closing browser");
		DriverFactory.quitDriver();
	}
}
