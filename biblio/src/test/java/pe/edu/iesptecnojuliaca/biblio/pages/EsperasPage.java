package pe.edu.iesptecnojuliaca.biblio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EsperasPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String URL = "http://localhost:8080/esperas.html";

    // Localizadores
    private final By inputBuscar = By.id("txtBuscar");
    private final By btnBuscar = By.id("btnBuscar");
    private final By textoResultado = By.id("resultado");
    private final By btnPreparar = By.id("btnPreparar");
    private final By btnReservar = By.id("btnReservar");
    private final By mensajeReserva = By.id("mensajeReserva");
    private final By btnCatalogo = By.id("btnCatalogo");
    private final By textoCargando = By.id("cargando");
    private final By estadoCatalogo = By.id("estadoCatalogo");

    public EsperasPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void abrir() {
        driver.get(URL);
    }

    public String buscarLibroConEspera(String titulo) {
        WebElement caja = driver.findElement(inputBuscar);
        caja.clear();
        caja.sendKeys(titulo);
        driver.findElement(btnBuscar).click();

        // Espera explícita a que aparezca el elemento visible (Guía 11)
        WebElement resultado = wait.until(ExpectedConditions.visibilityOfElementLocated(textoResultado));
        return resultado.getText();
    }

    public String prepararYReservarConEspera() {
        driver.findElement(btnPreparar).click();

        // Espera explícita a que el botón se habilite y sea clickeable (Guía 11)
        WebElement reservar = wait.until(ExpectedConditions.elementToBeClickable(btnReservar));
        reservar.click();

        return driver.findElement(mensajeReserva).getText();
    }

    public String cargarCatalogoConEspera() {
        driver.findElement(btnCatalogo).click();

        // Espera a que desaparezca "Cargando..." y se actualice el texto
        wait.until(ExpectedConditions.invisibilityOfElementLocated(textoCargando));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(estadoCatalogo, "120 libros"));
        return driver.findElement(estadoCatalogo).getText();
    }
}
