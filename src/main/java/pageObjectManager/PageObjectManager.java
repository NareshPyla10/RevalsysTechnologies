package pageObjectManager;

import org.openqa.selenium.WebDriver;
import pages.*;

public class PageObjectManager {
    WebDriver driver;
    private HomePage homePage;
    private CartPage cartPage;
    private ProductDetailsPage productDetailsPage;
    private HeaderPage headerPage;
    private PlaceOrderFormPage placeOrderFormPage;

    public PageObjectManager(WebDriver driver){
        this.driver = driver;
    }

    public HomePage getHomePage(){
        return (homePage == null) ? homePage = new HomePage(driver) : homePage;
    }

    public HeaderPage getHeaderPage(){
        return (headerPage == null) ? headerPage = new HeaderPage(driver) : headerPage ;
    }

    public ProductDetailsPage getProductDetailsPage(){
        return (productDetailsPage == null) ? productDetailsPage = new ProductDetailsPage(driver) : productDetailsPage;
    }

    public CartPage getCartPage(){
        return (cartPage == null) ? cartPage = new CartPage(driver) : cartPage;
    }

    public PlaceOrderFormPage getPlaceOrderFormPage() {
        return (placeOrderFormPage == null) ? placeOrderFormPage = new PlaceOrderFormPage(driver) : placeOrderFormPage;
    }
}
