package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;
import utilities.WaitUtility;

public class Loginpage {
@FindBy(xpath="//input[@name='username']")WebElement usernamefield;
@FindBy(xpath="//input[@name='password']")WebElement passwordfield;
@FindBy(xpath="//button[@class='btn btn-dark btn-block']")WebElement loginbutton;
@FindBy(xpath="//p[text()='Dashboard']")WebElement dashboard;
@FindBy(xpath="//div[contains(@class,'alert alert-danger alert-dismissible')]")WebElement alert;

/*To check how page utility works:

@FindBy(xpath="")WebElement dropDown;*/


private WebDriver driver;
//WaitUtility wait=new WaitUtility(); use if needed

public Loginpage(WebDriver driver) {
	
	this.driver=driver;
	PageFactory.initElements(driver, this);
	
}



public void enterUserName(String username) {
	
	usernamefield.sendKeys(username);	
	
}

public void enterPassword(String password) {
	
	passwordfield.sendKeys(password);
	
}

public void clickOnLoginButton() {
	
	
//	wait.waitForElementToBeClickable(driver, loginbutton); use if needed
	
	loginbutton.click();
	
}

public boolean isDashboardDisplayed() {
	  
	return dashboard.isDisplayed();

}

public boolean isAlertDisplayed() {  //One method for all the same invalid alerts.
	
	return alert.isDisplayed();
	
}

/*To check how page utility works:

public void dropDown() {
	
	PageUtility pu=new PageUtility();
	pu.dropDownIndex(dropDown, 3);
}
*/

}
