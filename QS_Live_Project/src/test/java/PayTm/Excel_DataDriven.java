package PayTm;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_DataDriven 
{
     public String Excel_Reader(int row , int col) throws IOException
    {
	
	String path = "C:\\Users\\ANKUSH TELANG\\Downloads\\PayTM_Excel.xlsx";

	File file = new File(path);
	
	FileInputStream fileinputstream = new FileInputStream(file);

	XSSFWorkbook xssfworkbook = new XSSFWorkbook(fileinputstream);

	XSSFSheet xssfsheet = xssfworkbook.getSheet("PayTM_Sheet");

	DataFormatter dataformatter = new DataFormatter();
	
	String Excel_Data = dataformatter.formatCellValue(xssfsheet.getRow(row).getCell(col));

	return Excel_Data;
	
   }

}
