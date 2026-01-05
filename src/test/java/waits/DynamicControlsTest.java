package waits;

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

public class DynamicControlsTest {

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
    void validarDynamiccontrols() {

        WebElement botonDynamic = wait.until(ExpectedConditions.elementToBeClickable(
                (By.linkText("Dynamic Controls"))));
        botonDynamic.click();

        WebElement checkbox1 = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.id("checkbox"))); //visivilizar checkbox
        assertTrue(checkbox1.isDisplayed(), "El check está visible");

        WebElement buttonremove = wait.until(ExpectedConditions.elementToBeClickable
                (By.xpath("//button[text()='Remove']"))); //hacer click remove
        buttonremove.click();

        WebElement tittlegone = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
        assertEquals("It's gone !", tittlegone.getText());

        boolean checkbye = wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("checkbox")));
        assertTrue(checkbye, "El check ya no esta visible");


    }

    @AfterEach
    void tearDown (){
        driver.quit();
    }
}
