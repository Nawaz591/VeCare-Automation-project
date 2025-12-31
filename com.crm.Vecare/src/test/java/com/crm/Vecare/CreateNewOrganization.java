package com.crm.Vecare;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.crm.Vecare.genericLibrary.BaseClass;
import com.crm.Vecare.genericLibrary.FileUtility;
import com.crm.Vecare.genericLibrary.ListenerImplementation;

import ObjectRepository.HomePage;
import ObjectRepository.OrganizationPage;
@Listeners (ListenerImplementation.class)
public class CreateNewOrganization extends BaseClass {
	@Test
	public void addorgnization() throws EncryptedDocumentException, IOException, InterruptedException {
		HomePage hp = new HomePage(driver);
		hp.getOrgElement().click();
		
		FileUtility fis = new FileUtility();
		OrganizationPage op = new OrganizationPage(driver);
		op.getPlusIcon().click();
		
		String name=fis.readdatafromExcelfile("TestingData", 1, 1);
		op.getOrgname().sendKeys(name);
	
		String phone = fis.readdatafromExcelfile("TestingData", 1, 2);
		op.getPhoneno().sendKeys(phone);
		
		String email = fis.readdatafromExcelfile("TestingData", 1, 3);
		op.getEmail().sendKeys(email);
		
		String industry = fis.readdatafromExcelfile("TestingData", 1, 11);
		op.getIndustrydrop().sendKeys(industry);
		
		String billadress = fis.readdatafromExcelfile("TestingData", 1, 4);
		op.getBilladdress().sendKeys(billadress);
		
		String shipaddress = fis.readdatafromExcelfile("TestingData", 1, 5);
		op.getShipaddress().sendKeys(shipaddress);
		
		String billcity = fis.readdatafromExcelfile("TestingData", 1, 7);
		op.getBillcity().sendKeys(billcity);
		
		String shipcity = fis.readdatafromExcelfile("TestingData", 1, 9);
		op.getShipcity().sendKeys(shipcity);
		
		String billstate = fis.readdatafromExcelfile("TestingData", 1, 6);
		op.getBilstate().sendKeys(billstate);
		
		String shipstate = fis.readdatafromExcelfile("TestingData", 1, 8);
		op.getShipstate().sendKeys(shipstate);
		
		String billingCountry = fis.readdatafromExcelfile("TestingData", 1, 12);
		op.getBillcountry().sendKeys(billingCountry);
		
		String shipcountry = fis.readdatafromExcelfile("TestingData", 1, 13);
		op.getShipcountry().sendKeys(shipcountry);
		
		String discrption = fis.readdatafromExcelfile("TestingData", 1, 10);
		op.getDescription().sendKeys(discrption);
		
		op.getSave().click();						
	}
	@Test
	public void addorgnization2() throws EncryptedDocumentException, IOException, InterruptedException {
		HomePage hp = new HomePage(driver);
		hp.getOrgElement().click();
			
		FileUtility fis = new FileUtility();
		OrganizationPage op2 = new OrganizationPage(driver);
		op2.getPlusIcon().click();
			
		String name=fis.readdatafromExcelfile("TestingData", 2, 1);
		op2.getOrgname().sendKeys(name);
		
		String phone = fis.readdatafromExcelfile("TestingData", 2, 2);
		op2.getPhoneno().sendKeys(phone);
			
		String email = fis.readdatafromExcelfile("TestingData", 2, 3);
		op2.getEmail().sendKeys(email);
			
		String industry = fis.readdatafromExcelfile("TestingData", 2, 11);
		op2.getIndustrydrop().sendKeys(industry);
			
		String billadress = fis.readdatafromExcelfile("TestingData", 2, 4);
		op2.getBilladdress().sendKeys(billadress);
		
		String shipaddress = fis.readdatafromExcelfile("TestingData", 2, 5);
		op2.getShipaddress().sendKeys(shipaddress);
			
		String billcity = fis.readdatafromExcelfile("TestingData", 2, 7);
		op2.getBillcity().sendKeys(billcity);
			
		String shipcity = fis.readdatafromExcelfile("TestingData", 2, 9);
		op2.getShipcity().sendKeys(shipcity);
			
		String billstate = fis.readdatafromExcelfile("TestingData", 2, 6);
		op2.getBilstate().sendKeys(billstate);
			
		String shipstate = fis.readdatafromExcelfile("TestingData", 2, 8);
		op2.getShipstate().sendKeys(shipstate);
			
		String billingCountry = fis.readdatafromExcelfile("TestingData", 2, 12);
		op2.getBillcountry().sendKeys(billingCountry);
			
		String shipcountry = fis.readdatafromExcelfile("TestingData", 2, 13);
		op2.getShipcountry().sendKeys(shipcountry);
			
		String discrption = fis.readdatafromExcelfile("TestingData", 2, 10);
		op2.getDescription().sendKeys(discrption);
			
		op2.getSave().click();				
			
	}
	@Test
	public void addorganization3() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.getOrgElement().click();
			
