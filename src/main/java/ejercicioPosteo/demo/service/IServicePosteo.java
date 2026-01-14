package ejercicioPosteo.demo.service;

import ejercicioPosteo.demo.model.Posteo;

import java.util.List;

public interface IServicePosteo {
    List<Posteo> obtenerTodos();

    Posteo obtenerPorId(Long id);

    void crear(Posteo posteo);
}
