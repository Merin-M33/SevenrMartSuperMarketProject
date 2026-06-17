package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	
public void dropDownVisibleText(WebElement element, String text) {
		
		Select select=new Select(element);
		select.selectByVisibleText(text);
		
	}
	
	public void dropDownValue(WebElement element, String value) {
		
		Select select=new Select(element);
		select.selectByValue(value);
		
		
	}

	public void dropDownIndex(WebElement element, int index) {
		
		Select select=new Select(element);
		select.selectByIndex(index);
		 
	}
	
	public void rightClick(WebDriver driver, WebElement element) {
		
		Actions action=new Actions(driver);
		action.contextClick(element).perform();
	}
	
	public void dragAndDrop(WebDriver driver,WebElement source, WebElement target) {
		
		Actions action=new Actions(driver);
        action.dragAndDrop(source, target).perform();
	}
	
	public void scrollUsingJavaScript(WebDriver driver) {
//		driver.navigate().to("https://the-internet.herokuapp.com/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("window.scrollBy(0,150)","");
				// js.executeScript("window.scrollBy(0,-100)", "");
				// js.executeScript("window.scrollBy(0,document.body.scrollHeight)", "");
	}
	
	
	public void sendKeysUsingJavaScriptExecuter(WebDriver driver) {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement inputfield=driver.findElement(By.xpath("//input[@id='single-input-field']"));
//		inputfield.sendKeys("Selenium");
		
//		js.executeScript("arguments[0].value='value';", webelement name);
		js.executeScript("arguments[0].value='Selenium';", inputfield);

		}
	
	public void clickUsingJavaScriptExecuter(WebDriver driver) {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement buttonshowmsg=driver.findElement(By.xpath("//button[@id='button-one']"));
//		buttonshowmsg.click();
		
//		js.executeScript("arguments[0].click();", webelement name);
		js.executeScript("arguments[0].click();", buttonshowmsg);
	}

	public void clickUsingJavaScriptExecuter(WebDriver driver, WebElement logoutbutton) {
		// TODO Auto-generated method stub
		
	}
	

}
