package com.qa.unity.factory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {

	Playwright playwright;
	Browser browser;
	

	Properties prop;

//	public static void init_properties() {
//		Properties properties = new Properties();
//		try (FileInputStream ip = new FileInputStream("./src/test/resources/config/config.properties")) {
//			properties.load(ip);
//		} catch (IOException e) {
//			throw new RuntimeException("Failed to load config.properties", e);
//		}
//		prop = properties;
//	}

	public Properties init_properties() {
		try {
			FileInputStream ip = new FileInputStream("./src/test/resources/config/config.properties");
			prop = new Properties();
			prop.load(ip);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop;
	}

	public Page initBrowser(Properties prop) {
		
		String browserName = prop.getProperty("browser");
		System.out.println("Browser name is: " + browserName);
		playwright = Playwright.create();

		switch (browserName.toLowerCase()) {
		case "chromium":
			browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(prop.getProperty("headless").equalsIgnoreCase("true")));
			break;
		case "firefox":
			browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(prop.getProperty("headless").equalsIgnoreCase("true")));
			break;
		case "chrome":
			browser = playwright.chromium()
					.launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(prop.getProperty("headless").equalsIgnoreCase("true")));
			break;
		case "edge":
			browser = playwright.chromium()
					.launch(new BrowserType.LaunchOptions().setChannel("msedge").setHeadless(prop.getProperty("headless").equalsIgnoreCase("true")));
			break;

		default:
			System.out.println("Please pass the correct browser name: " + browserName);
			break;

		}
		BrowserContext context = browser.newContext();
		Page page = context.newPage();
		page.navigate(prop.getProperty("url").trim());
		return page;
	}

}
