package day38;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDataDynamically {

	public static void main(String[] args) throws IOException  {
		
		
		
		XSSFWorkbook workbook =new XSSFWorkbook();
		
		XSSFSheet sheet = workbook.createSheet();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Confirm how many numbers of row ? (only integer value accepted :");
		int rows = sc.nextInt();
		
		System.out.println("Enter number of cells (Integer value only : ");
		
		int cell = sc.nextInt();
		
		for(int r=0; r<rows; r++)
		{
		  XSSFRow current_row =  sheet.createRow(r);
		  
			for(int c =0; c<cell; c++) 
			{
				current_row.createCell(c).setCellValue(sc.next());
			}
		}
		// FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\data\\datafile.xlsx");
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+ "\\data\\dynamic-datasheet.xlsx");
		workbook.write(file);
		
		System.out.println("File created successfully");
		
		workbook.close();
		file.close();

	}

}
