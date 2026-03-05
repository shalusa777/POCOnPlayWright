package com.qa.unity.pages;

import com.microsoft.playwright.Page;
import com.qa.unity.constants.AppConstants;

public class SignInPage {

	Page page;
	
	public SignInPage(Page page) {
		this.page = page;
	}
	
	private String emailField = "//input[@name='login']";
	private String nextBtn = "//button[@type='submit']";
	private String enterEmail = "//input[@name='loginfmt']";
	private String nextBtnForMicrosoft = "//input[@type='submit']";
	private String passwordField = "//input[@name='passwd']";
	

	
	public HomePage fillEmailForMicrosoftWithValidCredentials() {
		page.fill(emailField, AppConstants.EMAIL);	
		page.click(nextBtn);
		page.fill(enterEmail, AppConstants.EMAIL);
		page.click(nextBtnForMicrosoft);
		page.fill(passwordField, AppConstants.PASSWORD);
		page.click(nextBtnForMicrosoft);
		page.click(nextBtnForMicrosoft);
		return new HomePage(page);
		
	}
	
	public String getSignInPageUrl() {
		System.out.println("CURRENT URL = " + page.url());
		return page.url();
	}
	
}
