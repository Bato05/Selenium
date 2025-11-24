package org.example;

import java.time.Duration;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Alertas {
    public static void main(String[] args) {
        String patchChrome = "C:\\Users\\batur\\OneDrive\\Documentos\\chromedriver-win64\\chromedriver.exe";

        System.setProperty("webdriver.chrome.driver", patchChrome);

        WebDriver driver = new ChromeDriver();
        driver.get("https://manuelledezma687.github.io/fake-store-dh/#formularios");

        /*ALERTAS Y POP-UPS*/

        WebElement clickOnAlert = driver.findElement(By.xpath("//button[text('View Detalles')]"));
        clickOnAlert.click();

        Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        alert.accept();

        String text = alert.getText();

        System.out.println(text);


        driver.quit();
    }
}
