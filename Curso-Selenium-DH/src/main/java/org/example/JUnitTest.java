package org.example;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JUnitTest {

    private WebDriver driver;

    /* Etiqueta que sirve para setear los fitsture */
    /* Colocar todolo que necesitamos antes de que se ejecute el test */
    @Before

    public void setUp() {
        String patchChrome = "C:\\Users\\batur\\OneDrive\\Documentos\\chromedriver-win64\\chromedriver.exe";

        System.setProperty("webdriver.chrome.driver", patchChrome);

        driver = new ChromeDriver();

    }


    @Test
    public void TestFormFakeStore() {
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

        WebElement finalMassage = driver.findElement(By.xpath("//h4[text()='Thank you for sending your massage!']"));
        Assert.assertTrue(finalMassage.getText().contains("Thank you for sending your massage!"));//Verifica que tenga el mensage
        Assert.assertEquals("Thank you for sending your massage!", finalMassage.getText());//compara
    }
    /* Anadir otros test */
    @Test
    public void TestElementOnPage() {

        driver.navigate().to("https://blazedemo.com/");
        driver.findElement(By.name("fromPort"));
        driver.findElements(By.linkText("destination of the week! The Beach!"));
        driver.findElement(By.partialLinkText("destination of the week"));
        driver.findElement(By.className("form-inline"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
