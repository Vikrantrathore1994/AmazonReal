package com.sdet.AmazonReal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.sdet.AmazonReal.utils.WaitUtils;

public class CartPage {

	WebDriver driver;
	
	By cartBtn=By.id("");
	
	By proceed=By.name("");
	
	public CartPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void goToCart() {
		driver.findElement(cartBtn).click();
	}
	
	public void proceedCheckout() {
		WaitUtils.waitForVisibility(driver, proceed).click();
	}
}
