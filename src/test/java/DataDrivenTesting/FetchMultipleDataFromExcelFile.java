package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;


import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchMultipleDataFromExcelFile {
          public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//convert physical file to java obj
        	FileInputStream fis=new FileInputStream("C:\\Users\\Praveen\\OneDrive\\Desktop\\Testdata.xlsx");  
        //fetch the workbook
            Workbook wb=WorkbookFactory.create(fis);
        //fetch the sheet
            Sheet s = wb.getSheet("Data");
          for(int i=0;i<s.getLastRowNum();i++) {
        	  for(int j=0;j<s.getRow(i).getLastCellNum();j++) {
        		 String data = s.getRow(i).getCell(j).toString();
        		  System.out.println(data+" ");
        	  }
        	  System.out.println(" ");
          }
                   
		}
}
