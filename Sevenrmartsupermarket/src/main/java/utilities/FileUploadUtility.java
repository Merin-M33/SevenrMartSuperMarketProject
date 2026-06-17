package utilities;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebElement;

public class FileUploadUtility {
	
public void fileUploadUsingSendKeys(WebElement element, String filepath) {
		
		element.sendKeys(filepath);
		
		
	}
	
	public void fileUploadUsingRobotClass() throws AWTException {
		
		StringSelection s=new StringSelection("C:\\Users\\Merin\\Downloads\\Not_0042026_0202026.pdf"); //Store file path, StringSelection stores the file path as text.
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s, null); //Copies the file path into system clipboard.Same as Ctrl+C.
		Robot r=new Robot(); //Robot class is used to perform keyboad actions.
		r.delay(2500);
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}

}
