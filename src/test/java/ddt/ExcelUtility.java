package ddt;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	String TestDataPath = "./TestData/testdata1.xlsx";
public String getDataFromExcel(String sheetname, int rowNum, int celNum) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream(TestDataPath);
	Workbook wb = WorkbookFactory.create(fis);
	String data=wb.getSheet(sheetname).getRow(rowNum).getCell(celNum).getStringCellValue();
	wb.close();
	return data;
}
public int getRowCount(String sheetname) throws IOException {
	FileInputStream fis = new FileInputStream(TestDataPath);
	Workbook wb = WorkbookFactory.create(fis);
	int rowCount = wb.getSheet(sheetname).getLastRowNum();
	return rowCount;
}
public void setDataIntoExcel(String sheetname, int rowNum, int celNum, String data) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream(TestDataPath);
	Workbook wb = WorkbookFactory.create(fis);
	wb.getSheet(sheetname).getRow(rowNum).createCell(celNum);
	FileOutputStream fos = new FileOutputStream(TestDataPath);
	wb.write(fos);
	wb.close();
}
}
