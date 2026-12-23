package pe.edu.iesptecnojuliaca.biblio.tests;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pe.edu.iesptecnojuliaca.biblio.pages.EsperasPage;
import pe.edu.iesptecnojuliaca.biblio.pages.ExcepcionesPage;
import pe.edu.iesptecnojuliaca.biblio.pages.FormularioPage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BiblioTechSuiteTest {

    private WebDriver driver;
    private FormularioPage formularioPage;
    private EsperasPage esperasPage;
    private ExcepcionesPage excepcionesPage;

    @BeforeClass
    public void configurarNavegador() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();

        formularioPage = new FormularioPage(driver);
        esperasPage = new EsperasPage(driver);
        excepcionesPage = new ExcepcionesPage(driver);
    }

    // 1. @DataProvider de TestNG para registrar varios lectores automáticamente (Semana 15)
    @DataProvider(name = "datosLectores")
    public Object[][] obtenerDatosLectores() {
        return new Object[][] {
                {"Ana Quispe Mamani", "ana.quispe@iestpjuliaca.edu.pe", "Tarde", "DSI", "Desarrollo de Sistemas de Información"},
                {"Luis Mamani Condori", "luis.mamani@iestpjuliaca.edu.pe", "Noche", "CON", "Contabilidad"}
        };
    }

    @Test(priority = 1, dataProvider = "datosLectores", description = "Registro de lectores usando POM, XPath avanzado y Localizadores Relativos")
    public void testRegistrarLectorConDataProvider(String nombre, String correo, String turno, String codCarrera, String nombreCarrera) {
        formularioPage.abrir();
        formularioPage.llenarDatosBasicos(nombre, correo);
        formularioPage.seleccionarTurnoPorEtiqueta(turno);
        formularioPage.seleccionarCarrera(codCarrera);
        formularioPage.registrarConBotonRelativo();

        Assert.assertEquals(formularioPage.obtenerMensajeResultado(), "Registro exitoso");
        Assert.assertEquals(formularioPage.obtenerTurnoRegistrado(), turno);
        Assert.assertEquals(formularioPage.obtenerCarreraRegistrada(), nombreCarrera);
    }

    @Test(priority = 2, description = "Sincronización con Esperas Explícitas (visibility, clickable, invisibility)")
    public void testEsperasExplicitasBiblioTech() {
        esperasPage.abrir();

        String resultadoBusqueda = esperasPage.buscarLibroConEspera("Spring Boot");
        Assert.assertEquals(resultadoBusqueda, "Spring Boot desde cero - Disponible");

        String resultadoReserva = esperasPage.prepararYReservarConEspera();
        Assert.assertEquals(resultadoReserva, "Reserva registrada");

        String estadoCatalogo = esperasPage.cargarCatalogoConEspera();
        Assert.assertEquals(estadoCatalogo, "Catálogo cargado: 120 libros");
    }

    @Test(priority = 3, description = "Manejo y recuperación de excepciones comunes de Selenium")
    public void testManejoExcepcionesSelenium() {
        excepcionesPage.abrir();

        String primerLibroActualizado = excepcionesPage.actualizarCatalogoManejandoStale();
        Assert.assertEquals(primerLibroActualizado, "Java desde cero");

        String codigoIngresado = excepcionesPage.ingresarCodigoOcultoConManejo("LIBRO2026");
        Assert.assertEquals(codigoIngresado, "LIBRO2026");

        String mensajeBoletin = excepcionesPage.suscribirCerrandoCookies();
        Assert.assertEquals(mensajeBoletin, "Suscripción registrada");
    }

    // Guarda captura automática de evidencia después de cada prueba (éxito o fallo)
    @AfterMethod
    public void guardarEvidencia(ITestResult resultado) throws IOException {
        Path carpeta = Path.of("capturas");
        Files.createDirectories(carpeta);
        String estado = resultado.isSuccess() ? "OK" : "ERROR";
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        String nombreArchivo = estado + "_" + resultado.getName() + "_" + fecha + ".png";

        File captura = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(captura.toPath(), carpeta.resolve(nombreArchivo), StandardCopyOption.REPLACE_EXISTING);
    }

    @AfterClass(alwaysRun = true)
    public void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}
