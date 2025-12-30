package playwrightexample;

import org.junit.jupiter.api.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Amazon {
	


public static void main(String[] args) {
	        // Initialize Playwright
	        try (Playwright playwright = Playwright.create()) {
	            // Launch browser
	            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
	                    .setHeadless(false)); // Set true for headless mode
	            
	            // Create a new page
	            Page page = browser.newPage();
	            
	            // Navigate to Amazon
	            page.navigate("https://www.amazon.com/");
	            
	            // Search for a product
	            Locator searchInput = page.locator("input[name='field-keywords']");

	            // Type "laptop" into the search box
	            searchInput.fill("laptop");
	            
	            Locator goButton = page.locator(".nav-bb-button");
	            goButton.click();
	            
	            
	            // Wait for search results to load
	            page.waitForSelector(".s-main-slot .s-result-item");
	         // Keep the browser open for 5 seconds to see the result
	            page.waitForTimeout(2000);
	            
	            // Get the first 5 product titles
	            for (int i = 0; i < 5; i++) {
	            	// Find the product that contains "Dell Inspiron 15 Business Laptop"
	            	Locator dellProduct = page.locator("span:has-text('Dell Inspiron 15 Business Laptop')");

	            	// Check if the product exists and get its title
	            	if (dellProduct.count() > 0) {
	            	    String productTitle = dellProduct.first().innerText();
	            	    System.out.println("Found product: " + productTitle);
	            	} else {
	            	    System.out.println("Dell Inspiron 15 Business Laptop not found.");
	            	}
	            
	            // Close browser
	            browser.close();
	        }
	    }
	}
}

