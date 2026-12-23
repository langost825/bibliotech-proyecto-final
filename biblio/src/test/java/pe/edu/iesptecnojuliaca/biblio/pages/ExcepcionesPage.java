package pe.edu.iesptecnojuliaca.biblio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ExcepcionesPage {

    private final WebDriver driver;
    private static final String URL = "http://localhost:8080/excepciones.html";

    // Localizadores
    private final By primerLibro = By.cssSelector("#listaLibros li");
    private final By btnActualizar = By.id("btnActualizar");
    private final By chkCodigo = By.id("chkCodigo");
    private final By inputCodigoOculto = By.id("codigoOculto");
    private final By btnSuscribir = By.id("btnSuscribir");
    private final By btnAceptarCookies = By.id("btnAceptarCookies");
    private final By mensajeSuscripcion = By.id("mensajeSuscripcion");

    public ExcepcionesPage(WebDriver driver) {
        this.driver = driver;
    }

    public void abrir() {
        driver.get(URL);
    }

    public String actualizarCatalogoManejandoStale() {
        WebElement libroViejo = driver.findElement(primerLibro);
        driver.findElement(btnActualizar).click();
        try {
            return libroViejo.getText();
        } catch (StaleElementReferenceException e) {
            // Solución Guía 12: volver a buscar el elemento actualizado en el DOM
            return driver.findElement(primerLibro).getText();
        }
    }

    public String ingresarCodigoOcultoConManejo(String codigo) {
        WebElement campo = driver.findElement(inputCodigoOculto);
        try {
            campo.sendKeys(codigo);
        } catch (ElementNotInteractableException e) {
            // Solución Guía 12: marcar el checkbox para hacerlo visible antes de escribir
            driver.findElement(chkCodigo).click();
            campo.sendKeys(codigo);
        }
        return campo.getDomProperty("value");
    }

    public String suscribirCerrandoCookies() {
        WebElement suscribir = driver.findElement(btnSuscribir);
        try {
            suscribir.click();
        } catch (ElementClickInterceptedException e) {
            // Solución Guía 12: cerrar el banner que tapa el botón y reintentar
            driver.findElement(btnAceptarCookies).click();
            suscribir.click();
        }
        return driver.findElement(mensajeSuscripcion).getText();
    }
}
