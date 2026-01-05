package tests;

import base.PlaywrightFactory;
import pages.AmazonHomePage;
import com.microsoft.playwright.Page;

public class AmazonTest {

    public static void main(String[] args) {

        PlaywrightFactory factory = new PlaywrightFactory();
        Page page = factory.initBrowser();

        AmazonHomePage amazon = new AmazonHomePage(page);

        amazon.openAmazon();
        amazon.handleContinue();
        amazon.searchProduct("iphone");
        amazon.selectSuggestion("iphone 17");

        Page productPage = amazon.clickFirstProduct();
//        amazon.addToCart(productPage);
    }
}
