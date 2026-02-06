package StepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.testng.Assert;
import Pages.homePage;  

public class HomePage {

    WebDriver driver;
    HomePage homePage;

    @Given("I navigate to the Amazon homepage")
    public void i_navigate_to_the_Amazon_homepage() {
        // Set up WebDriver
        System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");
        driver = new ChromeDriver();
        driver.get("https://www.amazon.com");
        homePage = new HomePage(driver);
    }

    @Then("I should see the title containing {string}")
    public void i_should_see_the_title_containing(String title) {
        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.contains(title), "Title does not contain " + title);
        driver.quit();
    }

    @Given("I am on the Amazon homepage")
    public void i_am_on_the_Amazon_homepage() {
        // This step can be combined with the first step or can be used if the page is already loaded
        driver.get("https://www.amazon.com");
        homePage = new HomePage(driver);
    }

    @Then("I should see the Amazon logo")
    public void i_should_see_the_Amazon_logo() {
        Assert.assertTrue(homePage.isLogoDisplayed(), "Amazon logo is not displayed");
    }

    @When("I enter {string} in the search bar")
    public void i_enter_in_the_search_bar(String searchTerm) {
        homePage.enterSearchTerm(searchTerm);
    }

    @When("I click the search button")
    public void i_click_the_search_button() {
        homePage.clickSearchButton();
    }

    @Then("I should see results related to {string}")
    public void i_should_see_results_related_to(String searchTerm) {
        Assert.assertTrue(homePage.isSearchResultsDisplayed(), "Search results are not displayed for " + searchTerm);
        driver.quit();
    }

    @When("I click the Sign In button")
    public void i_click_the_Sign_In_button() {
        homePage.clickSignInButton();
    }

    @Then("I should be redirected to the login page")
    public void i_should_be_redirected_to_the_login_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("signin"), "Sign In page was not opened");
        driver.quit();
    }

    @Then("I should see the following links in the footer: {string}")
    public void i_should_see_the_following_links_in_the_footer(String footerLinks) {
        String[] links = footerLinks.split(", ");
        for (String link : links) {
            Assert.assertTrue(homePage.isFooterLinkDisplayed(link), link + " is not displayed in the footer");
        }
        driver.quit();
    }

    @When("I search for {string}")
    public void i_search_for(String product) {
        homePage.searchForProduct(product);
    }

    @When("I click on a product")
    public void i_click_on_a_product() {
        homePage.clickOnProduct();
    }

    @When("I click Add to Cart")
    public void i_click_Add_to_Cart() {
        homePage.clickAddToCart();
    }

    @Then("I should see the cart count incremented")
    public void i_should_see_the_cart_count_incremented() {
        Assert.assertTrue(homePage.isCartCountIncreased(), "Cart count is not incremented");
        driver.quit();
    }
}
