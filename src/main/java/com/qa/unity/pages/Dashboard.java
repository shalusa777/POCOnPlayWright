package com.qa.unity.pages;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

public class Dashboard {

	Page page;
	private Locator classRoomPageHeading;

	public Dashboard(Page page) {
		this.page = page;

		classRoomPageHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("All Courses"));
	}

	private String eLearningLink = "//div[@class='navbar-nav pt-3 pt-lg-0']//a/span[text()='E-learning']";
	private String classRoomLink = "//div[@class='navbar-nav pt-3 pt-lg-0']//a/span[text()='Classroom']";
	private String searchText = "//input[@name='search']";
	private String serachIcon = "//button[@type='submit']";
	private String eLearningPageContent = "//div[@class='container py-5']//h1";
	private String classRoomPageContent = "//div[@class='container py-5']//h1";
	private String signInLink = "//a[text()='Sign in']";

	public String clickELearningLink() {
		page.click(eLearningLink);
		return page.textContent(eLearningPageContent);

	}

	public String clickClassRoomLink() {
		page.click(classRoomLink);
		return page.textContent(classRoomPageContent);
	}

	public String doSearch(String searchTerm) {
		page.fill(searchText, searchTerm);
		page.click(serachIcon);
		return classRoomPageHeading.textContent().trim();
	}

	public SignInPage clickSignInLink() {
		page.click(signInLink);
		return new SignInPage(page);
	}

}
