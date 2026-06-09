package com.sdet.AmazonReal.tests;

import org.testng.annotations.Listeners;

import org.testng.annotations.Test;

import com.sdet.AmazonReal.base.BaseTest;
import com.sdet.AmazonReal.pages.CartPage;
import com.sdet.AmazonReal.pages.CheckoutPage;
import com.sdet.AmazonReal.pages.HomePage;
import com.sdet.AmazonReal.pages.ProductPage;
import com.sdet.AmazonReal.pages.SearchResultsPage;
import com.sdet.AmazonReal.utils.ListenerClass;
import com.sdet.AmazonReal.utils.RetryAnalyzer;

//@Listeners({ AllureTestNg.class })
@Listeners({ListenerClass.class})
public class AmazonTest extends BaseTest {

	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void testShoppingFlow() {

		HomePage home = new HomePage(driver);
		home.searchProduct();

		SearchResultsPage results = new SearchResultsPage(driver);
		results.selectProduct();

		ProductPage product = new ProductPage(driver);
		product.addToCart();

		CartPage cart = new CartPage(driver);
		cart.goToCart();
		cart.proceedCheckout();

		CheckoutPage checkout = new CheckoutPage(driver);
		checkout.enterEmail("");
	}

}
