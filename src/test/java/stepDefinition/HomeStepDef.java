package stepDefinition;

import fileReader.ExcelFileReader;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static org.assertj.core.api.Assertions.assertThat;


public class HomeStepDef {
    private static final Logger log = LogManager.getLogger(HomeStepDef.class);
    private final TestContest testContest;

    public HomeStepDef(TestContest testContest){
        this.testContest = testContest;
    }

    @Given("The user launches the website")
    public void launchingTheWebsite(){
        String url = testContest.getFileReaderManager().getPropertyFileReader().getProperty("url");
        log.info("The website url: {}", url);
        assertThat(testContest.getPageObjectManager().getHomePage().launchWebsite(url).equalsIgnoreCase("STORE")).isTrue();
    }


    @When("The user clicks on the {string} category")
    public void theUserClicksOnThePhonesCategory(String category) {
        testContest.getPageObjectManager().getHomePage().clickReqCategory(category);
    }

    @Then("The user collects all the item details to excel")
    public void theUserCollectsAllTheItemDetailsToExcel() {
        ExcelFileReader excelFileReader = testContest.getFileReaderManager().getExcelFileReader();
        testContest.getPageObjectManager().getHomePage().updateTheProductDetailsInExcel(excelFileReader);
    }

    @When("The user clicks on the highest price product on the list")
    public void theUserClicksOnTheHighestPriceProductOnTheList() {
        testContest.getPageObjectManager().getHomePage().clickOnTheHighestPriceProduct();
    }


    @And("the user closes the browser")
    public void theUserClosesTheBrowser() {
        testContest.getWebDriverManager().quitDriver();
    }
}
