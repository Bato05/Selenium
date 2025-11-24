package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EsperasImplicitas {
    public static void main(String[] args) {
        String patchChrome = "C:\\Users\\batur\\OneDrive\\Documentos\\chromedriver-win64\\chromedriver.exe";

        System.setProperty("webdriver.chrome.driver", patchChrome);

        WebDriver driver = new ChromeDriver();

        driver.get("https://blazedemo.com/");



        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(15));

        driver.findElement(By.className("fromPort"));


        driver.quit();
    }
}
