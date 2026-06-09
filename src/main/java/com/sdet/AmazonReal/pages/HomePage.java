package com.sdet.AmazonReal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.sdet.AmazonReal.utils.WaitUtils;

public class HomePage {

	WebDriver driver;
	By searchBox=By.id("");
	By suggestion=By.xpath("");
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void searchProduct() {
		driver.findElement(searchBox).sendKeys("Boat Speakers");
		WaitUtils.waitForVisibility(driver, suggestion).click();
	}
}
