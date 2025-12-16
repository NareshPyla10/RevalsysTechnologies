package webCore;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WebClickCommands {
    private static final Logger log = LogManager.getLogger(WebClickCommands.class);
    WebDriver driver;

    public WebClickCommands(WebDriver driver) {
        this.driver = driver;
    }

    public void clickElement(WebElement element) {
        try {
            log.info("Clicking the element: {}", element);
            element.click();
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new RuntimeException("unable to click element : " + element);
        }
    }

    public void clickElement(By byElement) {
        try {
            log.info("Clicking the element: {}", byElement);
           driver.findElement(byElement).click();
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new RuntimeException("unable to click element : " + byElement);
        }
    }

    public void submit(WebElement element) {
        try {
            log.info("Clicking the element: {}", element);
            element.submit();
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new RuntimeException("unable to submit element : " + element);
        }
    }

    public void submit(By byElement) {
        try { log.info("Clicking the element: {}", byElement);

            driver.findElement(byElement).submit();
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new RuntimeException("unable to submit element : " + byElement);
        }
    }

}