package selenium_programs;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class multiplewindow_handle {

	private static Object childWindow;

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\user\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/.");
		driver.manage().window().maximize();
		String parentWindowHandle = driver.getWindowHandle();
		System.out.println("Parent window's handle -> " + parentWindowHandle);
		WebElement clickElement = driver.findElement(By.xpath("//a[text()='Open a popup window']"));
		clickElement.click();
		Set<String> windowHandles = driver.getWindowHandles();
		Iterator<String> iterator = windowHandles.iterator();
		while (iterator.hasNext())
		{
			String childWindow = iterator.next();
		if (!parentWindowHandle.equals(childWindow));
		{
		driver.switchTo().window (childWindow);
		System.out.println("Child window title: " + driver.getTitle());
		driver.close();
	}
	}

		driver.switchTo().window(parentWindowHandle);
	}
	}