package stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static org.assertj.core.api.Assertions.assertThat;


public class CartStepDef {
    private static final Logger log = LogManager.getLogger(CartStepDef.class);
    private final TestContest testContest;

    public CartStepDef(TestContest testContest){
        this.testContest = testContest;
    }

    @Given("The user is on the cart page")
    public void theUserIsOnTheCartPage(){
        assertThat(testContest.getPageObjectManager().getCartPage().waitForPageLoad()).isTrue();
    }

    @And("The user verifies the product on cart page")
    public void theUserVerifiesTheProductOnCartPage() {
        String productName = testContest.getPageObjectManager().getHomePage().selectedProductName;
        log.info("Verifying the product {}", productName);
        assertThat(testContest.getPageObjectManager().getCartPage().isProductDisplayedOnCartPage(productName)).isTrue();
    }

    @And("The user purchases the product")
    public void theUserPurchasesTheProduct() {
        testContest.getPageObjectManager().getCartPage().clickingPlaceOrderButton();
        testContest.getPageObjectManager().getPlaceOrderFormPage().enterDetails("Lakshay", "India", "Vijayawada", "1234567890123456", "august", "2025");
        testContest.getPageObjectManager().getPlaceOrderFormPage().clickOnPurchase();
    }

    @Then("the user view the order confirmation")
    public void theUserViewTheOrderConfirmation() {
        assertThat(testContest.getPageObjectManager().getPlaceOrderFormPage().isOrderConfirmationDisplayed()).isTrue();
        testContest.getPageObjectManager().getPlaceOrderFormPage().acknowledgeOrderConfirmation();
    }
}
