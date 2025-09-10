package apap.tk.sirekrutmen.repository;

import apap.tk.sirekrutmen.model.JenisLowonganModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JenisLowonganDb extends JpaRepository<JenisLowonganModel, Integer> {

}
