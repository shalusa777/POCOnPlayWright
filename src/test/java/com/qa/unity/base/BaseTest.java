package com.qa.unity.base;

import java.lang.reflect.Method;
import java.util.Properties;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.microsoft.playwright.Page;
import com.qa.unity.annotations.RequiresLogin;
import com.qa.unity.factory.PlaywrightFactory;
import com.qa.unity.pages.Dashboard;
import com.qa.unity.pages.HomePage;
import com.qa.unity.pages.SignInPage;
import com.qa.unity.pages.TimeSheetPage;

public class BaseTest {

	PlaywrightFactory pf;
	protected Page page;
	protected Dashboard dashboard;
	protected Properties prop;
	protected SignInPage signInPage;
	protected HomePage homePage;
	protected TimeSheetPage timesSheetPage;

	public Page getPage() {
		return this.page;
	}

	@BeforeMethod
	public void setUp(Method method) {
		pf = new PlaywrightFactory();
		prop = pf.init_properties();
		page = pf.initBrowser(prop);
		dashboard = new Dashboard(page);

		// ⬇️ Only login if the test or its class is annotated with @RequiresLogin
		if (needsLogin(method)) {
			homePage = loginAsDefaultUser();
		}

	}

	private boolean needsLogin(Method method) {
		return method.isAnnotationPresent(RequiresLogin.class)
				|| method.getDeclaringClass().isAnnotationPresent(RequiresLogin.class);
	}

	protected HomePage loginAsDefaultUser() {
		signInPage = dashboard.clickSignInLink();
		return signInPage.fillEmailForMicrosoftWithValidCredentials();
	}

	@AfterMethod
	public void tearDown() {
		page.context().browser().close();
	}

}
