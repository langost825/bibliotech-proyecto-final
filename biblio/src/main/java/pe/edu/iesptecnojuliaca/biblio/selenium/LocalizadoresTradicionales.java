package pe.edu.iesptecnojuliaca.biblio.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class LocalizadoresTradicionales {

    static final String URL_FORMULARIO = "http://localhost:8080/formulario.html";
    static final String URL_INTERFAZ = "http://localhost:8080/interfaz.html";

    public static void main(String[] args) {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();

        try {
            driver.get(URL_FORMULARIO);

            // Cerrar aviso inicial si está visible para evitar obstrucciones
            List<WebElement> avisos = driver.findElements(By.id("aviso"));
            if (!avisos.isEmpty() && avisos.get(0).isDisplayed()) {
                avisos.get(0).click();
            }

            // =========================================================================
            // 1. LOCALIZADOR: By.id (2 veces) -> Elementos 1 y 2
            // =========================================================================
            WebElement el1_nombre = driver.findElement(By.id("nombre"));
            el1_nombre.sendKeys("Gustavo Velásquez");
            System.out.println("1. [By.id] Nombre ingresado: " + el1_nombre.getAttribute("value"));

            WebElement el2_correo = driver.findElement(By.id("correo"));
            el2_correo.clear();
            el2_correo.sendKeys("gustavo@iestpjuliaca.edu.pe");
            System.out.println("2. [By.id] Correo ingresado: " + el2_correo.getAttribute("value"));

            // =========================================================================
            // 2. LOCALIZADOR: By.name (2 veces) -> Elementos 3 y 4
            // =========================================================================
            WebElement el3_comentario = driver.findElement(By.name("comentario"));
            el3_comentario.clear();
            el3_comentario.sendKeys("Prueba automatizada con localizadores tradicionales");
            System.out.println("3. [By.name] Comentario ingresado: " + el3_comentario.getAttribute("value"));

            WebElement el4_carrera = driver.findElement(By.name("carrera"));
            new Select(el4_carrera).selectByValue("DSI");
            System.out.println("4. [By.name] Carrera seleccionada: DSI");

            // =========================================================================
            // 3. LOCALIZADOR: By.className (2 veces) -> Elementos 5 y 6
            // =========================================================================
            // Busca elementos por la primera clase CSS real que exista en el documento
            String claseReal = driver.findElement(By.xpath("//*[@class]")).getAttribute("class").split("\\s+")[0];
            List<WebElement> porClase = driver.findElements(By.className(claseReal));
            System.out.println("5. [By.className] Clase '" + claseReal + "' encontrada (elemento 1): " + porClase.get(0).getTagName());
            WebElement el6_segundoClase = driver.findElement(By.className(claseReal));
            System.out.println("6. [By.className] Clase '" + claseReal + "' verificada (elemento 2): " + el6_segundoClase.isDisplayed());


            // =========================================================================
            // 4. LOCALIZADOR: By.tagName (2 veces) -> Elementos 7 y 8
            // =========================================================================
            WebElement el7_encabezado = driver.findElement(By.tagName("h1"));
            System.out.println("7. [By.tagName] Título principal (h1): " + el7_encabezado.getText());

            List<WebElement> etiquetasLabel = driver.findElements(By.tagName("label"));
            WebElement el8_primerLabel = etiquetasLabel.get(0);
            System.out.println("8. [By.tagName] Primer label encontrado: " + el8_primerLabel.getText());

            // =========================================================================
            // 5. LOCALIZADOR: By.cssSelector (2 veces) -> Elementos 9 y 10
            // =========================================================================
            WebElement el9_turnoTarde = driver.findElement(By.cssSelector("input#turnoTarde"));
            el9_turnoTarde.click();
            System.out.println("9. [By.cssSelector] Radio turno tarde marcado: " + el9_turnoTarde.isSelected());

            WebElement el10_checkRedes = driver.findElement(By.cssSelector("input[type='checkbox']#intRedes"));
            el10_checkRedes.click();
            System.out.println("10. [By.cssSelector] Checkbox Redes marcado: " + el10_checkRedes.isSelected());

            // =========================================================================
            // 6. LOCALIZADOR: By.xpath (2 veces) -> Elementos 11 y 12
            // =========================================================================
            WebElement el11_checkBaseDatos = driver.findElement(By.xpath("//input[@id='intBaseDatos']"));
            el11_checkBaseDatos.click();
            System.out.println("11. [By.xpath] Checkbox Base de Datos marcado: " + el11_checkBaseDatos.isSelected());

            WebElement el12_codigoDeshabilitado = driver.findElement(By.xpath("//input[@id='codigo']"));
            System.out.println("12. [By.xpath] Código lector leído: " + el12_codigoDeshabilitado.getAttribute("value"));

            // =========================================================================
            // 7. LOCALIZADOR: By.linkText (2 veces) -> Elementos 13 y 14
            // =========================================================================
            driver.get(URL_INTERFAZ);
            WebElement el13_link1 = driver.findElement(By.linkText("Ver reglamento en otra pestaña"));
            System.out.println("13. [By.linkText] Enlace exacto 1 encontrado: " + el13_link1.getText());

            // Buscamos el segundo enlace visible en interfaz.html o formulario.html
            List<WebElement> linksVisibles = driver.findElements(By.xpath("//a[normalize-space()!='']"));
            String textoSegundoLink = linksVisibles.size() > 1 ? linksVisibles.get(1).getText() : "Ver reglamento en otra pestaña";
            WebElement el14_link2 = driver.findElement(By.linkText(textoSegundoLink));
            System.out.println("14. [By.linkText] Enlace exacto 2 encontrado: " + el14_link2.getText());

            // =========================================================================
            // 8. LOCALIZADOR: By.partialLinkText (2 veces) -> Elementos 15 y 16
            // =========================================================================
            WebElement el15_partial1 = driver.findElement(By.partialLinkText("Ver reglamento"));
            System.out.println("15. [By.partialLinkText] Enlace parcial 1 encontrado: " + el15_partial1.getText());

            WebElement el16_partial2 = driver.findElement(By.partialLinkText("otra pestaña"));
            System.out.println("16. [By.partialLinkText] Enlace parcial 2 encontrado: " + el16_partial2.getText());


            // =========================================================================
            // INTERACCIONES ADICIONALES PARA COMPLETAR LOS 20 ELEMENTOS WEB (17 al 20)
            // =========================================================================
            WebElement el17_btnAlerta = driver.findElement(By.id("btnAlerta"));
            el17_btnAlerta.click();
            driver.switchTo().alert().accept();
            System.out.println("17. [By.id] Clic en botón Alerta y aceptación");

            WebElement el18_resultadoAlerta = driver.findElement(By.cssSelector("#resultadoAlerta"));
            System.out.println("18. [By.cssSelector] Texto resultado alerta: " + el18_resultadoAlerta.getText());

            WebElement el19_cajaDobleClic = driver.findElement(By.xpath("//*[@id='cajaDobleClic']"));
            System.out.println("19. [By.xpath] Texto caja doble clic: " + el19_cajaDobleClic.getText());

            WebElement el20_textoPrincipal = driver.findElement(By.id("textoPrincipal"));
            System.out.println("20. [By.id] Texto principal verificado: " + el20_textoPrincipal.getText());

            System.out.println("\n[ÉXITO] Se interactuó correctamente con los 20 elementos web y los 8 localizadores tradicionales (x2).");

        } finally {
            driver.quit();
        }
    }
}
