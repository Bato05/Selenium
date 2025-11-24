package stepts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fixtures {

    private static WebDriver driver;

    public static void setUpClass() {
        String patchChrome = "C:\\Users\\batur\\OneDrive\\Documentos\\chromedriver-win64\\chromedriver.exe";

        System.setProperty("webdriver.chrome.driver", patchChrome);

        driver = new ChromeDriver();

    }

    public static WebDriver getDriver() {
        if(driver == null){
            throw new IllegalAccessError("WebDriver is not initialized. Call setUpClass() first.");
        }
        return driver;
    }

    public static void tearDownClass() {
        driver.quit();
    }
}
