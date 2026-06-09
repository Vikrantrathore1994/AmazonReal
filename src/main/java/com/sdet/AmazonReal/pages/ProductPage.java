package com.sdet.AmazonReal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.sdet.AmazonReal.utils.WaitUtils;

public class ProductPage {

	WebDriver driver;

	By addToCart = By.id("");

	public ProductPage(WebDriver driver) {
		this.driver = driver;
	}

	public void addToCart() {
		WaitUtils.waitForVisibility(driver, addToCart).click();
	}
}
