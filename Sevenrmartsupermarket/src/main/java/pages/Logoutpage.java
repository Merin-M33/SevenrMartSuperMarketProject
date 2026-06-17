package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

public class Logoutpage {
	
//	@FindBy(xpath="//a[@class='nav-link'and @data-toggle='dropdown']")WebElement menubutton; OR
	@FindBy(xpath="//li[@class='nav-item dropdown']")WebElement admindropdown; //also can use //li[contains(@class, 'nav-item dropdown')]
	
	@FindBy(xpath="//a[@class='dropdown-item' and @href='https://groceryapp.uniqassosiates.com/admin/logout']")WebElement logoutbutton;
	@FindBy(xpath="//button[text()='Sign In']")WebElement signinbutton;

	
	private WebDriver driver;

	public Logoutpage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}

	public void clickMenuButton() {
		// TODO Auto-generated method stub
		
//		menubutton.click(); OR
		admindropdown.click();
		
	}

	public void clickOnLogoutButton() {
		// TODO Auto-generated method stub
		logoutbutton.click();
		
//		When normal click not works:
//		PageUtility pageutility= new PageUtility();
		//pageutility.clickmethod(driver,logoutbutton);
		
//		When clickmethod not works, use javascript:
		PageUtility pageutility= new PageUtility();
		pageutility.clickUsingJavaScriptExecuter(driver,logoutbutton);
		
	}
	
	public boolean isSignInButtonDisplayed() {
		return signinbutton.isDisplayed();
		
	}
	
}

