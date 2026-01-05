package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;

public class AmazonHomePage {

    private Page page;

    private String searchBox = "#twotabsearchtextbox";
    private String suggestionItems = ".s-suggestion[role='button']";
    private String productLinks = "a[href*='/dp/']";
    private String addToCartBtn = "#add-to-cart-button";

    public AmazonHomePage(Page page) {
        this.page = page;
    }

    public void openAmazon() {
        page.navigate("https://www.amazon.com");
    }

    public void handleContinue() {
        Locator continueBtn = page.locator("text=Continue");
        if (continueBtn.isVisible()) {
            continueBtn.click();
        }
    }

    public void searchProduct(String product) {
        page.locator(searchBox).fill(product);
    }

    public void selectSuggestion(String text) {
        page.waitForSelector("#sac-autocomplete-results-container");

        page.locator(suggestionItems)
            .filter(new Locator.FilterOptions().setHasText(text))
            .first()
            .click();

        // VERY IMPORTANT: wait for search results page
        page.waitForLoadState();
    }

    public Page clickFirstProduct() {

        // WAIT FOR PRODUCTS TO LOAD
        page.waitForSelector(productLinks);

        int pagesBefore = page.context().pages().size();

        page.locator(productLinks).first().click();

        page.waitForLoadState();

        // Handle new tab if opened
        if (page.context().pages().size() > pagesBefore) {
            Page productPage =
                page.context().pages().get(page.context().pages().size() - 1);
            productPage.waitForLoadState();
            return productPage;
        }

        return page;
    }
/*
    public void addToCart(Page productPage) {
        productPage.waitForSelector(addToCartBtn);
        productPage.locator(addToCartBtn).click();
    }
    */
}
