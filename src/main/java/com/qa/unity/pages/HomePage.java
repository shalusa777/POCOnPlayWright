package com.qa.unity.pages;

import java.util.ArrayList;
import java.util.List;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class HomePage {

	Page page;

	public HomePage(Page page) {
		this.page = page;
	}

	private String companyHeading = "text=Accion Technologies Private Limited";
	// private String holidayList = "text=Holiday List";
	private String holidayList = "//div[@class='hr_notification_head fix_header' and normalize-space()='Holidays List']";
	private String holidayListContent = "//div[@class='hr_notification_head fix_header' and normalize-space()='Holidays List']/following-sibling::div//span";
	private String navigationLink = "role=navigation >> role=listitem >> a";
	private String timesheetLink = "role=menuitem[name='Timesheets']";

	public String getCompanyHeading() {
		return page.textContent(companyHeading).trim();
	}

	public String isHolidayListVisible() {
		page.locator(holidayList).scrollIntoViewIfNeeded();
		return page.textContent(holidayList).trim();
	}

	public List<String> getHolidayListContent() {
		Locator items = page.locator(holidayListContent);
		items.first().scrollIntoViewIfNeeded();
		items.first().waitFor();
		List<String> holidayText = items.allInnerTexts();
		List<String> holidayList = new ArrayList<>();

		for (String t : holidayText) {
			if (t != null) {
				String s = t.trim();
				if (!s.isEmpty())
					holidayList.add(s);
			}
		}

		System.out.println("Matched elements: " + holidayList.size());
		for (int i = 0; i < holidayList.size(); i++) {
			System.out.println("Holiday " + i + ": " + holidayList.get(i));
		}
		return holidayList;

	}

	public TimeSheetPage clickNavigationLink() {
		page.click(navigationLink);
		page.click(timesheetLink);
		return new TimeSheetPage(page);
	}

}
