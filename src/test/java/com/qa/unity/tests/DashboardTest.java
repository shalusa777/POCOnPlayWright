package com.qa.unity.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.unity.base.BaseTest;
import com.qa.unity.constants.AppConstants;

public class DashboardTest extends BaseTest {

	@Test
	public void verifyECommercePageContent() {
		String actualText = dashboard.clickELearningLink();
		Assert.assertEquals(actualText, AppConstants.E_LEARNING_PAGE_TITLE);

	}

	@Test
	public void verifyClassRoomLink() {
		String actualText = dashboard.clickClassRoomLink();
		Assert.assertEquals(actualText, AppConstants.CLASSROOM_PAGE_TITLE);

	}

	@Test
	public void verifySearch() {
		String actualText = dashboard.doSearch("GitHub");
		Assert.assertEquals(actualText, AppConstants.COURSE_PAGE_HEADING, "Search results should show course heading");

	}

	@Test
	public void verifySignInLinkPresence() throws InterruptedException {
		signInPage = dashboard.clickSignInLink();
		String actualURL = signInPage.getSignInPageUrl();
		Assert.assertEquals(actualURL, prop.getProperty("signInUrl"), "Sign in URL should match expected");
	}

}