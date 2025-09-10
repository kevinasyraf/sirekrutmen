package apap.tk.sirekrutmen.service;

import apap.tk.sirekrutmen.model.LowonganModel;

import java.util.List;

public interface LowonganService {
    void addLowongan(LowonganModel lowongan);

    LowonganModel getLowonganById(Integer id);

    LowonganModel updateLowongan(LowonganModel lowongan);

    void deleteLowonganById(Integer id);

    boolean fieldsAreValid(LowonganModel lowongan);

    String createKodeLowongan(LowonganModel lowongan);

    String getUniqueCode(String divisi, String posisi, String jenisLowongan);

    List<LowonganModel> getAllLowongan();
}
