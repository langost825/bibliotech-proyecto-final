package pe.edu.iesptecnojuliaca.biblio;

import org.springframework.stereotype.Service;

@Service
public class PrestamoService {

    public boolean puedePrestar(int stock, boolean lectorActivo, int prestamosActivos) {
        if (stock <= 0) {
            return false;
        }

        if (!lectorActivo) {
            return false;
        }

        if (prestamosActivos >= 3) {
            return false;
        }

        return true;
    }
}
