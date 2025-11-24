package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BlazeElement {
    public static void main(String[] args) {
        String patchChrome = "C:\\Users\\batur\\OneDrive\\Documentos\\chromedriver-win64\\chromedriver.exe";

        System.setProperty("webdriver.chrome.driver", patchChrome);

        WebDriver driver = new ChromeDriver();

        driver.get("https://manuelledezma687.github.io/fake-store-dh/#formularios");

        driver.navigate().to("https://blazedemo.com/");
        driver.findElement(By.name("fromPort"));
        driver.findElements(By.linkText("destination of the week! The Beach!"));
        driver.findElement(By.partialLinkText("destination of the week"));
        driver.findElement(By.className("from-inline"));
        driver.quit();
    }
}
