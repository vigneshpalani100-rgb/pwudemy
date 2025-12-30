package apitesting;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;

public class Deleterequest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Playwright playwright = Playwright.create();
	    APIRequest request = playwright.request();

	    // Create API context
	    APIRequestContext context = request.newContext();

	    // Body content
	    String requestBody = "et iusto sed quo iure\n" +
	            "voluptatem occaecati omnis eligendi aut ad\n" +
	            "voluptatem doloribus";

	    // DELETE request
	    APIResponse response = context.fetch(
	            "https://jsonplaceholder.typicode.com/posts/1",
	            RequestOptions.create()
	                    .setMethod("DELETE")
	                    .setHeader("Content-Type", "text/plain")
	                    .setData(requestBody)
	    );

	    // Print response status & body
	    System.out.println("Status Code: " + response.status());
	    System.out.println("Response Body: " + response.text());

	    playwright.close();
	}

}
