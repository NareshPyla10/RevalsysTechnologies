package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class HeaderPage extends BasePage {
    private WebDriverWait headerPageWait;

    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(HeaderPage.class);

    public HeaderPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        headerPageWait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Override
    public boolean waitForPageLoad() {
        return headerPageWait.until(ExpectedConditions.visibilityOf(headerElement)).isDisplayed();
    }


    @FindBy(css = "div[class='container']")
    private WebElement headerElement;

    @FindBy(xpath = "//a[contains(text(),'Home')]")
    private WebElement home;

    @FindBy(xpath = "//a[contains(text(),'Contact')]")
    private WebElement contact;

    @FindBy(xpath = "//a[contains(text(),'About us')]")
    private WebElement aboutUs;

    @FindBy(xpath = "//a[contains(text(),'Cart')]")
    private WebElement cart;

    @FindBy(xpath = "//a[contains(text(),'Log in')]")
    private WebElement login;

    @FindBy(xpath = "//a[contains(text(),'Sign up')]")
    private WebElement signup;

    public void clickOnTheHeaderElement(String page) {

        switch (page.toLowerCase().trim()) {

            case "home":
                getWebClickCommands().clickElement(home);
                break;

            case "contact":
                getWebClickCommands().clickElement(contact);
                break;

            case "aboutus":
                getWebClickCommands().clickElement(aboutUs);
                break;

            case "cart":
                getWebClickCommands().clickElement(cart);
                break;

            case "login":
                getWebClickCommands().clickElement(login);
                break;

            case "signup":
                getWebClickCommands().clickElement(signup);
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid page name provided: " + page
                );
        }


    }
}
