package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class homePage {

    WebDriver driver;

    private By searchBox = By.id("twotabsearchtextbox");
    private By searchButton = By.id("nav-search-submit-button");
    private By signInButton = By.id("nav-link-accountList");
    private By amazonLogo = By.id("nav-logo-sprites");
    private By footerLinks = By.xpath("//div[@class='navFooterLinkCol']//a");
    private By cartCount = By.id("nav-cart-count");

    public homePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLogoDisplayed() {
        WebElement logo = driver.findElement(amazonLogo);
        return logo.isDisplayed();
    }

    public void enterSearchTerm(String searchTerm) {
        WebElement searchInput = driver.findElement(searchBox);
        searchInput.sendKeys(searchTerm);
    }

    public void clickSearchButton() {
        WebElement searchBtn = driver.findElement(searchButton);
        searchBtn.click();
    }

    public boolean isSearchResultsDisplayed() {
        return driver.getTitle().contains("Amazon.com : ");
    }

    public void clickSignInButton() {
        WebElement signInBtn = driver.findElement(signInButton);
        signInBtn.click();
    }

    public boolean isFooterLinkDisplayed(String linkText) {
        return driver.findElements(By.linkText(linkText)).size() > 0;
    }

    public void searchForProduct(String product) {
        enterSearchTerm(product);
        clickSearchButton();
    }

    public void clickOnProduct() {
        WebElement product = driver.findElement(By.cssSelector(".s-main-slot .s-result-item"));
        product.click();
    }

    public void clickAddToCart() {
        WebElement addToCartButton = driver.findElement(By.id("add-to-cart-button"));
        addToCartButton.click();
    }

    public boolean isCartCountIncreased() {
        int countBefore = Integer.parseInt(driver.findElement(cartCount).getText());
        clickAddToCart();
        int countAfter = Integer.parseInt(driver.findElement(cartCount).getText());
        return countAfter > countBefore;
    }
}
