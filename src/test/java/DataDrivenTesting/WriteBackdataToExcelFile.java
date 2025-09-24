package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteBackdataToExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis= new FileInputStream("C:\\Users\\Praveen\\OneDrive\\Desktop\\Testdata.xlsx");
       Workbook wb = WorkbookFactory.create(fis);
       Sheet s = wb.getSheet("Data");
       Row r = s.createRow(8);
       Cell c = r.createCell(3);
         c.setCellValue("selenium");
       FileOutputStream fos=new FileOutputStream("C:\\Users\\Praveen\\OneDrive\\Desktop\\Testdata.xlsx");
       wb.write(fos);
       wb.close();
	}

}
