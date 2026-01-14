package ejercicioPosteo.demo.repository;

import ejercicioPosteo.demo.model.Posteo;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IPosteoRepository extends JpaRepository<Posteo, Long> {
    // JpaRepository ya tiene findAll, findById, save, deleteById
}
