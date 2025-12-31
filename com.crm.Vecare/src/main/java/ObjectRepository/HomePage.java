package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.Vecare.genericLibrary.SeleniumUtility;

public class HomePage {
	//decleration
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement adminIcon;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signoutlink;
	
	@FindBy(linkText = "Organizations")
	private WebElement OrgElement;
	
	@FindBy(linkText = "Contacts")
	private WebElement ContactElement;
	
	@FindBy(linkText = "Opportunities")
	private WebElement OpportunityElement;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getAdminIcon() {
		return adminIcon;
	}

	public WebElement getSignoutlink() {
		return signoutlink;
	}
	
	public WebElement getOrgElement() {
		return OrgElement;
	}
	public WebElement getContactElement() {
		return ContactElement;
	}
	public WebElement getOpportunityElement() {
		return OpportunityElement;
	}
	
	//bussines login
	public void logout(WebDriver driver) {
		HomePage hp = new HomePage(driver);
		WebElement address = hp.getAdminIcon();
		SeleniumUtility sutil = new SeleniumUtility();
		sutil.mouseHover(driver, address);
		hp.getSignoutlink().click();
	}
	
}
