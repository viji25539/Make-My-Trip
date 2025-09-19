package Utils;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {
	
	public void writeExcel(String expectedMessage, String actualMessage, String result) throws IOException {
	    FileOutputStream fos = new FileOutputStream(System.getProperty("user.dir") + "\\result.xlsx");
	    XSSFWorkbook workbook = new XSSFWorkbook();
	    XSSFSheet sheet = workbook.createSheet("test case");

	    // Header row
	    XSSFRow header = sheet.createRow(0);
	    header.createCell(0).setCellValue("TS_no");
	    header.createCell(1).setCellValue("Expected result");
	    header.createCell(2).setCellValue("Actual result");
	    header.createCell(3).setCellValue("Pass/Fail");

	    // Data row
	    XSSFRow row = sheet.createRow(1);
	    row.createCell(0).setCellValue("TC_01");
	    row.createCell(1).setCellValue(expectedMessage);
	    row.createCell(2).setCellValue(actualMessage);
	    row.createCell(3).setCellValue(result);

	    workbook.write(fos);
	    workbook.close();
	    fos.close();
	}
}
