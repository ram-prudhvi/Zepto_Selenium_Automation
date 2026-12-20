import Base.BaseClass;
import Page.HomePage;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomePageTest extends BaseClass {
    @BeforeMethod
    public void setup()
    {
        browserlaunch();
        openapplication();
    }
    @Test(priority = 2)
    public void productcheck() throws InterruptedException {
        HomePage home =new HomePage(driver);
        home.searchField("Amul Butter");
    }
    @Test(priority = 1)
    public void verifyHomePageTitle() {

        HomePage home = new HomePage(driver);

        String actualTitle = home.getPageTitle();

        System.out.println("Page Title: " + actualTitle);
        Assert.assertFalse(
                actualTitle.isEmpty(),
                "Page title is empty!"
        );
    }
    @AfterMethod
    public void teardown()
    {
        closeBroser();
    }

}
