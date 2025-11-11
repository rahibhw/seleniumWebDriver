package day38;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


//Excel File--->Workbook--->Sheets--->Rows----Cells
public class ReadingDateFromExcel {

	public static void main(String[] args) throws IOException {


		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\data\\DataSet.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		
		XSSFSheet sheet =workbook.getSheet("sheet1");
		
		int rownum = sheet.getLastRowNum();
		
		int colnum = sheet.getRow(0).getLastCellNum();

		System.out.println(rownum);
		System.out.println(colnum);
		
		for(int r=0; r<=rownum; r++)
		{
			XSSFRow current_row = sheet.getRow(r);
			
			for(int c=0; c<colnum; c++)
			{
				XSSFCell cell = current_row.getCell(c);
				System.out.print(cell.toString()+"\t");
			}
			System.out.println();
		}
		
		workbook.close();
		file.close();
	}

}
