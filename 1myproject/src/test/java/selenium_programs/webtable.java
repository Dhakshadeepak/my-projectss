package selenium_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.sun.tools.javac.util.List;

public class webtable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\user\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/user/Desktop/webtable.html");
		
		java.util.List<WebElement>allRows= driver.findElements(By.xpath("//tr"));
		int totalRows=allRows.size();
		System.out.println("Total number of rows present in the table is"+totalRows);//rows path
		
		
		
		java.util.List<WebElement>allcolumns=driver.findElements(By.xpath("//th"));
		int totalcolumns=allcolumns.size();
		System.out.println("Total number of coloumns present in the table is"+  totalcolumns);//columns path
		
		
		java.util.List<WebElement>allcells= driver.findElements(By.xpath("//th|//td"));
		int totalcells=allcells.size();
		System.out.println("Total number of cells present in the table is"+  totalcells);//cells path
		
		int sum=0;
		int countnumbervalue=0;
		for(WebElement cell:allcells)
		{
		String cellvalue=cell.getText();
		try
		{
			int number= Integer.parseInt(cellvalue);
			System.out.println(""+number);
			countnumbervalue++;
			sum=sum+number;
		}
		catch(Exception e)
		{
		}
		}
		System.out.println("Total count of numeric value is"+countnumbervalue);
		System.out.println("Total sum of all numeric value is"+sum);
		
	}

}
