package selenium_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class tabenter_keys {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\user\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("http://demo.medlablive.in");
		driver.manage().window().maximize();
		driver.findElement(By.id("user_name")).sendKeys("maneesha");
		WebElement elementuser=driver.findElement(By.id("user_name"));
		elementuser.sendKeys(Keys.TAB);
		driver.findElement(By.id("password")).sendKeys("manu@123");
		WebElement elementpassword=driver.findElement(By.id("password"));
		elementpassword.sendKeys(Keys.TAB);
		WebElement elementclick=driver.findElement(By.name("Login"));
		elementclick.sendKeys(Keys.ENTER);
	}

}
