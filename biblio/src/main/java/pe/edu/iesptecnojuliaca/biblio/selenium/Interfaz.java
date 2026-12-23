package pe.edu.iesptecnojuliaca.biblio.selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Set;

public class Interfaz {

    static final String URL = "http://localhost:8080/interfaz.html";

    public static void main(String[] args) throws IOException {
        // Corregido: ya no se usa la ruta E:\ - Selenium Manager lo descarga solo
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();

        alertaSimple(driver);
        confirmacionAceptar(driver);
        confirmacionCancelar(driver);
        prompt(driver);
        ventanaEmergente(driver);
        frame(driver);
        hover(driver);
        dobleClic(driver);
        clicDerecho(driver);
        arrastrarYSoltar(driver);
        captchaSencillo(driver);
        capturasDePantalla(driver);

        // RETOS
        promptVacio(driver);
        hoverHorarios(driver);
        devolverLibro(driver);

        driver.quit();
    }

    static void verificar(String descripcion, Object esperado, Object obtenido) {
        if (esperado.equals(obtenido)) {
            System.out.println("[OK] " + descripcion);
        } else {
            System.out.println("[ERROR] " + descripcion + " -> esperado: " + esperado + " | obtenido: " + obtenido);
        }
    }

    static void alertaSimple(WebDriver driver) {
        driver.get(URL);
        driver.findElement(By.id("btnAlerta")).click();
        Alert alerta = driver.switchTo().alert();
        verificar("Texto de la alerta", "Bienvenido a BiblioTech", alerta.getText());
        alerta.accept();
        verificar("Alerta cerrada", "Alerta cerrada", driver.findElement(By.id("resultadoAlerta")).getText());
    }

    static void confirmacionAceptar(WebDriver driver) {
        driver.get(URL);
        driver.findElement(By.id("btnConfirmar")).click();
        driver.switchTo().alert().accept();
        verificar("Confirmación aceptada", "Libro eliminado", driver.findElement(By.id("resultadoAlerta")).getText());
    }

    static void confirmacionCancelar(WebDriver driver) {
        driver.get(URL);
        driver.findElement(By.id("btnConfirmar")).click();
        driver.switchTo().alert().dismiss();
        verificar("Confirmación cancelada", "Operación cancelada", driver.findElement(By.id("resultadoAlerta")).getText());
    }

    static void prompt(WebDriver driver) {
        driver.get(URL);
        driver.findElement(By.id("btnPrompt")).click();
        Alert prompt = driver.switchTo().alert();
        prompt.sendKeys("Ana");
        prompt.accept();
        verificar("Prompt ingresado", "Hola Ana", driver.findElement(By.id("resultadoAlerta")).getText());
    }

    static void ventanaEmergente(WebDriver driver) {
        driver.get(URL);
        String principal = driver.getWindowHandle();
        driver.findElement(By.id("btnVentana")).click();
        Set<String> ventanas = driver.getWindowHandles();
        verificar("Ventanas abiertas", 2, ventanas.size());
        for (String ventana : ventanas) {
            if (!ventana.equals(principal)) {
                driver.switchTo().window(ventana);
                verificar("Título de ventana", "Ayuda y reglamento", driver.getTitle());
                driver.close();
            }
        }
        driver.switchTo().window(principal);
    }

    static void frame(WebDriver driver) {
        driver.get(URL);
        driver.switchTo().frame("marcoBuscador");
        driver.findElement(By.id("buscador")).sendKeys("Java");
        driver.findElement(By.id("btnBuscar")).click();
        verificar("Búsqueda dentro del frame", "Resultados para: Java", driver.findElement(By.id("resultadoBusqueda")).getText());
        driver.switchTo().defaultContent();
        verificar("Texto de la página principal", "Este texto está en la página principal, fuera del frame.", driver.findElement(By.id("textoPrincipal")).getText());
    }

    static void hover(WebDriver driver) {
        driver.get(URL);
        Actions acciones = new Actions(driver);
        WebElement submenu = driver.findElement(By.id("submenu"));
        verificar("Submenu oculto", false, submenu.isDisplayed());
        acciones.moveToElement(driver.findElement(By.id("menuServicios"))).perform();
        verificar("Submenu visible con hover", true, submenu.isDisplayed());
        driver.findElement(By.id("opcionReservas")).click();
        verificar("Opción elegida", "Elegiste: Reservas", driver.findElement(By.id("resultadoAcciones")).getText());
    }

