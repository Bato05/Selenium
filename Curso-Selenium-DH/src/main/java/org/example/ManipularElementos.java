package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ManipularElementos {
    public static void main(String[] args) {
        String patchChrome = "C:\\Users\\batur\\OneDrive\\Documentos\\chromedriver-win64\\chromedriver.exe";

        System.setProperty("webdriver.chrome.driver", patchChrome);

        WebDriver driver = new ChromeDriver();

        driver.get("https://manuelledezma687.github.io/fake-store-dh/#formularios");

        //como Java es un lenguaje tipado es necesario declara un tipo de variable
        //a traves de instanciar el WebElement por name ingresar datos
        WebElement name = driver.findElement(By.xpath("//input[@id='nombre']"));
        name.sendKeys("Manuel Ledezma");
        WebElement age = driver.findElement(By.xpath("//input[@id='edad']"));
        age.sendKeys("20");
        WebElement phone = driver.findElement(By.xpath("//input[@id='telefono']"));
        phone.sendKeys("23476532");
        WebElement email = driver.findElement(By.xpath("//input[@id='email']"));
        email.sendKeys("btr@gmail.com");
        WebElement comments = driver.findElement(By.xpath("//textarea[@id='comentarios']"));
        comments.sendKeys("Esto es un comentario");
        WebElement city = driver.findElement(By.xpath("//input[@id='ciudad']"));
        city.sendKeys("Buenos Aires");

        comments.clear();
        comments.sendKeys("Este es un comentario editado");
        WebElement sendButton = driver.findElement(By.xpath("//button[text()='Send']"));
        sendButton.click();
        driver.quit();

    }
}
