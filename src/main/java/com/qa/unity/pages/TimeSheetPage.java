package com.qa.unity.pages;

import com.microsoft.playwright.Page;

public class TimeSheetPage {

	Page page;

	public TimeSheetPage(Page page) {
		this.page = page;
	}

	private String weeklyTimesheetButton = "role=button[name='Weekly Timesheet']";
//	private String day3Spacing = "css=#day5 .spacing";
	private String saveAndSubmitButton = "css=#submit_timesheet_row";
	public static final String EXPECTED_GREEN_RGB = "rgb(15, 219, 105)";
	public static final String totalValue = "css=.row_total span";

	private String daySpacing(int dayNumber) {
		return "css=#day" + dayNumber + " .spacing";
	}

	public void fillAllFiveDays() {
		for (int day = 1; day <= 5; day++) {
			page.fill(daySpacing(day), String.valueOf(day));
		}
	}

	private boolean isWeeklyButtonGreen = false;

	public void clickWeeklyTimesheetButton()  {
		page.click(weeklyTimesheetButton);
//		Thread.sleep(5000); // Wait for the timesheet page to load
//		page.fill(day3Spacing, "2");
//		// page.fill(day3Spacing, "0");
		
		//fillAllFiveDays();

		page.locator("body").click();

		// SIMPLE GREEN COLOR CHECK
		String color = page.locator(saveAndSubmitButton).evaluate("el => getComputedStyle(el).backgroundColor")
				.toString();
		System.out.println("BUTTON COLOR = " + color);

		// Check if color is exactly green
		isWeeklyButtonGreen = color.equals(EXPECTED_GREEN_RGB);

		// page.click(saveAndSubmitButton);

	}

	// Getter so test class can validate
	public boolean isWeeklyButtonGreen() {
		return isWeeklyButtonGreen;
	}
	
	public String getTotalValue() {
		return page.textContent(totalValue).trim();
	}

}
