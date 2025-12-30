package testcase;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;


public class Testlogs {

	
	public static Logger log = LogManager.getLogger(Testlogs.class.getName());

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("log4j.configurationFile", "./resources/properties/log4j2.properties");
		log.error("Test Error");
		log.info("This is an info log");
		log.debug("This is Debug log");
		
	}

}
