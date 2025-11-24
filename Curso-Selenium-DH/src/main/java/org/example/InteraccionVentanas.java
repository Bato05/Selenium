package org.example;

import org.openqa.selenium.By; //se usa para localizar elementos de la web
import org.openqa.selenium.WebDriver;//interfaz principal para controlar el navegador
import org.openqa.selenium.chrome.ChromeDriver;//clase específica para interactuar con el navegador Chrome.

public class InteraccionVentanas {
    public static void main(String[] args) {
        String patchChrome = "C:\\Users\\batur\\OneDrive\\Documentos\\chromedriver-win64\\chromedriver.exe";

        System.setProperty("webdriver.chrome.driver", patchChrome);

        WebDriver driver = new ChromeDriver();

        //Apertura y Navegación en la Primera Ventana
        driver.get("https://blazedemo.com/");

        //Apertura y Cambio a una Nueva Ventana
        ((ChromeDriver) driver).executeScript("window.open()");
        ((ChromeDriver) driver).switchTo().window(driver.getWindowHandles().toArray()[1].toString());
        driver.get("https://www.google.com/");

        //Volver a la Primera Ventana y Cierre
        ((ChromeDriver) driver).switchTo().window(driver.getWindowHandles().toArray()[0].toString());
        driver.quit();
    }
}
