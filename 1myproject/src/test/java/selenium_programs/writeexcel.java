package selenium_programs;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class writeexcel {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
String filepath="C:\\Users\\user\\Desktop\\writedata.xlsx";
XSSFWorkbook workbook= new XSSFWorkbook();
XSSFSheet sheet=workbook.createSheet("sheet1");
String[][]data= {
		{"username","password","message"},
		{"user1","pass1","hello from user1"},
		{"user2","pass2","hello from user2"},
		{"user3","pass3","hello from user3"}
};
for(int i=0;i<data.length;i++)
{
	XSSFRow row=sheet.createRow(i);
for(int j=0;j<data[i].length;j++)
	{
		XSSFCell cell=row.createCell(j);
		cell.setCellValue(data[i][j]);
	}
}
try(FileOutputStream fileout=new FileOutputStream(new File (filepath)))
{
	workbook.write(fileout);
	System.out.println("Excel file written successfully:" +filepath);
}
catch(IOException e)
{
	e.printStackTrace();	
}
}
}
