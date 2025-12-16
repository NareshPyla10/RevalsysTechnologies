package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class PlaceOrderFormPage extends BasePage {
    private WebDriverWait placeOrderFormPageWait;

    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(PlaceOrderFormPage.class);

    public PlaceOrderFormPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        placeOrderFormPageWait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Override
    public boolean waitForPageLoad() {
        return placeOrderFormPageWait.until(driver -> placeOrderFormHeader.isDisplayed());
    }

    @FindBy(id = "orderModalLabel")
    private WebElement placeOrderFormHeader;

    @FindBy(id = "name")
    private WebElement cartNameInput;

    @FindBy(id = "country")
    private WebElement cartCountryInput;

    @FindBy(id = "city")
    private WebElement cartCityInput;

    @FindBy(id = "card")
    private WebElement cartCreditCardInput;

    @FindBy(id = "month")
    private WebElement cartMonthInput;

    @FindBy(id = "year")
    private WebElement cartYearInput;

    @FindBy(id = "//button[text()='Purchase']/preceding-sibling::button")
    private WebElement placeOrderFormCloseButton;

    @FindBy(xpath = "//button[text()='Purchase']")
    private WebElement purchaseButton;

    @FindBy(xpath = "//div[contains(@class,'sweet-alert')]")
    private WebElement orderConfirmation;

    @FindBy(xpath = "//button[text()='OK']")
    private WebElement okButton;

    public void enterDetails(String name,String country,String city, String creditCard ,String month,String year){
        getWebWaitCommands().waitFor(5000);
        placeOrderFormPageWait.until(ExpectedConditions.visibilityOf(cartNameInput)).isDisplayed();
        cartNameInput.sendKeys(name);
        cartCountryInput.sendKeys(country);
        cartCityInput.sendKeys(city);
        cartCreditCardInput.sendKeys(creditCard);
        cartMonthInput.sendKeys(month);
        cartYearInput.sendKeys(year);
    }

    public boolean isPurchaseButtonDisplayed(){
        return getWebVerifyCommands().verifyElementIsDisplayed(purchaseButton);
    }

    public void clickOnPurchase(){
        getWebClickCommands().clickElement(purchaseButton);
    }

    public boolean isCloseButtonDisplayed(){
        return getWebVerifyCommands().verifyElementIsDisplayed(placeOrderFormCloseButton);
    }

    public void closePlaceOrderForm(){
        getWebClickCommands().clickElement(placeOrderFormCloseButton);
    }

    public boolean isOrderConfirmationDisplayed(){
        try {
            logger.info("Verifying the order confirmation");
            return placeOrderFormPageWait.until(driver -> orderConfirmation.isDisplayed() );
        }catch (Exception e){
            logger.error(e.getMessage());
            return false;
        }
    }

    public void acknowledgeOrderConfirmation(){
        getWebClickCommands().clickElement(okButton);
    }



}
