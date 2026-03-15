package com.hdfc.netbanking.base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.hdfc.netbanking.utils.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	private static ThreadLocal<WebDriver> driver=new ThreadLocal<>();
	
	public static void initDriver() {
		
		String browser=ConfigReader.getProperty("browser");
		
		if(browser.equalsIgnoreCase(browser)) {
		WebDriverManager.chromedriver().setup();
		driver.set(new ChromeDriver());
		}else {
			throw new RuntimeException("Browser not supported: " +browser);
		}
	}
	
	public static WebDriver getDriver()
	{
		return driver.get();
	}
	
	public static void quitDriver() {
		if(driver.get()!=null) {
			driver.get().quit();
			driver.remove();
		}
	}
}
