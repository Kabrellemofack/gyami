package boldair.dao;

import boldair.data.Galerie;
import org.springframework.data.repository.CrudRepository;
import org.springframework.lang.NonNull;

import java.util.List;

public interface DaoGalerie extends CrudRepository<Galerie, Long> {
    @NonNull
	List<Galerie> findAll();
    List<Galerie> findByNomSection(String section);
}
