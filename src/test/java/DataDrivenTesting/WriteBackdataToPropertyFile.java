package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WriteBackdataToPropertyFile {

	public static void main(String[] args) throws IOException {
	//convert physical file to java obj
		FileInputStream fis=new FileInputStream("./src/test/resources/data.proprites");
	//create an obj of properties
		Properties p=new Properties();
	//load properties obj
		p.load(fis);
	//enter the data to properties obj
		p.put("subject", "selenium");
	//convert properties obj to physical file
		FileOutputStream fos=new FileOutputStream("./src/test/resources/data.proprites");
	//save the property file
		p.store(fos, "updated");
		
		

	}

}
