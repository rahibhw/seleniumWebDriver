package day38;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDataInExcel {

	public static void main(String[] args) throws IOException {
		
		//Excel File--->Workbook--->Sheets--->Rows----Cells
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		
		XSSFSheet sheet = workbook.createSheet();
		
		XSSFRow row1 = sheet.createRow(0);
		       row1.createCell(0).setCellValue("Selenium");
		       row1.createCell(1).setCellValue("Java programming");
		       row1.createCell(2).setCellValue(2020);
		       row1.createCell(3).setCellValue("Passion plus");
		       row1.createCell(4).setCellValue(4.8);
		       
		XSSFRow row2 = sheet.createRow(1);
		       row2.createCell(0).setCellValue("Java");
	           row2.createCell(1).setCellValue("Logical");
	           row2.createCell(2).setCellValue(2025);
	           row2.createCell(3).setCellValue("Always Welcome");
	           row2.createCell(4).setCellValue(17.8);
	       
	    XSSFRow row3 = sheet.createRow(2);
	           row3.createCell(0).setCellValue("C#");
	           row3.createCell(1).setCellValue("Program");
	           row3.createCell(2).setCellValue(2019);
	           row3.createCell(3).setCellValue("Welcome");
	           row3.createCell(4).setCellValue(19.9);
	       
	       
		       
		 FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\data\\datafile.xlsx");
		 
		 workbook.write(file);
		       
		 System.out.println("file is created");
		 
		 workbook.close();
		 file.close();

	}

}
