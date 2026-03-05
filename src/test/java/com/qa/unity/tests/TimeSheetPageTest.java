package com.qa.unity.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.qa.unity.annotations.RequiresLogin;
import com.qa.unity.base.BaseTest;

@RequiresLogin
public class TimeSheetPageTest extends BaseTest {

	@Test
	public void verifyWeeklyTimesheetButton() {
		timesSheetPage = homePage.clickNavigationLink();

		timesSheetPage.clickWeeklyTimesheetButton();

		// ASSERT GREEN COLOR
		assertTrue(timesSheetPage.isWeeklyButtonGreen(), "Save & Submit button did NOT turn green!");
		String val = timesSheetPage.getTotalValue();
		System.out.println("Total value is: " + val);

	}

}
