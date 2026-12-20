package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
    protected WebDriver driver;
    public void browserlaunch()
    {
        System.out.println(">>> BROWSER LAUNCH");

        driver=new ChromeDriver();
        driver.manage().window().maximize();
    }
    public void openapplication() {
        driver.get("https://www.zepto.com/");
    }
    public void closeBroser()
    {
        System.out.println(">>> BROWSER CLOSE");

        if(driver!=null)
        {
            driver.quit();
        }
    }
}
