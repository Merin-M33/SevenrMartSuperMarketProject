package testscript;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import utilities.WaitUtility;

public class Base {

		
		public WebDriver driver;
		
	    @BeforeMethod
	    
		public void browserinitialisation() throws Exception {
	    	
		    
	    
	    	driver=new EdgeDriver();
//	    	To launch browser 
	    	
			driver.get("https://groceryapp.uniqassosiates.com/admin/login");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(WaitUtility.IMPLICITWAIT));
			
			driver.manage().window().maximize();
			
				
		}
		
//	    @AfterMethod
		public void browserquitandclose() {
			driver.quit(); //closes all the browser windows or tabs.
//			driver.close();//closes only the current browser windows or tabs.
		}

		
	}




