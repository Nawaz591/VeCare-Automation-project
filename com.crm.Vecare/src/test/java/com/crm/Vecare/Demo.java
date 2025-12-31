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

@Listeners(ListenerImplementation.class)
public class Demo extends BaseClass {
	@Test
	public void start() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.getOrgElement().click();
		
		FileUtility fis = new FileUtility();
		OrganizationPage op = new OrganizationPage(driver);
		op.getPlusIcon().click();
		String name = fis.readdatafromExcelfile("TestingData", 1, 1);
		op.getOrgname().sendKeys(name);
				
	}
}
