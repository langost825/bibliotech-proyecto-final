package pe.edu.iesptecnojuliaca.biblio.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.List;
import java.util.Objects;

public class Formulario {

    // URL del servidor Spring Boot
    static final String URL = "http://localhost:8080/formulario.html";
    static final String RUTA_IMAGEN = "src/main/resources/static/foto-lector.png";

    static int aciertos = 0;
    static int errores = 0;

    public static void main(String[] args) throws IOException {
        // Ya no usamos System.setProperty - Selenium 4 descarga el driver solo
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();

        try {
            escribirEnInput(driver);
            limpiarYEscribir(driver);
            escribirEnTextarea(driver);
            getTextVsValue(driver);
            radioButton(driver);
            checkbox(driver);
            selectSimple(driver);
            selectMultiple(driver);
            subirImagen(driver);
            clicEnMensaje(driver);
            campoDeshabilitado(driver);
            formularioCompletoConCaptura(driver);
            registroSinNombre(driver); // Reto 1
        } catch (Exception e) {
            System.out.println("[ERROR] Fallo inesperado: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        } finally {
            // Siempre se cierra el navegador, aunque falle alguna prueba
            driver.quit();
        }

        System.out.println("\nResumen: " + aciertos + " OK, " + errores + " ERROR");
    }

    // ---------- Utilidades ----------

    static void verificar(String descripcion, Object esperado, Object obtenido) {
        if (Objects.equals(esperado, obtenido)) {
            aciertos++;
            System.out.println("[OK] " + descripcion);
        } else {
            errores++;
            System.out.println("[ERROR] " + descripcion + " -> esperado: " + esperado + " | obtenido: " + obtenido);
        }
    }

    /** Cierra el aviso si está visible, para que no tape otros elementos al hacer clic. */
    static void cerrarAviso(WebDriver driver) {
        List<WebElement> avisos = driver.findElements(By.id("aviso"));
        if (!avisos.isEmpty() && avisos.get(0).isDisplayed()) {
            avisos.get(0).click();
        }
    }

    /** Espera a que el elemento tenga texto y lo devuelve. */
    static String esperarTexto(WebDriver driver, String id) {
        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            espera.until(d -> !d.findElement(By.id(id)).getText().isBlank());
        } catch (Exception e) {
            // si no aparece texto, se devuelve lo que haya para que verificar() lo reporte
        }
        return driver.findElement(By.id(id)).getText();
    }

    static void subirArchivo(WebDriver driver, WebElement inputFoto) {
        File archivoImagen = new File(RUTA_IMAGEN);
        if (!archivoImagen.exists()) {
            throw new IllegalStateException("No existe la imagen: " + archivoImagen.getAbsolutePath());
        }
        // Forzar a que el input sea visible por si el HTML lo oculta
        ((JavascriptExecutor) driver).executeScript("arguments[0].style.display = 'block';", inputFoto);
        inputFoto.sendKeys(archivoImagen.getAbsolutePath());
    }

    // ---------- Pruebas ----------

    static void escribirEnInput(WebDriver driver) {
        driver.get(URL);
        WebElement nombre = driver.findElement(By.id("nombre"));
        nombre.sendKeys("Ana Quispe Mamani");
        verificar("Escribir en un input", "Ana Quispe Mamani", nombre.getAttribute("value"));
    }

    static void limpiarYEscribir(WebDriver driver) {
        driver.get(URL);
        WebElement correo = driver.findElement(By.id("correo"));
        verificar("Correo inicial", "correo@ejemplo.com", correo.getAttribute("value"));
        correo.clear();
        correo.sendKeys("ana.quispe@iestp.edu.pe");
        verificar("Correo nuevo", "ana.quispe@iestp.edu.pe", correo.getAttribute("value"));
    }

    static void escribirEnTextarea(WebDriver driver) {
        driver.get(URL);
        WebElement comentario = driver.findElement(By.id("comentario"));
        comentario.clear();
        comentario.sendKeys("Me interesa la sección de tecnología");
        verificar("Textarea", "Me interesa la sección de tecnología", comentario.getAttribute("value"));
    }

    static void getTextVsValue(WebDriver driver) {
        driver.get(URL);
        verificar("getText del título", "Registro de lector", driver.findElement(By.id("titulo")).getText());
        WebElement correo = driver.findElement(By.id("correo"));
        verificar("getText de un input (vacío)", "", correo.getText());
        verificar("value de un input", "correo@ejemplo.com", correo.getAttribute("value"));
    }

    static void radioButton(WebDriver driver) {
        driver.get(URL);
        cerrarAviso(driver);
        WebElement tarde = driver.findElement(By.id("turnoTarde"));
        verificar("Tarde sin marcar al inicio", false, tarde.isSelected());
        tarde.click();
        verificar("Tarde marcado", true, tarde.isSelected());
        verificar("Mañana sin marcar", false, driver.findElement(By.id("turnoManana")).isSelected());
    }

