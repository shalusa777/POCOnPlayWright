package com.qa.unity.pages;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.BrowserType.LaunchOptions;

public class Practice {

	
	@Test
	public void clickAccionUniversity() throws InterruptedException {
		
		Playwright pw = Playwright.create();
		Browser bw = pw.chromium().launch(new LaunchOptions().setHeadless(false));
		BrowserContext brw = bw.newContext();
		Page page = brw.newPage();
		page.navigate("https://unity.accionlabs.com");
		Locator ll = page.locator("text=E-learning");
		ll.click();
		Thread.sleep(5000);
	}
}
