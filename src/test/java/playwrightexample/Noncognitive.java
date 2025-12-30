package playwrightexample;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Noncognitive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
		BrowserContext browsercontext = playwright.chromium().launchPersistentContext(Paths.get(""),new BrowserType.LaunchPersistentContextOptions().setHeadless(false).setExecutablePath(Paths.get("D:\\chrome driver\\chrome-win64\\chrome.exe")));
	
		
		Page page = browsercontext.newPage();
		page.navigate("https://tutorialsninja.com/demo/");
		System.out.println(page.title());
	}

}
