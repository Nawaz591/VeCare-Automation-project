package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {
	//Declaration
	
	@FindBy(xpath = "//img[@alt='Create Organization...']")
	private WebElement plusIcon;
	
	@FindBy(name = "accountname")
	private WebElement orgname;
	
	@FindBy(name = "industry")
	private WebElement industrydrop;
	
	@FindBy(id = "phone")
	private WebElement phoneno;
	
	@FindBy(id = "email1")
	private WebElement email;
	
	@FindBy(name = "bill_street")
	private WebElement billaddress;
	
	@FindBy(name = "ship_street")
	private WebElement shipaddress;
	
	@FindBy(id = "bill_city")
	private WebElement billcity;
	
	@FindBy(id = "ship_city")
	private WebElement shipcity;
	
	@FindBy(id = "bill_state")
	private WebElement bilstate;
	
	@FindBy(id = "ship_state")
	private WebElement shipstate;
	
	@FindBy(id = "bill_country")
	private WebElement billcountry;
	
	@FindBy(id = "ship_country")
	private WebElement shipcountry;
	
	@FindBy(name = "description")
	private WebElement description;
	
	@FindBy(xpath = " //input[@value='  Save  ']")
	private WebElement save;
	
	@FindBy(xpath = " //input[@value='Cancel  ']")
	private WebElement cancel;
	
	
	//intilazation								
	
	
	public OrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	//Utilization
	

	public WebElement getPlusIcon() {
		return plusIcon;
	}


	public WebElement getOrgname() {
		return orgname;
	}


	public WebElement getIndustrydrop() {
		return industrydrop;
	}


	public WebElement getPhoneno() {
		return phoneno;
	}


	public WebElement getEmail() {
		return email;
	}


	public WebElement getBilladdress() {
		return billaddress;
	}


	public WebElement getShipaddress() {
		return shipaddress;
	}


	public WebElement getBillcity() {
		return billcity;
	}


	public WebElement getShipcity() {
		return shipcity;
	}


	public WebElement getBilstate() {
		return bilstate;
	}


	public WebElement getShipstate() {
		return shipstate;
	}


	public WebElement getBillcountry() {
		return billcountry;
	}


	public WebElement getShipcountry() {
		return shipcountry;
	}


	public WebElement getDescription() {
		return description;
	}


	public WebElement getSave() {
		return save;
	}


	public WebElement getCancel() {
		return cancel;
	}
	
}
