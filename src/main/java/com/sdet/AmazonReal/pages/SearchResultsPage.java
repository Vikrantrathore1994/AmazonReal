package com.sdet.AmazonReal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.sdet.AmazonReal.utils.WaitUtils;

public class SearchResultsPage {

	WebDriver driver;

	By firstProduct = By.cssSelector("");

	public SearchResultsPage(WebDriver driver) {
		this.driver = driver;
	}

	public void selectProduct() {
		WaitUtils.waitForVisibility(driver, firstProduct).click();
	}
}
