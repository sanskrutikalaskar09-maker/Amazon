package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;

public class AmazonCartPage {
    private WebDriver driver;

    private By cartButton = By.id("nav-cart");
    private By proceedToCheckoutButton = By.name("proceedToRetailCheckout");

    public AmazonCartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void proceedToCheckout() throws InterruptedException {
        driver.findElement(cartButton).click();
        Thread.sleep(2000);
        driver.findElement(proceedToCheckoutButton).click();
        Thread.sleep(2000);
    }
}
