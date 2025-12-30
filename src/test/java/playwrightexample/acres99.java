package playwrightexample;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

public class acres99 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page=browser.newPage();
		page.navigate("https://www.99acres.com/");
		System.out.println(page.title());
		page.locator("//div[@data-label='EXPLORE_CARD_RENT_EXPANDED']")
	    .first()
	    .click();

				// Wait for navigation
		page.waitForLoadState();

		// Search box on new page
		page.locator("//input[@id=\"keyword2\"]")
        .first()
        .fill("Chennai ");
		
		// Wait for suggestions
		page.waitForSelector("li[data-label='SEARCH_SUGGESTION']");

		// Select first suggestion
		page.keyboard().press("ArrowDown");
		page.keyboard().press("Enter");

		
		page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Search"))
            .click();
		page.close();
		browser.close();
		playwright.close();
	}

}
