package testcase;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

public class Testproperties {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		
		Logger log = Logger.getLogger(Testproperties.class);
		PropertyConfigurator.configure("./src/test/resources/properties/log4j.properties");
		
		Properties prop=new Properties();
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Properties\\locators.properties");
		
		prop.load(fis);
		
		log.info("Locator properties files uploaded");
		
		System.out.println(prop.get("browser"));
		log.info("chrome browser launched");
		
		System.out.println(prop.get("username_xpath"));
		log.info("entering username as trainer@way2automation.com");
		log.info("test execution completed");
		
	}

}
