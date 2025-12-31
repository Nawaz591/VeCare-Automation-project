package com.crm.Vecare.genericLibrary;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import ObjectRepository.HomePage;
import ObjectRepository.LoginPage;

public class BaseClass {
	public static WebDriver driver;
	FileUtility f= new FileUtility();
	SeleniumUtility sutil = new SeleniumUtility();
	@BeforeSuite
	public void databaseConnection() {
		Reporter.log("database Connected successfully", true);
	}
	
	@BeforeTest
	public void launchBrowser() throws IOException {
		driver=new ChromeDriver();
		sutil.maximizeBrowser(driver);
		sutil.implicitywait(driver);
		
		String URL = f.readDataFromProperty("url");
		sutil.NavToApp(driver, URL);
		Reporter.log("Browser lanuched and nav to VeCare",true);
	}
	@BeforeMethod
	public void loginToVECare() throws IOException {
		String un = f.readDataFromProperty("username");
		String pw = f.readDataFromProperty("password");
		LoginPage lp = new LoginPage(driver);
		lp.loginToVecare(driver, un, pw);
	}
	
	@AfterMethod
	public void logoutFromVeCare() {
		HomePage hp = new HomePage(driver);
		hp.logout(driver);
		Reporter.log("Logout Successfull",true);
		
		
	}
	@AfterTest
	public void closebrowser() {
		sutil.QuitBrowser(driver);
	}
	@AfterSuite
	public void disconnectToDatabase() {
		Reporter.log("database disconnected successfully",true);
	}
}
