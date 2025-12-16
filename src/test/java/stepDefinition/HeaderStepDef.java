package stepDefinition;

import io.cucumber.java.en.Given;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static org.assertj.core.api.Assertions.assertThat;


public class HeaderStepDef {
    private static final Logger log = LogManager.getLogger(HeaderStepDef.class);
    private final TestContest testContest;

    public HeaderStepDef(TestContest testContest){
        this.testContest = testContest;
    }

    @Given("The user navigates to the {string} page")
    public void theUserNavigatesToThePage(String page){
        assertThat(testContest.getPageObjectManager().getHeaderPage().waitForPageLoad()).isTrue();
       testContest.getPageObjectManager().getHeaderPage().clickOnTheHeaderElement(page);
    }

}
