package apap.tk.sirekrutmen.repository;

import apap.tk.sirekrutmen.model.LowonganModel;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LowonganDb extends JpaRepository<LowonganModel, Integer> {
    Optional<List<LowonganModel>> findAllByOrderByKodeLowonganDesc();

    Optional<LowonganModel> findByKodeLowongan(String kodeLowongan);
}
