package Navigation;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import static org.junit.jupiter.api.Assertions.*;


public class LoginTest {

    @Test
    public void validarPaginaLogin() {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com");

        WebElement botonform = driver.findElement(By.linkText("Form Authentication"));
        botonform.click();

        WebElement tituloLogin = driver.findElement(By.tagName("h2"));
        assertTrue(tituloLogin.isDisplayed(), "El título Login Page NO está visible");

        String textoTitulo = tituloLogin.getText();
        assertEquals("Login Page", textoTitulo, "El texto del título no es correcto");


        WebElement botonLogin = driver.findElement(By.id("login"));
        assertTrue(botonLogin.isDisplayed(), "El botón Login no está visible");

        driver.quit();
    }
}