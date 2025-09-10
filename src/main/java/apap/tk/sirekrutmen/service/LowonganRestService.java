package apap.tk.sirekrutmen.service;

import java.util.List;

import apap.tk.sirekrutmen.model.LowonganModel;
import apap.tk.sirekrutmen.rest.LowonganDto;

public interface LowonganRestService {

    LowonganModel createLowongan(LowonganModel lowongan);

    boolean fieldsAreValid(LowonganModel lowongan);

    LowonganModel fillData(LowonganModel lowonganModel, LowonganDto lowonganDto);

    LowonganModel fillId(LowonganModel lowonganModel);

    List<LowonganModel> getAllLowongan();

    String createKodeLowongan(LowonganModel lowongan);

    String getUniqueCode(String divisi, String posisi, String jenisLowongan);
}
