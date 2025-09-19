package selenium_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class desktop_action {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\user\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		Actions action=new Actions(driver);
WebElement fullname=driver.findElement(By.id("userName"));
fullname.sendKeys("maneesha");
WebElement email=driver.findElement(By.id("userEmail"));
email.sendKeys("manumanu@gmail.com");
WebElement currentaddress=driver.findElement(By.id("currentAddress"));
currentaddress.sendKeys("cheruvattoor,vazhakkad");
action.keyDown(Keys.CONTROL);
action.sendKeys("a");
action.keyUp(Keys.CONTROL);
action.build().perform();
action.keyDown(Keys.CONTROL);
action.sendKeys("c");
action.keyUp(Keys.CONTROL);
action.build().perform();
action.sendKeys(Keys.TAB);
action.build().perform();
action.keyDown(Keys.CONTROL);
action.sendKeys("v");
action.keyUp(Keys.CONTROL);
action.build().perform();
WebElement permenentaddress=driver.findElement(By.id(("permanentAddress")));
assertEquals(currentaddress.getAttribute("value"),permenentaddress.getAttribute("value"));
}

private static void assertEquals(String attribute, String attribute2) {

				// TODO Auto-generated method stub
	}

		
	}


