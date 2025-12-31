package com.crm.Vecare.genericLibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class SeleniumUtility {
	public void maximizeBrowser(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void implicitywait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void NavToApp(WebDriver driver, String address) {
		driver.get(address);
	}
	
	public void QuitBrowser(WebDriver driver) {
		driver.quit();
	}
	
	public void mouseHover(WebDriver driver, WebElement address) {
		Actions a = new Actions(driver);
		a.moveToElement(address).perform();
		
	}
}
