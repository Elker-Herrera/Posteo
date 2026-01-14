//package ejercicioPosteo.demo.repository;
//
//import ejercicioPosteo.demo.model.Posteo;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Repository
//public class PosteoRepository implements IPosteoRepository {
//
//    private List<Posteo> listaPosteos = new ArrayList<>();
//
//    public PosteoRepository() {
//        listaPosteos.add(new Posteo(1L, "Primer post", "Admin"));
//        listaPosteos.add(new Posteo(2L, "Segundo post", "Juan"));
//    }
//
//    @Override
//    public List<Posteo> findAll() {
//        return listaPosteos;
//    }
//
//    @Override
//    public Posteo findById(Long id) {
//        for (Posteo p : listaPosteos) {
//            if (p.getId().equals(id)) {
//                return p;
//            }
//        }
//        return null;
//    }
//
//    @Override
//    public void save(Posteo posteo) {
//        listaPosteos.add(posteo);
//    }
//}
