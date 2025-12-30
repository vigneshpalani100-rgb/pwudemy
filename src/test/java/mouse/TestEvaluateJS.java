package mouse;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class TestEvaluateJS {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
 
		Page page = browser.newPage();
		page.navigate("http://google.com");
	
		
		System.out.println(page.evaluate("document.location.href"));
		
		
//		page.evaluate("() => {"
//				+ "const textarea = document.createElement('textarea');"
//				+ "document.body.append(textarea);"
//				+ "textarea.focus();"
//				+"}");
		
		// Inject textarea and focus it
	    page.evaluate("() => { " +
	        "const textarea = document.createElement('textarea');" +
	        "textarea.id = 'myText';" +
	        "document.body.append(textarea);" +
	        "textarea.focus();" +
	        "return textarea.id;" +
	        "}");
		
//		String text = "Hello World !!";
		page.keyboard().type("Hello World !!");
		
		// Optional: just to verify
	    String value = page.locator("#myText").inputValue();
	    System.out.println("Typed text: " + value);

	}

}
