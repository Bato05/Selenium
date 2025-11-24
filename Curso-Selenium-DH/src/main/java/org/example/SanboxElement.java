package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SanboxElement {
    public static void main(String[] args) {
        String patchChrome = "C:\\Users\\batur\\OneDrive\\Documentos\\chromedriver-win64\\chromedriver.exe";

        System.setProperty("webdriver.chrome.driver", patchChrome);

        WebDriver driver = new ChromeDriver();

        driver.get("https://manuelledezma687.github.io/fake-store-dh/#formularios");
        driver.findElement(By.xpath("//input[@id='nombre']"));
        driver.findElement(By.cssSelector("img.img-fluid"));
        driver.findElement(By.xpath("//*[text()='Web Store Digital House members]"));
        driver.quit();
    }
}
