package com.qa.unity.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.unity.annotations.RequiresLogin;
import com.qa.unity.base.BaseTest;
import com.qa.unity.pages.HomePage;

@RequiresLogin

public class SignInPageTest extends BaseTest {

	@Test
	public void verifySignInEmailField() {
//		signInPage = dashboard.clickSignInLink();
//		homePage = signInPage.fillEmailForMicrosoftWithValidCredentials();
		String accionHeading = homePage.getCompanyHeading();
		Assert.assertEquals(accionHeading, prop.getProperty("companyHeading"),
				"Company heading does not match expected value.");

	}

}
