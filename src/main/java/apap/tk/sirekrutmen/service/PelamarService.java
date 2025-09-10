package apap.tk.sirekrutmen.service;

import java.time.LocalDate;
import java.util.List;

import apap.tk.sirekrutmen.model.PelamarModel;

public interface PelamarService {
    void registerPelamar(PelamarModel pelamar);

    PelamarModel updatePelamar(PelamarModel pelamar);

    PelamarModel getPelamarById(Long id);

    boolean validatePelamar(PelamarModel pelamar);

    List<PelamarModel> getAllPelamar();
}
