package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AmazonLoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By phoneNumberField = By.id("ap_phone_number");
    private By continueButton = By.id("continue");
    private By newToAmazonMessage = By.xpath("//div[contains(text(),'Looks like you are new to Amazon')]");
    private By proceedToCreateAccountButton = By.xpath("//a[@id='createAccountSubmit']");
    
    public AmazonLoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterPhoneNumberAndContinue(String phoneNumber) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneNumberField)).sendKeys(phoneNumber);
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public void proceedToCreateAccountIfNewUser() {
        try {
            WebElement newToAmazonMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(newToAmazonMessage));
            if (newToAmazonMessageElement.isDisplayed()) {
                System.out.println("User is new to Amazon, proceeding to create an account.");
                WebElement proceedButton = wait.until(ExpectedConditions.elementToBeClickable(proceedToCreateAccountButton));
                proceedButton.click();
            }
        } catch (Exception e) {
            System.out.println("No new user message displayed.");
        }
    }
}
