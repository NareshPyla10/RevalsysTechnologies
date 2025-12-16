package stepDefinition;

import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static org.assertj.core.api.Assertions.assertThat;


public class ProductDetailsStepDef {
    private static final Logger log = LogManager.getLogger(ProductDetailsStepDef.class);
    private final TestContest testContest;

    public ProductDetailsStepDef(TestContest testContest){
        this.testContest = testContest;
    }

    @When("The user adds the product to the cart")
    public void theUserAddsTheProductToTheCart(){
        assertThat(testContest.getPageObjectManager().getProductDetailsPage().waitForPageLoad()).isTrue();
        assertThat(testContest.getPageObjectManager().getProductDetailsPage().isProductImageDisplayed()).isTrue();
        assertThat(testContest.getPageObjectManager().getProductDetailsPage().isProductNameDisplayed(testContest.getPageObjectManager().getHomePage().selectedProductName)).isTrue();
        testContest.getPageObjectManager().getProductDetailsPage().clickOnAddToCartButton();
        testContest.getPageObjectManager().getProductDetailsPage().acceptProductAddedAlert();
    }

}
