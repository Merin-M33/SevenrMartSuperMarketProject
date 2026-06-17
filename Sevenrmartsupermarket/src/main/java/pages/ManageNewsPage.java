package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {

	 protected WebDriver driver;
		
	 @FindBy(xpath="(//a[contains(@href,'list-news') and contains(@class,' nav-link')])") WebElement newsmoreinfo;
	 @FindBy(xpath="//a[contains(@class,'btn btn-rounded btn-danger')]") WebElement newbutton;
	 @FindBy(xpath="//textarea[@id='news']") WebElement newsfield;
	 @FindBy(xpath="//button[@type='submit' and text()='Save']") WebElement savebutton;
	 @FindBy(xpath="//div[contains(@class,'alert-dismissible')]") WebElement alertsuccess;
	  
	 public ManageNewsPage(WebDriver driver) {
	  this.driver=driver;
	  PageFactory.initElements(driver, this);
	 }
	 public void clickManageNewsMoreInfo() {
	  newsmoreinfo.click();
	 }
	 public void clickNewButton() {
	  newbutton.click();
	 }
	 public void newsFieldText(String text) {
	  newsfield.sendKeys(text);
	 }
	 public void clickSaveButton() {
	  savebutton.click();
	 }
	 public boolean isAlertDisplayed() {
	  return alertsuccess.isDisplayed();
	 }
		
	
}
