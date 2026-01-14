package ejercicioPosteo.demo.controller;

import ejercicioPosteo.demo.model.Posteo;
import ejercicioPosteo.demo.service.IServicePosteo;
import ejercicioPosteo.demo.service.PosteoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posteos")
public class PosteoController {

    private final PosteoService posteoService;

    public PosteoController(PosteoService posteoService) {
        this.posteoService = posteoService;
    }

    // GET /posteos
    @GetMapping
    public ResponseEntity<List<Posteo>> listar() {
        return ResponseEntity.ok(posteoService.obtenerTodos());
    }

    // GET /posteos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Posteo> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(posteoService.obtenerPorId(id));
    }

    // POST /posteos
    @PostMapping
    public ResponseEntity<Posteo> crear(@Valid @RequestBody Posteo posteo) {
        posteoService.crear(posteo);
        return ResponseEntity.ok(posteo);
    }

    // PUT /posteos/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Posteo> actualizar(@PathVariable Long id, @Valid @RequestBody Posteo posteo) {
        return ResponseEntity.ok(posteoService.actualizar(id, posteo));
    }

    // DELETE /posteos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        posteoService.eliminar(id);
        return ResponseEntity.ok("Posteo eliminado con éxito");
    }
}
