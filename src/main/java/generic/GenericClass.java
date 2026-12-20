package generic;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GenericClass {
    WebDriver driver;
    public GenericClass(WebDriver driver)
    {
        this.driver=driver;
    }
    public void clickElement(By locator)
    {
        driver.findElement(locator).click();
    }
    public void enterText(By locator,String value)
    {
        driver.findElement(locator).sendKeys(value);
    }
    public String gettext(By locator)
    {
        return driver.findElement(locator).getText();
    }
    public void pressEnter(By locator) {
        driver.findElement(locator).sendKeys(Keys.ENTER);
    }
    public void waitForElement(By locator) {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
