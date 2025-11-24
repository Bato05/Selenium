package org.example;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EsperasExplicitas {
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

        /*Esperas explicitas*/
        comments.sendKeys("Hola");

        WebElement sendButton = driver.findElement(By.xpath("//button[text()='Send']"));
        sendButton.click();

        /*Se hace una instancia de WebDriverWait para poder delimitar en duracion de segundos una espera hacia un elemento */
        /* espera 5 segundos, no son necesarios los 5 segundos*/
        /* si lo encuentra antes de los 5 segundos pasa a la siguiente linea de codigo*/
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//h4[text('Thank you for sending your massage!')]")));
        driver.navigate().back();
        /* Cuando se regresa a la pagina anterior, espera al boton de submit*/
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Send']")));
        /* En caso de no encontrar a ninguno de los 2, en la consola muestra el error de que el test no consiguio el ok*/
        driver.quit();

    }
}
