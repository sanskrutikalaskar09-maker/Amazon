package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class AmazonSearchResultPage {
    private WebDriver driver;

    private By sortByDropdown = By.id("s-result-sort-select"); 
    private By priceHighToLowOption = By.xpath("//option[@value='price-desc-rank']"); 

    private By samsungGalaxyZFold7Link = By.xpath("//span[contains(text(),'Samsung Galaxy Z Fold7 SM-F966U 1 TB Smartphone - 8\" Flexible Folding Screen Dynamic AMOLED 2X QXGA+ 2184 x 1968 - Octa-core (OryonDual-core (2 Core) 4.47 GHz + Oryon Hexa-core (6 Core) 3.53 GHz')]");

    private By addToCartButton = By.xpath("//input[@id='add-to-cart-button']"); 

    public AmazonSearchResultPage(WebDriver driver) {
        this.driver = driver;
    }

    public void sortByPriceHighToLow() throws InterruptedException {
  
        WebElement dropdown = driver.findElement(sortByDropdown);
        Select select = new Select(dropdown);
        select.selectByValue("price-desc-rank"); 
        Thread.sleep(3000); 
    }

    public void addSamsungGalaxyZFold7ToCart() throws InterruptedException {
      
        driver.findElement(samsungGalaxyZFold7Link).click();
        Thread.sleep(3000); 

        driver.findElement(addToCartButton).click();
        Thread.sleep(3000); 
    }
}
