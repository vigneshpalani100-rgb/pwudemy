package apitesting;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;

public class Patchrequest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Playwright playwright = Playwright.create();

        // Create API request context
        APIRequestContext requestContext = playwright.request().newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL("https://jsonplaceholder.typicode.com")
        );

        // JSON Body for PATCH
        String requestBody = "{ \"body\": \"et iusto sed quo iure\\nvoluptatem occaecati omnis eligendi aut ad\\nvoluptatem doloribus \" }";

        // Send PATCH request
        APIResponse response = requestContext.patch("/posts/1",
                RequestOptions.create()
                        .setHeader("Content-Type", "application/json")
                        .setData(requestBody)
        );

        // Print status code & response body
        System.out.println("Status Code: " + response.status());
        System.out.println("Response Body: " + response.text());

        playwright.close();
		
	}

}
