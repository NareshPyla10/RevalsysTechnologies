package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;



public class CartPage extends BasePage{

    private WebDriverWait cartPageWait;


    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(CartPage.class);

    public CartPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
        cartPageWait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Override
    public boolean waitForPageLoad() {
        return cartPageWait.until(ExpectedConditions.visibilityOf(productsHeaderLabel)).isDisplayed();
    }

    @FindBy(xpath = "//h2[text()='Products']")
    private WebElement productsHeaderLabel;

    @FindBy(xpath = "//button[text()='Place Order']")
    private WebElement placeOrderButton;


    private String getProductName(String name){
        return "//td[text()='"+name+"']";
    }

    public boolean isProductDisplayedOnCartPage(String productName){
        try {
            logger.info("Verifying the product {} is displayed", productName);
            return cartPageWait.until(driver ->  driver.findElement(By.xpath(getProductName(productName))).isDisplayed());
        }catch (Exception e){
           logger.error(e.getMessage());
           return false;
        }
    }

    public void clickingPlaceOrderButton(){
        cartPageWait.until(ExpectedConditions.visibilityOf(placeOrderButton)).isDisplayed();
        getWebClickCommands().clickElement(placeOrderButton);
    }

}
