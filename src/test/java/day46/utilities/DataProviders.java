package day46.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	
	@DataProvider(name="loginData")
	public String [][] getLoginData() throws IOException
	{
		String path = ".\\data\\Opencart_LoginData.xlsx";
		
		ExcelUtility xlUtility = new ExcelUtility(path);
		
		int totalrow= xlUtility.getRowCount("Sheet1");
		int totalcol = xlUtility.getCellCount("Sheet1", 1);
		
		String [][] loginData= new String [totalrow] [totalcol];
		
		for(int i=1; i<=totalrow; i++)
		{
			for(int j=0; j< totalcol; j++)
			{
				loginData[i-1][j]=xlUtility.getCellData("Sheet1", i, j);
			}
		}
		
		return loginData;
	}

}
