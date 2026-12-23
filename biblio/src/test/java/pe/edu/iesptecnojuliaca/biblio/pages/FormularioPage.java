package pe.edu.iesptecnojuliaca.biblio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class FormularioPage {

    private final WebDriver driver;
    private static final String URL = "http://localhost:8080/formulario.html";

    // Localizadores (XPath Avanzado, CSS e IDs)
    private final By avisoBanner = By.id("aviso");
    private final By inputNombre = By.xpath("//input[contains(@placeholder, 'apellidos')]");
    private final By inputCorreo = By.id("correo");
    private final By selectCarrera = By.id("carrera");
    private final By btnLimpiar = By.id("btnLimpiar");
    private final By textoMensaje = By.id("mensaje");
    private final By resumenTurno = By.xpath("//strong[text()='Turno:']/following-sibling::span");
    private final By resumenCarrera = By.xpath("//strong[text()='Carrera:']/following-sibling::span");

    public FormularioPage(WebDriver driver) {
        this.driver = driver;
    }

    public void abrir() {
        driver.get(URL);
        List<WebElement> avisos = driver.findElements(avisoBanner);
        if (!avisos.isEmpty() && avisos.get(0).isDisplayed()) {
            avisos.get(0).click();
        }
    }

    public void llenarDatosBasicos(String nombreCompleto, String correoElectronico) {
        driver.findElement(inputNombre).sendKeys(nombreCompleto);
        WebElement campoCorreo = driver.findElement(inputCorreo);
        campoCorreo.clear();
        campoCorreo.sendKeys(correoElectronico);
    }

    public void seleccionarTurnoPorEtiqueta(String turnoTexto) {
        // Uso de XPath con eje preceding-sibling (Guía 10)
        WebElement radio = driver.findElement(
                By.xpath("//label[text()='" + turnoTexto + "']/preceding-sibling::input[1]")
        );
        radio.click();
    }

    public void seleccionarCarrera(String codigoCarrera) {
        new Select(driver.findElement(selectCarrera)).selectByValue(codigoCarrera);
    }

    public void registrarConBotonRelativo() {
        // Uso de Localizador Relativo toLeftOf (Guía 10)
        WebElement limpiar = driver.findElement(btnLimpiar);
        driver.findElement(with(By.tagName("button")).toLeftOf(limpiar)).click();
    }

    public String obtenerMensajeResultado() {
        return driver.findElement(textoMensaje).getText();
    }

    public String obtenerTurnoRegistrado() {
        return driver.findElement(resumenTurno).getText();
    }

    public String obtenerCarreraRegistrada() {
        return driver.findElement(resumenCarrera).getText();
    }
}
