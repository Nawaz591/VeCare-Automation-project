package com.crm.Vecare.genericLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory; 
/**
 * 
 */
public class FileUtility {
	/**
	 * this method is used to read data from property file 
	 * @param key
	 * @return
	 * @throws IOException
	 */
	public String readDataFromProperty(String key) throws IOException {
		FileInputStream fis = new FileInputStream(IpathConstants.propertypath);
		Properties p = new Properties();
		p.load(fis);
		String value = p.getProperty(key);
		return value;
		
	}
	/**
	 * This method is used to read data from Excel file
	 * @param sheetname
	 * @param row
	 * @param cell
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public String readdatafromExcelfile(String sheetname, int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis  = new FileInputStream(IpathConstants.propertypath1);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetname);
		Row rw = sh.getRow(row);
		Cell ch = rw.getCell(cell);
		DataFormatter formatter = new DataFormatter();
		String value = formatter.formatCellValue(ch);
		return value;
			
	}

}
