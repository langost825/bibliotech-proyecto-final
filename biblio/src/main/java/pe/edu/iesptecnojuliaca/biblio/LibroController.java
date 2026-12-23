package pe.edu.iesptecnojuliaca.biblio;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final List<Map<String, Object>> libros = new ArrayList<>();

    public LibroController() {
        libros.add(Map.of(
                "id", 1,
                "titulo", "Java a Fondo",
                "autor", "Pablo Sznajdleder",
                "isbn", "9789871609369",
                "stock", 10
        ));
    }

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> listarLibros() {
        return ResponseEntity.ok(libros);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> registrarLibro(@RequestBody Map<String, Object> nuevoLibro) {
        libros.add(nuevoLibro);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoLibro);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> buscarPorId(@PathVariable int id) {
        if (id == 1 && !libros.isEmpty()) {
            return ResponseEntity.ok(libros.get(0));
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> actualizarLibro(@PathVariable int id, @RequestBody Map<String, Object> datosActualizados) {
        if (id == 1 && !libros.isEmpty()) {
            libros.set(0, datosActualizados);
            return ResponseEntity.ok(datosActualizados);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable int id) {
        if (id == 1 && !libros.isEmpty()) {
            libros.remove(0);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
