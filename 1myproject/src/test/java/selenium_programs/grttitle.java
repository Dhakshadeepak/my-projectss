package selenium_programs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class grttitle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
System.setProperty("webdriver.chrome.driver","C:\\Users\\user\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
WebDriver driver=new ChromeDriver();
driver.get("https://demo.guru99.com/V3/index.php");
String title=driver.getTitle();
System.out.println("the title of the page is" +title); 
String currenturl=driver.getCurrentUrl();
System.out.println("the currenturl of the page is"  +currenturl);
String pagesource=driver.getPageSource();
System.out.println("the current page source is  "+pagesource);
Thread.sleep(3000);
driver.close();


	}

}
