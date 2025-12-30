package assertion;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Testassertion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
//		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("msedge").setHeadless(false));
		
		Page page = browser.newPage();
		page.navigate("http://www.tizag.com/htmlT/htmlcheckboxes.php");
		assertThat(page).hasURL("http://www.tizag.com/htmlT/htmlcheckboxes.php");
		
		assertThat(page).hasTitle("HTML Tutorial - Checkboxes");
		

		// Locate the HTML Checkbox Form: section
		Locator HTMLCheckboxForm = page.locator("h2.specialT:has-text('HTML Checkbox Form:')")
		                                 .locator("xpath=following-sibling::div[1]");

		// Assertions
		HTMLCheckboxForm.locator("input[value='soccer']").click();
		assertThat(HTMLCheckboxForm.locator("input[value='soccer']")).isChecked();
		assertThat(HTMLCheckboxForm.locator("input[value='football']")).not().isChecked();
		assertThat(HTMLCheckboxForm.locator("input[value='baseball']")).not().isChecked();
		HTMLCheckboxForm.locator("input[value='basketball']").click();
		assertThat(HTMLCheckboxForm.locator("input[value='basketball']")).isVisible();

//		page.waitForSelector(".specialT");
//		// Locate the Pre-Selected Checkboxes section
//		Locator preSelectedSection = page.locator("h2.specialT:has-text('HTML Pre-Selected Checkboxes:')")
//		                                 .locator("xpath=following-sibling::div[1]");
//
//		// Assertions
//		assertThat(preSelectedSection.locator("input[value='soccer']")).isChecked();
//		assertThat(preSelectedSection.locator("input[value='football']")).not().isChecked();
//		assertThat(preSelectedSection.locator("input[value='baseball']")).not().isChecked();
//		assertThat(preSelectedSection.locator("input[value='basketball']")).isVisible();
//
//		
		
		page.close();
		browser.close();
		playwright.close();
		
	}

}
