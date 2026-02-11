package StepDefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;

import Pages.AmazonCartPage;
import Pages.AmazonHomePage;
import Pages.AmazonLoginPage;
import Pages.AmazonSearchResultPage;
import io.cucumber.java.en.*;
//import Pages.*;


public class AmazonShoppingSteps {
    WebDriver driver;
    AmazonHomePage amazonHomePage;
    AmazonSearchResultPage amazonSearchResultsPage;
    AmazonCartPage amazonCartPage;
    AmazonLoginPage amazonLoginPage;

    @Given("the user opens the browser and navigates to Amazon")
    public void the_user_opens_the_browser_and_navigates_to_amazon() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        options.addArguments("--disable-blink-features=AutomationControlled");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        driver.get("https://www.amazon.com");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        // Handle Amazon verification page if it appears
        try {
            WebElement continueBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='submit']"))
            );
            continueBtn.click();
            System.out.println("Amazon verification page handled.");
        } catch (Exception e) {
            System.out.println("No verification page appeared.");
        }

        amazonHomePage = new AmazonHomePage(driver);
    }

    @When("the user searches for a phone")
    public void the_user_searches_for_a_phone() throws InterruptedException  {
        amazonHomePage.searchFor("phone");
        amazonSearchResultsPage = new AmazonSearchResultPage(driver);
    }

    @And("applies filters for price range and brands")
    public void applies_filters_for_price_range_and_brands() throws InterruptedException {
        amazonSearchResultsPage.sortByPriceHighToLow();
    }

    @And("selects the first two products")
    public void selects_the_first_two_products() throws InterruptedException {
        amazonSearchResultsPage.addSamsungGalaxyZFold7ToCart();
        
    }

    @And("adds the products to the cart")
    public void adds_the_products_to_the_cart() {
       System.out.println("Product added to the cart");
    	
    }

    @Then("the user proceeds to the cart and continues to buy")
    public void the_user_proceeds_to_the_cart_and_continues_to_buy() throws InterruptedException {
        amazonCartPage = new AmazonCartPage(driver);
        amazonCartPage.proceedToCheckout();
    }

    @When("the user enters invalid login credentials")
    public void the_user_enters_invalid_login_credentials() throws InterruptedException {
        amazonLoginPage = new AmazonLoginPage(driver);
         
        driver.quit();
        
       // amazonLoginPage.enterPhoneNumberAndContinue("1234567890");
        
        //amazonLoginPage.proceedToCreateAccountIfNewUser(); 
        
       // amazonLoginPage.enterPasswordAndSignIn("wrongPassword"); 
        
       // String errorMessage = amazonLoginPage.getErrorMessage(); 
        //System.out.println("Error Message: " + errorMessage); 
    }


   /* @Then("an error message should be displayed")
    public void an_error_message_should_be_displayed()throws InterruptedException {
        String errorMessage = amazonLoginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("There was a problem"));
        driver.quit();
    }*/
}
