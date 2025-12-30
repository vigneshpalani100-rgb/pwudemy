package playwrightexample;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
public class Google {


   @Test
	    public void testGoogleSearch() {
	        try (Playwright playwright = Playwright.create()) {
	            Browser browser = playwright.chromium()
	                    .launch(new BrowserType.LaunchOptions().setHeadless(false));

	            Page page = browser.newPage();
	            page.navigate("https://www.google.com");

	            // 👇 Handle regional consent popups (multiple selectors possible)
	            Locator consentButton = page.locator("button:has-text('Accept all'), button:has-text('I agree'), div[role='none'] button");
	            if (consentButton.isVisible()) {
	                System.out.println("⚠️ Found cookie popup, accepting...");
	                consentButton.click();
	                page.waitForLoadState();
	            }

	            // 👇 Wait for the search input to appear
	            page.waitForSelector("textarea[name='q']", new Page.WaitForSelectorOptions().setTimeout(60000)); // 60s
	            page.fill("textarea[name='q']", "Playwright Java");
	            page.keyboard().press("Enter");

	            // Wait for search results to appear
	            page.waitForSelector("h3");
	            System.out.println("✅ Page title: " + page.title());

	            page.waitForTimeout(2000); // optional pause to see result
	        }
	    }
	}
