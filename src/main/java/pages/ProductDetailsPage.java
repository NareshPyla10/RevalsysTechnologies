package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;



public class ProductDetailsPage extends BasePage{
    private WebDriverWait productDetailsPageWait;

    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(ProductDetailsPage.class);

    public ProductDetailsPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
        productDetailsPageWait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Override
    public boolean waitForPageLoad() {
        return productDetailsPageWait.until(ExpectedConditions.visibilityOf(cartButton)).isDisplayed();
    }


    @FindBy(className = "product-image")
    private WebElement productImage;

    @FindBy(css = "h2[class='name']")
    private WebElement productName;

    @FindBy(css = "h3[class='price-container']")
    private WebElement productPrice;

    @FindBy(xpath = "//strong[text()='Product description']/following-sibling::p")
    private WebElement productDescription;

    @FindBy(xpath = "//a[text()='Add to cart']")
    private WebElement cartButton;

    public boolean isProductImageDisplayed(){
        try{
            logger.info("Verifying the product image");
            return productDetailsPageWait.until(ExpectedConditions.visibilityOf(productImage)).isDisplayed();
        }catch (Exception e){
            logger.error("Error occurred in verifying the product image");
            return false;
        }
    }

    public boolean isProductNameDisplayed(String reqName){
        try{
            logger.info("Verifying the product name: {}", reqName);
            String productName = getWebTextCommands().getText(this.productName);
            logger.info("Product name on details page: {}", productName);
            return productName.equalsIgnoreCase(reqName);
        }catch (Exception e){
            logger.error("Error occurred in verifying the product name: "+ reqName);
            return false;
        }
    }

    public boolean isProductDescriptionDisplayed(){
        try{
            logger.info("Verifying the product description");
            return productDetailsPageWait.until(ExpectedConditions.visibilityOf(productDescription)).isDisplayed();
        }catch (Exception e){
            logger.error("Error occurred in verifying the product description");
            return false;
        }
    }

    public boolean isAddToCartButtonDisplayed(){
        try{
            logger.info("Verifying the Add To Cart button display");
            return productDetailsPageWait.until(driver -> cartButton.isDisplayed());
        }catch (Exception e){
            logger.error("Error occurred in verifying the Add To Cart button");
            return false;
        }
    }

    public void clickOnAddToCartButton(){
        getWebVerifyCommands().verifyElementIsDisplayed(cartButton);
        getWebClickCommands().clickElement(cartButton);
    }

    public void acceptProductAddedAlert(){
        getWebWaitCommands().waitForAlertToBePresent(2000);
        getWebAlertCommands().acceptSimpleAlert();
    }


}
