package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By; // como buscar
import org.openqa.selenium.WebElement; //lo que encuentras

public class PrimerSeleniumTest {

    public static void main(String[] args) { // desde aqui se comienza a ejecutar

        WebDriverManager.chromedriver().setup();
        //1️⃣ Busca qué versión de Chrome tienes
        //2️⃣ Descarga el driver correcto
        //3️⃣ Lo configura para usarlo

        WebDriver driver = new ChromeDriver(); //esto es para que me deje usar el google

        driver.get("https://the-internet.herokuapp.com"); //ir a la url

        WebElement titulo = driver.findElement(By.tagName("h1")); //esto lo usa selenium para  usarlo con web element
        String textoTitulo = titulo.getText(); //👉 Aquí sacamos solo el texto visible
        //👉 Ya no es un elemento, es solo texto

        //📌 Con texto puedes: compara, validar, imprimir

        System.out.println(textoTitulo);

        if (textoTitulo.equals("Welcome to the-internet2")) {
            System.out.println("TÍTULO CORRECTO ✅");
        } else {
            System.out.println("TÍTULO INCORRECTO ❌");
        }

        WebElement botonAddRemove = driver.findElement(By.linkText("Add/Remove Elements"));
        botonAddRemove.click();

        WebElement tituloPagina = driver.findElement(By.tagName("h3"));
        String textoPagina = tituloPagina.getText();

        if (textoPagina.equals("Add/Remove Elements")) {
            System.out.println("CLICK FUNCIONÓ ✅");
        } else {
            System.out.println("CLICK FALLÓ ❌");
        }

        WebElement botonAdd = driver.findElement(By.xpath("//button[text()='Add Element']"));
        botonAdd.click();

        WebElement botonDelete = driver.findElement(By.className("added-manually"));

        if (botonDelete.isDisplayed()) {
            System.out.println("Botón Delete visible ✅");
        } else {
            System.out.println("Botón Delete NO visible ❌");
        }

        botonDelete.click();

        if (driver.findElements(By.className("added-manually")).isEmpty()) {
            System.out.println("Boton ya no aparece");
        } else {
            System.out.println("Boton aparece");
        }
        //driver.quit();
    }
}