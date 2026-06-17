package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.Loginpage;
import utilities.ExcelUtility;

public class Logintest extends Base {
	@Test
	public void userIsAbleToLoginWithValidUsernameandPassword() throws IOException  {
		
//		String username="admin";
//		String password="admin";
		
		String username = ExcelUtility.getStringData(0,1,"loginpage");
		String password = ExcelUtility.getStringData(1,1,"loginpage");
		
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterUserName(username);
		loginpage.enterPassword(password);
		loginpage.clickOnLoginButton();
		boolean homepage=loginpage.isDashboardDisplayed();
		Assert.assertTrue(homepage);
			
	}
	
	@Test
	public void loginWithValidUsernameandInvalidPassword() throws IOException {
		
//		String username="admin";
//		String password="admin123";
		
		String username = ExcelUtility.getStringData(2,0,"loginpage");
		String password = ExcelUtility.getStringData(2,1,"loginpage");
		
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterUserName(username);
		loginpage.enterPassword(password);
		loginpage.clickOnLoginButton();
		boolean alertmessage=loginpage.isAlertDisplayed();
		Assert.assertTrue(alertmessage);
	}
	
	@Test
	public void loginWithInvalidUsernameandValidPassword() throws IOException {
		
//		String username="admin#merin";
//		String password="admin";
		
		String username = ExcelUtility.getStringData(3,0,"loginpage");
		String password = ExcelUtility.getStringData(3,1,"loginpage");
		
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterUserName(username);
		loginpage.enterPassword(password);
		loginpage.clickOnLoginButton();
		boolean alertmessage=loginpage.isAlertDisplayed();
		Assert.assertTrue(alertmessage);
		
	}
	
	@Test
	public void loginWithInValidUsernameandInvalidPassword() throws IOException {
		
//		String username="admin#merin";
//		String password="admin123";
		
		String username = ExcelUtility.getStringData(4,0,"loginpage");
		String password = ExcelUtility.getStringData(4,1,"loginpage");
		
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterUserName(username);
		loginpage.enterPassword(password);
		loginpage.clickOnLoginButton();
		boolean alertmessage=loginpage.isAlertDisplayed();
		Assert.assertTrue(alertmessage);
	}


}
