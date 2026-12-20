package Page;

import generic.GenericClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    WebDriver driver;
    GenericClass generic;
    public HomePage(WebDriver driver){
        this.driver=driver;
        generic=new GenericClass(driver);
    }
    WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(20));
    By searchBox=By.cssSelector("[data-testid='search-bar-icon']");;
    By searchInput= By.cssSelector("input[placeholder='Search for over 70,000 products']");
    public void searchField(String productName) throws InterruptedException {
        generic.waitForElement(searchBox);
        generic.clickElement(searchBox);
        generic.waitForElement(searchInput);
        generic.enterText(searchInput,productName);
        generic.waitForElement(searchInput);
        generic.pressEnter(searchInput);
    }
    public String getPageTitle()
    {
        wait.until(webDriver ->
                !webDriver.getTitle().trim().isEmpty()
        );

        return driver.getTitle();
    }
}
