package Testcases;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LaunchBrowser {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false) );
		BrowserContext browserContext =  browser.newContext(new Browser.NewContextOptions().setViewportSize(1366,599));
		Page page = browserContext.newPage();
		page.navigate("https://playwright.dev/java/");
		System.out.println(page.title());
		Thread.sleep(2000);
//		page.close();
//		playwright.close();

	}

}
