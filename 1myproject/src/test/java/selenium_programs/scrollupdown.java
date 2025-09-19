package selenium_programs;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class scrollupdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\user\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		JavascriptExecutor javaObject=(JavascriptExecutor)driver;
		javaObject.executeScript("window.scrollBy(0,9000)");
		Thread.sleep(3000);
		javaObject.executeScript("window.scrollBy(0,-9000)");
		Thread.sleep(3000);
		driver .close();	
	}

}
