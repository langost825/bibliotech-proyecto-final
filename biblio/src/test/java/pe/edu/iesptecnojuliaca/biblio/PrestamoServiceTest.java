package pe.edu.iesptecnojuliaca.biblio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PrestamoServiceTest {

    @Test
    void noDebePrestarSinStock() {
        // Arrange (CP01: Camino 1)
        PrestamoService servicio = new PrestamoService();

        boolean resultado = servicio.puedePrestar(0, true, 0);

        assertFalse(resultado);
    }

    @Test
    void noDebePrestarSiLectorInactivo() {
        // Arrange (CP02: Camino 2)
        PrestamoService servicio = new PrestamoService();

        boolean resultado = servicio.puedePrestar(5, false, 0);

        assertFalse(resultado);
    }

    @Test
    void noDebePrestarConTresOMasPrestamos() {
        PrestamoService servicio = new PrestamoService();

        boolean resultado = servicio.puedePrestar(5, true, 3);

        assertFalse(resultado);
    }

    @Test
    void debeAutorizarPrestamoCuandoCumpleCondiciones() {
        PrestamoService servicio = new PrestamoService();

        boolean resultado = servicio.puedePrestar(5, true, 2);

        assertTrue(resultado);
    }
}
