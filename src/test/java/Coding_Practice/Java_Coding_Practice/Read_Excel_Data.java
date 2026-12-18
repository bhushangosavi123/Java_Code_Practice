package Coding_Practice.Java_Coding_Practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class Read_Excel_Data {
	
	@Test
	public void readexceldata() throws FileNotFoundException , IOException
	{
		File file =new File("C:\\Users\\Bhushan\\Desktop\\Daily Time Table.xlsx");
		FileInputStream fis = new FileInputStream(file);
		
		//Workbook workbook = WorkbookFactory.create(fis);
		
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		
		XSSFSheet sheet = workbook.getSheet("TimeTable");
		
		
		XSSFRow row2 = sheet.getRow(2);
		
		XSSFCell cell = row2.getCell(2);
		XSSFCell cell1 = row2.getCell(3);
		
		String Value = cell.getStringCellValue();
		String Value1 = cell1.getStringCellValue();
		
		
		System.out.println("Value found is : "+Value);
		System.out.println("Value found is : "+Value1);
		
		
		System.out.println("************************************");
		
		//To iterate over all data
		
		XSSFSheet sheet1 = workbook.getSheet("TimeTable");
		int rowcount  = sheet1.getLastRowNum();
		
		System.out.println("Rowcount is "+rowcount);
		for(int i =1;i<=rowcount;i++)
		{
			XSSFRow row = sheet1.getRow(i);
			String TaskTime = row.getCell(1).getStringCellValue();
			String Task = row.getCell(2).getStringCellValue();
			String TotalTime = row.getCell(3).getStringCellValue();
			
			System.out.println("TaskTime" + " : "+ "Task" + " : " +" TotalTime");
			System.out.println(TaskTime + " : "+ Task + " : " +TotalTime);
			
		}
		
		
	}

}
