package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.Loginpage;
import pages.Logoutpage;
import utilities.ExcelUtility;

public class Logouttest extends Base {
	@Test
	public void verifySuccessfullLogout() throws IOException {
		
		String username = ExcelUtility.getStringData(1,0, "loginpage");
		String password = ExcelUtility.getStringData(1,1,"loginpage");
		
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterUserName(username);
		loginpage.enterPassword(password);
		loginpage.clickOnLoginButton();
		
	
		
		Logoutpage logoutpage=new Logoutpage(driver);
		logoutpage.clickMenuButton();
		logoutpage.clickOnLogoutButton();
		boolean signin=logoutpage.isSignInButtonDisplayed();
		Assert.assertTrue(signin);
	}

}
