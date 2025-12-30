package apitesting;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;

public class Putrequest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Playwright playwright = Playwright.create();
        APIRequest apiRequest = playwright.request();
        APIRequestContext apiContext = apiRequest.newContext();

        // PUT request body
        String requestBody = "{\n" +
                "  \"title\": \"sunt aut facere repellat provident occaecati excepturi\"\n" +
                "}";

    
        
        APIResponse response = apiContext.put(
                "https://jsonplaceholder.typicode.com/posts/1",        // <-- use correct user ID
                RequestOptions.create()
                        .setHeader("Content-Type", "application/json")
                        .setData(requestBody)
        );

        // Print status & response
        System.out.println("Status Code : " + response.status());
        System.out.println("Response : " + response.text());

        playwright.close();
	}

}
