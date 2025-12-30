package playwrightexample;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;

public class NonIncognitoWindowTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
//		BrowserContext browserContext = playwright.chromium().launchPersistentContext(Paths.get("C:\\Users\\user\\AppData\\Local\\Google\\Chrome\\User Data\\Default"), new BrowserType.LaunchPersistentContextOptions().setHeadless(false).setExecutablePath(Paths.get("D:\\chrome driver\\chrome-win64\\chrome.exe")));
 
		
//		Page page = browserContext.newPage();
		Page page = browser.newPage();
		page.navigate("http://way2automation.com");
		System.out.println(page.title());
		
		page.navigate("http://google.com");
		page.goBack();
		page.waitForLoadState(LoadState.NETWORKIDLE);
		page.goForward();
//		page.waitForLoadState(LoadState.DOMCONTENTLOADED);
		page.waitForLoadState(LoadState.NETWORKIDLE);
		
		page.reload();
	
		
		page.close();
//		browserContext.close();
		browser.close();
		
		playwright.close();
	


	}

}
