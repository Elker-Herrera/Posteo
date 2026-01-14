package ejercicioPosteo.demo.service;

import ejercicioPosteo.demo.model.Posteo;
import ejercicioPosteo.demo.repository.IPosteoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PosteoService implements IServicePosteo {

    private final IPosteoRepository posteoRepository;

    public PosteoService(IPosteoRepository posteoRepository) {
        this.posteoRepository = posteoRepository;
    }

    @Override
    public List<Posteo> obtenerTodos() {
        return posteoRepository.findAll();
    }

    @Override
    public Posteo obtenerPorId(Long id) {
        return posteoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Posteo no encontrado con id " + id));
    }

    @Override
    public void crear(Posteo posteo) {
        posteo.setFechaCreacion(java.time.LocalDateTime.now());
        posteoRepository.save(posteo);
    }

    // Método adicional para actualizar
    public Posteo actualizar(Long id, Posteo posteoActualizado) {
        Posteo posteoExistente = obtenerPorId(id);
        posteoExistente.setTitulo(posteoActualizado.getTitulo());
        posteoExistente.setAutor(posteoActualizado.getAutor());
        posteoExistente.setContenido(posteoActualizado.getContenido());
        return posteoRepository.save(posteoExistente);
    }

    // Método adicional para eliminar
    public void eliminar(Long id) {
        Posteo posteoExistente = obtenerPorId(id);
        posteoRepository.delete(posteoExistente);
    }
}
