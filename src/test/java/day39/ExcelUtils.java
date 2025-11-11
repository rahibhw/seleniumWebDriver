package day39;

import java.awt.Color;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
	static FileInputStream fi;
	static XSSFWorkbook wb;
	static XSSFSheet ws;
	static XSSFRow row;
	static XSSFCell cell;
	static FileOutputStream fo;
	static XSSFCellStyle style;
	
	
	

	static int getRowCount(String xlfile, String xlsheet) throws IOException
	{
		
		 fi = new FileInputStream(xlfile);
		 wb= new XSSFWorkbook(fi);
		 ws= wb.getSheet(xlsheet);
		 
		 int rowCount =ws.getLastRowNum();
		 wb.close();
		 fi.close();
		
		 return rowCount;
	}
	
	static int getCellCount(String xlfile, String xlsheet, int rownum) throws IOException
	{
		 fi = new FileInputStream(xlfile);
		 wb= new XSSFWorkbook(fi);
		 ws= wb.getSheet(xlsheet);
		 row =ws.getRow(rownum);
		 int cellCount = row.getLastCellNum();
		 wb.close();
		 fi.close();
		 
		 return cellCount;
		 
	}
	
	static String getCellData(String xlfile, String xlsheet, int rownum, int colnum) throws IOException
	{
		 fi = new FileInputStream(xlfile);
		 wb= new XSSFWorkbook(fi);
		 ws= wb.getSheet(xlsheet);
		 row =ws.getRow(rownum);
		 cell = row.getCell(colnum);
		
		 String data;
		 try
		 {
			 //cell.toString(); this is approach 1
			 DataFormatter formatter = new DataFormatter();
			 data = formatter.formatCellValue(cell);
		 }catch(Exception e )
		 {
			 data="";
		 }
		 wb.close();
		 fi.close();
		 return data;
   }
	
	static void setCellData(String xlfile, String xlsheet, int rownum, int colnum, String data) throws IOException
	{
		 fi = new FileInputStream(xlfile);
		 wb= new XSSFWorkbook(fi);
		 ws= wb.getSheet(xlsheet);
		 row =ws.getRow(rownum);
		 
		 cell=row.createCell(colnum);
		 cell.setCellValue(data);
		 
		 fo= new FileOutputStream(xlfile);
		 wb.write(fo);
		 wb.close();
		 fi.close();
		 fo.close();
		
	}
	
	static void fillGreenColorToCell(String xlfile, String xlsheet, int rownum, int colnum) throws IOException
	{
		 fi = new FileInputStream(xlfile);
		 wb= new XSSFWorkbook(fi);
		 ws= wb.getSheet(xlsheet);
		 row =ws.getRow(rownum);
		 cell = row.getCell(colnum);
		 
		 style = wb.createCellStyle();
		 style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		 style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		 
		 cell.setCellStyle(style);
		 fo= new FileOutputStream(xlfile);
		 
		 wb.write(fo);
		 wb.close();
		 fi.close();
		 fo.close();
		 
		 
	}
	
	static void fillRedColorToCell(String xlfile, String xlsheet, int rownum, int colnum) throws IOException
	{
		fi = new FileInputStream(xlfile);
		 wb= new XSSFWorkbook(fi);
		 ws= wb.getSheet(xlsheet);
		 row =ws.getRow(rownum);
		 cell = row.getCell(colnum);
		 
		 style = wb.createCellStyle();
		 //style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		 //style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		 style.setFillForegroundColor(IndexedColors.RED.getIndex());
		 style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		 
		 cell.setCellStyle(style);
		 fo= new FileOutputStream(xlfile);
		 
		 wb.write(fo);
		 wb.close();
		 fi.close();
		 fo.close();
	}
	

}
