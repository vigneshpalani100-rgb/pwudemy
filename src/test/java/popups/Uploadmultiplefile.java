package popups;

import java.nio.file.Path;
import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Uploadmultiplefile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
 
		Page page = browser.newPage();
		page.navigate("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_fileupload_multiple");
		
		page.waitForTimeout(5000);
		page.frameLocator("#iframeResult").locator("#myFile").setInputFiles(new Path[] {
				
		Paths.get("./src/test/resources/files/download.jpg"),
		Paths.get("./src/test/resources/files/download (1).jpg")});
 
 
	}

}
