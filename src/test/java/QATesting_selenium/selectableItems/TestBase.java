package QATesting_selenium.selectableItems;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public abstract class TestBase {

    protected static final String BASE_URL = "https://demoqa.com";

    protected WebDriver driver;

    protected abstract String getPath();

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.get(BASE_URL + getPath());
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
