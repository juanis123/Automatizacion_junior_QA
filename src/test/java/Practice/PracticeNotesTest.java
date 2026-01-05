package Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By; // como buscar
import org.openqa.selenium.WebElement; //lo que encuentras

public class PracticeNotesTest {

    public static void main(String[] args) { // desde aqui se comienza a ejecutar

        WebDriverManager.chromedriver().setup();
        //1️⃣ Busca qué versión de Chrome tienes
        //2️⃣ Descarga el driver correcto
        //3️⃣ Lo configura para usarlo

        WebDriver driver = new ChromeDriver(); //esto es para que me deje usar el google

        driver.get("https://the-internet.herokuapp.com"); //ir a la url

        WebElement botonform = driver.findElement(By.linkText("Form Authentication"));
        botonform.click();

        WebElement tituloLogin = driver.findElement(By.tagName("h2"));
        String textoPagina = tituloLogin.getText();

        if (tituloLogin.isDisplayed()) {
            System.out.println("titulo FUNCIONÓ ✅");
        } else {
            System.out.println("CLICK FALLÓ ❌");
        }

        WebElement botonlogin = driver.findElement(By.id("login"));

        if (botonlogin.isDisplayed()) {
            System.out.println("boton login FUNCIONÓ ✅");
        } else {
            System.out.println("CLICK FALLÓ ❌");
        }
    }
}