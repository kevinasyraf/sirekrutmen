package apap.tk.sirekrutmen.repository;

import apap.tk.sirekrutmen.model.PelamarModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PelamarDB extends JpaRepository<PelamarModel, Long> {
}
