package Utilis;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel {
	
	
	  public static String[][] getExcelData(String filePath, String sheetName) throws IOException {
		  FileInputStream fn = new FileInputStream(filePath);
		    XSSFWorkbook wb = new XSSFWorkbook(fn);
		    XSSFSheet ws = wb.getSheet(sheetName);

		    int rowCount = ws.getLastRowNum(); // exclude header row
		    int colCount = ws.getRow(0).getLastCellNum();
		    String[][] data = new String[rowCount][colCount]; // only rows after header

		    // Start from row index 1 (second row in Excel)
		    for (int i = 1; i <= rowCount; i++) {
		        for (int j = 0; j < colCount; j++) {
		            if (ws.getRow(i) != null && ws.getRow(i).getCell(j) != null) {
		                data[i - 1][j] = ws.getRow(i).getCell(j).toString(); 
		                // i-1 ensures array starts at index 0
		            } else {
		                data[i - 1][j] = "";
		            }
		        }
		    }
		    wb.close();
		    fn.close();
		    return data;
		}

}
