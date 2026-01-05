package LifeCycle;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class BeforeAfterTest {

    WebDriver driver;
    WebDriverWait wait;


    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com");
    }

    @Test
    void validarPaginaLogin() {

        WebElement botonform = wait.until(ExpectedConditions.elementToBeClickable(
                (By.linkText("Form Authentication"))));
        botonform.click();

        WebElement TituloLog = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h2")));

        assertTrue(TituloLog.isDisplayed(), "El título Login Page está visible");

    }

    @AfterEach
    void tearDown (){
        driver.quit();
    }
}