package boldair.dao;

import boldair.data.Galerie;
import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface DaoGalerie extends CrudRepository<Galerie, Long> {
    List<Galerie> findAll();
    List<Galerie> findByNomSection(String nomSection);
}