    static void dobleClic(WebDriver driver) {
        driver.get(URL);
        WebElement caja = driver.findElement(By.id("cajaDobleClic"));
        new Actions(driver).doubleClick(caja).perform();
        verificar("Doble clic", "¡Doble clic detectado!", caja.getText());
    }

    static void clicDerecho(WebDriver driver) {
        driver.get(URL);
        WebElement caja = driver.findElement(By.id("cajaClicDerecho"));
        new Actions(driver).contextClick(caja).perform();
        verificar("Menú del clic derecho visible", true, driver.findElement(By.id("menuContextual")).isDisplayed());
        driver.findElement(By.id("opcionRenovar")).click();
        verificar("Opción del menú", "Préstamo renovado", driver.findElement(By.id("resultadoAcciones")).getText());
    }

    static void arrastrarYSoltar(WebDriver driver) {
        driver.get(URL);
        WebElement libro = driver.findElement(By.id("libroJava"));
        WebElement zona = driver.findElement(By.id("zonaPrestamos"));
        new Actions(driver).dragAndDrop(libro, zona).perform();
        verificar("Mensaje al soltar", "Prestaste: Java desde cero", driver.findElement(By.id("resultadoArrastrar")).getText());
        verificar("Libro dentro de la zona", 1, zona.findElements(By.id("libroJava")).size());
    }

    static void captchaSencillo(WebDriver driver) {
        driver.get(URL);
        String pregunta = driver.findElement(By.id("pregunta")).getText();
        String operacion = pregunta.replace("¿Cuánto es", "").replace("?", "").trim();
        String[] numeros = operacion.split("\\+");
        int suma = Integer.parseInt(numeros[0].trim()) + Integer.parseInt(numeros[1].trim());
        driver.findElement(By.id("respuestaCaptcha")).sendKeys(String.valueOf(suma));
        driver.findElement(By.id("btnVerificar")).click();
        verificar("Captcha", "Captcha correcto", driver.findElement(By.id("resultadoCaptcha")).getText());
    }

    static void capturasDePantalla(WebDriver driver) throws IOException {
        driver.get(URL);
        Path carpeta = Path.of("capturas");
        Files.createDirectories(carpeta);
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        File pantalla = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Path destino1 = carpeta.resolve("interfaz-" + fecha + ".png");
        Files.copy(pantalla.toPath(), destino1, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("-> Captura de ventana guardada en: " + destino1.toAbsolutePath());
        WebElement seccion = driver.findElement(By.id("seccionCaptcha"));
        File parte = seccion.getScreenshotAs(OutputType.FILE);
        Path destino2 = carpeta.resolve("captcha-" + fecha + ".png");
        Files.copy(parte.toPath(), destino2, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("-> Captura del captcha guardada en: " + destino2.toAbsolutePath());
        byte[] imagen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        verificar("Captura de la ventana", true, Files.exists(destino1));
        verificar("Captura del elemento", true, Files.exists(destino2));
        verificar("Captura en bytes", true, imagen.length > 0);
    }

    static void promptVacio(WebDriver driver) {
        driver.get(URL);

        driver.findElement(By.id("btnPrompt")).click();
        driver.switchTo().alert().accept();
        verificar("Reto 2 - Prompt vacío", "No ingresó nombre", driver.findElement(By.id("resultadoAlerta")).getText());
    }

    static void hoverHorarios(WebDriver driver) {
        driver.get(URL);
        new Actions(driver).moveToElement(driver.findElement(By.id("menuServicios"))).perform();
        driver.findElement(By.id("opcionHorarios")).click();
        verificar("Reto 3 - Opción Horarios", "Elegiste: Horarios", driver.findElement(By.id("resultadoAcciones")).getText());
    }

    static void devolverLibro(WebDriver driver) {
        driver.get(URL);
        new Actions(driver).contextClick(driver.findElement(By.id("cajaClicDerecho"))).perform();
        driver.findElement(By.id("opcionDevolver")).click();
        verificar("Reto 4 - Devolver libro", "Libro devuelto", driver.findElement(By.id("resultadoAcciones")).getText());
    }
}