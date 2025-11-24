package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navegacion {
    public static void main(String[] args) {
        String patchChrome = "C:\\Users\\batur\\OneDrive\\Documentos\\chromedriver-win64\\chromedriver.exe";

        System.setProperty("webdriver.chrome.driver", patchChrome);

        WebDriver driver = new ChromeDriver();

        driver.get("https://manuelledezma687.github.io/fake-store-dh/#formularios");

        driver.navigate().to("https://blazedemo.com/");
        driver.navigate().back();
        driver.navigate().forward();
        driver.quit();
    }
}
