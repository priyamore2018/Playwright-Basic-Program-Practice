package com.playwright.basic.test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class SimplePlaywrightProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Creating the Playwright Instance/Driver
				Playwright playwright=Playwright.create();
				
				//Creating the Browser Type-It can accommodate WebKit, FireFox and Chromium 
				BrowserType chromium=playwright.chromium();
				
				//Creating the Browser Instance
				Browser browser=chromium.launch(  new BrowserType.LaunchOptions()
			            .setHeadless(false)   // SHOW browser
					    );
				
				//Launch the page
				Page page=browser.newPage();
				
				page.navigate("https://www.google.com/");
				// Keep browser open for 10 seconds
			    page.waitForTimeout(10000);

			    browser.close();
			    playwright.close();
				
	}

}
