package screenshot;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.ScreenshotOptions;
import com.microsoft.playwright.Playwright;

public class Screenshot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
 
		Page page = browser.newPage();
		page.navigate("https://www.google.com");
		
		
		page.waitForLoadState();
		
		/*	page.frameLocator("[name='iframeResult']").locator("body > button").click(new Locator.ClickOptions().setTimeout(2000));
 
		Locator frames = page.locator("iframe");
		
		System.out.println(frames.count());
		
		page.screenshot(new ScreenshotOptions().setPath(Paths.get("./screenshot/screenshot.png")));
		
		
		for(int i=0; i<frames.count(); i++) {
			
			System.out.println(frames.nth(i).getAttribute("id"));
		}*/
		
	}

}
