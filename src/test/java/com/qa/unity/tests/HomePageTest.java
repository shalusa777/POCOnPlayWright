package com.qa.unity.tests;

import java.util.List;
import java.util.Properties;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Page;
import com.qa.unity.annotations.RequiresLogin;
import com.qa.unity.base.BaseTest;
import com.qa.unity.factory.PlaywrightFactory;
import com.qa.unity.pages.Dashboard;
import com.qa.unity.pages.HomePage;
import com.qa.unity.pages.SignInPage;

@RequiresLogin
public class HomePageTest extends BaseTest {

	@Test
	public void verifyCompanyHeading() throws InterruptedException {
		String actualCompanyHeading = homePage.getCompanyHeading();
		String expectedCompanyHeading = prop.getProperty("companyHeading");
		System.out.println("Company heading is: " + actualCompanyHeading);
		Assert.assertEquals(actualCompanyHeading, expectedCompanyHeading,
				"Company heading does not match expected value.");

	}

	@Test
	public void verifyHolidayListVisibility() throws InterruptedException {
		String actual = homePage.isHolidayListVisible();
		Assert.assertEquals(actual, "Holidays List", "Holiday List is not visible on the home page.");
		System.out.println("Holiday List is visible on the home page.");
	}

	@Test
	public void verifyHolidayListContent() throws InterruptedException {
		List<String> actual = homePage.getHolidayListContent();
		System.out.println("Holiday list content: " + actual);

		// Example assertions – adapt to your requirements
		// 1) List is not empty
		Assert.assertTrue(actual.size() > 0, "Holiday list should not be empty.");

		// 2) List contains a specific holiday (case-insensitive)
		boolean hasNewYear = actual.stream().anyMatch(s -> s.equalsIgnoreCase("Kannada Rajyotsava"));
		Assert.assertTrue(hasNewYear, "Expected to find \"Kannada Rajyotsava\" in the holiday list.");

	}

	@Test
	public void verifyNavigationLink() throws InterruptedException {
		homePage.clickNavigationLink();

	}

}
