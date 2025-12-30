package testcase;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class Testlogs24j2 {

	
	public static Logger log = LogManager.getLogger(Testlogs24j2.class.getName());

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Working dir: " + System.getProperty("user.dir"));

		System.setProperty("log4j.configurationFile", "src/test/resources/Properties/log4j2.properties");
		log.error("Test Error");
		log.info("This is an info log");
		log.debug("This is Debug log");
		
	}

}
