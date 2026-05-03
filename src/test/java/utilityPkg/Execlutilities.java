package utilityPkg;



	import java.io.FileInputStream;
	import java.io.FileNotFoundException;
	import java.io.IOException;

	import org.apache.poi.ss.usermodel.DataFormatter;
	import org.apache.poi.xssf.usermodel.XSSFSheet;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	//for fetching data a class Excelutils is being created

	public class Execlutilities {
		
		//static is given without object the method getTestData can be called
		//object ---2d array from excel and return there is numbers also so given object array
		//getTestData---method defibed by us
		//sheetName is same sheet in excel
		//FileInputStream--reading file
		//workbook is entire sheets-XSSFWorkbook get workbook
		//XssFSheet-to get sheet
		public static Object[][] getTestData(String filePath,String sheetName) throws IOException
		{
			//to get sheet details below 3 codes
			FileInputStream fis= new FileInputStream(filePath);//read excel path
			XSSFWorkbook workbook= new XSSFWorkbook(fis);//get excel workbook
			XSSFSheet sheet= workbook.getSheet(sheetName);//to get sheet
			
			int rows=sheet.getLastRowNum();//excluding header
			int columns=sheet.getRow(0).getLastCellNum();
			
			Object[][] data=new Object[rows][columns];//create 2d object array
			DataFormatter formatter=new DataFormatter();//to get the excel data in same format,int case dot zero also came to avoid it formatter will be given
			
			for(int i=1;i<=rows;i++)//from i row skip header
			{
				for(int j=0;j<columns;j++)
				{
					data[i-1][j] =formatter.formatCellValue(sheet.getRow(i).getCell(j));
				}
			}
			workbook.close();
			fis.close();
			
			return data;
			
			
			
		}

	}