    static void checkbox(WebDriver driver) {
        driver.get(URL);
        cerrarAviso(driver);
        WebElement programacion = driver.findElement(By.id("intProgramacion"));
        WebElement redes = driver.findElement(By.id("intRedes"));
        verificar("Programación viene marcado", true, programacion.isSelected());
        programacion.click(); // desmarcar
        redes.click();        // marcar
        verificar("Programación desmarcado", false, programacion.isSelected());
        verificar("Redes marcado", true, redes.isSelected());

        List<WebElement> marcados = driver.findElements(By.cssSelector("input[type='checkbox']:checked"));
        verificar("Cantidad de temas marcados", 1, marcados.size());
    }

    static void selectSimple(WebDriver driver) {
        driver.get(URL);
        Select carrera = new Select(driver.findElement(By.id("carrera")));
        verificar("Carrera no es múltiple", false, carrera.isMultiple());
        carrera.selectByVisibleText("Contabilidad");
        verificar("selectByVisibleText", "Contabilidad", carrera.getFirstSelectedOption().getText());
        carrera.selectByValue("ENF");
        verificar("selectByValue", "Enfermería Técnica", carrera.getFirstSelectedOption().getText());
        carrera.selectByIndex(1);
        verificar("selectByIndex", "Desarrollo de Sistemas de Información", carrera.getFirstSelectedOption().getText());
    }

    static void selectMultiple(WebDriver driver) {
        driver.get(URL);
        Select idiomas = new Select(driver.findElement(By.id("idiomas")));
        verificar("Idiomas es múltiple", true, idiomas.isMultiple());
        idiomas.deselectAll(); // parte de un estado limpio
        idiomas.selectByVisibleText("Español");
        idiomas.selectByValue("qu");
        verificar("Dos idiomas elegidos", 2, idiomas.getAllSelectedOptions().size());
        idiomas.deselectByValue("qu");
        verificar("Un idioma elegido", 1, idiomas.getAllSelectedOptions().size());
        idiomas.deselectAll();
        verificar("Ningún idioma elegido", 0, idiomas.getAllSelectedOptions().size());
    }

    static void subirImagen(WebDriver driver) {
        driver.get(URL);
        subirArchivo(driver, driver.findElement(By.id("foto")));
        verificar("Subir imagen", "Archivo: foto-lector.png", esperarTexto(driver, "nombreArchivo"));
    }

    static void clicEnMensaje(WebDriver driver) {
        driver.get(URL);
        WebElement aviso = driver.findElement(By.id("aviso"));
        verificar("Mensaje visible", true, aviso.isDisplayed());
        aviso.click();
        verificar("Mensaje oculto después del clic", false, aviso.isDisplayed());
    }

    static void campoDeshabilitado(WebDriver driver) {
        driver.get(URL);
        WebElement codigo = driver.findElement(By.id("codigo"));
        verificar("Código deshabilitado", false, codigo.isEnabled());
        verificar("Valor del código", "2026-00001", codigo.getAttribute("value"));
    }

    static void formularioCompletoConCaptura(WebDriver driver) throws IOException {
        driver.get(URL);
        cerrarAviso(driver);
        driver.findElement(By.id("nombre")).sendKeys("Ana Quispe Mamani");

        WebElement correo = driver.findElement(By.id("correo"));
        correo.clear();
        correo.sendKeys("ana.quispe@iestp.edu.pe");

        driver.findElement(By.id("turnoTarde")).click();

        driver.findElement(By.id("intProgramacion")).click(); // desmarca (venía marcado)
        driver.findElement(By.id("intRedes")).click();
        driver.findElement(By.id("intBaseDatos")).click();

        new Select(driver.findElement(By.id("carrera"))).selectByValue("DSI");
        Select idiomas = new Select(driver.findElement(By.id("idiomas")));
        idiomas.deselectAll();
        idiomas.selectByVisibleText("Español");
        idiomas.selectByVisibleText("Quechua");

        subirArchivo(driver, driver.findElement(By.id("foto")));
        esperarTexto(driver, "nombreArchivo");

        driver.findElement(By.id("btnRegistrar")).click();

        // Verificaciones (con espera a que aparezca el resultado)
        verificar("Mensaje de registro", "Registro exitoso", esperarTexto(driver, "mensaje"));
        verificar("Turno", "Tarde", esperarTexto(driver, "resTurno"));
        verificar("Intereses", "Redes, Base de datos", esperarTexto(driver, "resIntereses"));
        verificar("Idiomas", "Español, Quechua", esperarTexto(driver, "resIdiomas"));

        // Capturas de pantalla
        Path carpeta = Path.of("capturas");
        Files.createDirectories(carpeta);

        File pantalla = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(pantalla.toPath(), carpeta.resolve("formulario-completo.png"), StandardCopyOption.REPLACE_EXISTING);

        File resultado = driver.findElement(By.id("resultado")).getScreenshotAs(OutputType.FILE);
        Files.copy(resultado.toPath(), carpeta.resolve("resultado.png"), StandardCopyOption.REPLACE_EXISTING);

        verificar("Captura guardada", true, Files.exists(carpeta.resolve("formulario-completo.png")));
    }

    static void registroSinNombre(WebDriver driver) {
        driver.get(URL);
        cerrarAviso(driver);
        driver.findElement(By.id("btnRegistrar")).click();
        verificar("Nombre obligatorio", "El nombre es obligatorio", esperarTexto(driver, "mensaje"));
    }
}