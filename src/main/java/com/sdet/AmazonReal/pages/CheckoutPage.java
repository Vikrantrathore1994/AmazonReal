package com.sdet.AmazonReal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.sdet.AmazonReal.utils.WaitUtils;

public class CheckoutPage {

	WebDriver driver;

	By email = By.id("");

	By continueBtn = By.id("");

	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
	}

	public void enterEmail(String mail) {
		WaitUtils.waitForVisibility(driver, email).sendKeys(mail);
		driver.findElement(continueBtn).click();
	}
}