		FileUtility fis = new FileUtility();
		OrganizationPage op3 = new OrganizationPage(driver);
		op3.getPlusIcon().click();
			
		String name=fis.readdatafromExcelfile("TestingData", 3, 1);
		op3.getOrgname().sendKeys(name);
		
		String phone = fis.readdatafromExcelfile("TestingData", 3, 2);
		op3.getPhoneno().sendKeys(phone);
			
		String email = fis.readdatafromExcelfile("TestingData", 3, 3);
		op3.getEmail().sendKeys(email);
			
		String industry = fis.readdatafromExcelfile("TestingData", 3, 11);
		op3.getIndustrydrop().sendKeys(industry);
			
		String billadress = fis.readdatafromExcelfile("TestingData", 3, 4);
		op3.getBilladdress().sendKeys(billadress);
		
		String shipaddress = fis.readdatafromExcelfile("TestingData", 3, 5);
		op3.getShipaddress().sendKeys(shipaddress);
			
		String billcity = fis.readdatafromExcelfile("TestingData", 3, 7);
		op3.getBillcity().sendKeys(billcity);
			
		String shipcity = fis.readdatafromExcelfile("TestingData", 3, 9);
		op3.getShipcity().sendKeys(shipcity);
			
		String billstate = fis.readdatafromExcelfile("TestingData", 3, 6);
		op3.getBilstate().sendKeys(billstate);
			
		String shipstate = fis.readdatafromExcelfile("TestingData", 3, 8);
		op3.getShipstate().sendKeys(shipstate);
			
		String billingCountry = fis.readdatafromExcelfile("TestingData", 3, 12);
		op3.getBillcountry().sendKeys(billingCountry);
			
		String shipcountry = fis.readdatafromExcelfile("TestingData", 3, 13);
		op3.getShipcountry().sendKeys(shipcountry);
			
		String discrption = fis.readdatafromExcelfile("TestingData", 3, 10);
		op3.getDescription().sendKeys(discrption);
			
		op3.getSave().click();				
			
	}
	@Test
	public void addorganization4() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.getOrgElement().click();
			
		FileUtility fis = new FileUtility();
		OrganizationPage op4 = new OrganizationPage(driver);
		op4.getPlusIcon().click();
			
		String name=fis.readdatafromExcelfile("TestingData", 4, 1);
		op4.getOrgname().sendKeys(name);
		
		String phone = fis.readdatafromExcelfile("TestingData", 4, 2);
		op4.getPhoneno().sendKeys(phone);
			
		String email = fis.readdatafromExcelfile("TestingData", 4, 3);
		op4.getEmail().sendKeys(email);
			
		String industry = fis.readdatafromExcelfile("TestingData", 4, 11);
		op4.getIndustrydrop().sendKeys(industry);
			
		String billadress = fis.readdatafromExcelfile("TestingData", 4, 4);
		op4.getBilladdress().sendKeys(billadress);
		
		String shipaddress = fis.readdatafromExcelfile("TestingData", 4, 5);
		op4.getShipaddress().sendKeys(shipaddress);
			
		String billcity = fis.readdatafromExcelfile("TestingData", 4, 7);
		op4.getBillcity().sendKeys(billcity);
			
		String shipcity = fis.readdatafromExcelfile("TestingData", 4, 9);
		op4.getShipcity().sendKeys(shipcity);
			
		String billstate = fis.readdatafromExcelfile("TestingData", 4, 6);
		op4.getBilstate().sendKeys(billstate);
			
		String shipstate = fis.readdatafromExcelfile("TestingData", 4, 8);
		op4.getShipstate().sendKeys(shipstate);
			
		String billingCountry = fis.readdatafromExcelfile("TestingData", 4, 12);
		op4.getBillcountry().sendKeys(billingCountry);
			
		String shipcountry = fis.readdatafromExcelfile("TestingData", 4, 13);
		op4.getShipcountry().sendKeys(shipcountry);
			
		String discrption = fis.readdatafromExcelfile("TestingData", 4, 10);
		op4.getDescription().sendKeys(discrption);
			
		op4.getSave().click();				
			
	}

}
