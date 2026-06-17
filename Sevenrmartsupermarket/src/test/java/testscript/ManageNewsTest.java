package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.Loginpage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsTest extends Base{
	
	@Test
	 public void manageNewsTest() throws IOException {
	  
	  Loginpage loginpage = new Loginpage(driver);
	  String username = ExcelUtility.getStringData(1,0,"loginpage");
	  String password = ExcelUtility.getStringData(1,1,"loginpage");

	  loginpage.enterUserName(username);
	  loginpage.enterPassword(password);
	  loginpage.clickOnLoginButton();
	  
	  ManageNewsPage managenews = new ManageNewsPage(driver);
	  managenews.clickManageNewsMoreInfo();
	  managenews.clickNewButton();
	  managenews.newsFieldText("India won the WorldCup");
	  managenews.clickSaveButton();
	  boolean alertview=managenews.isAlertDisplayed();
	  Assert.assertTrue(alertview);
	 }

}
