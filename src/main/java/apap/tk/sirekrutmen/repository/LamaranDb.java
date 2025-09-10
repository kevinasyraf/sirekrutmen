package apap.tk.sirekrutmen.repository;

import apap.tk.sirekrutmen.model.LamaranModel;
import apap.tk.sirekrutmen.model.LowonganModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LamaranDb extends JpaRepository<LamaranModel, Long> {
    Optional<List<LamaranModel>> findByStatus(Integer status);
    int countByLowonganModel(LowonganModel lowongan);
}
