package apap.tk.sirekrutmen.service;

import java.util.List;
import apap.tk.sirekrutmen.model.PelamarModel;
import apap.tk.sirekrutmen.rest.KaryawanDto;

public interface PelamarRestService {
    List<KaryawanDto> retrieveListKaryawanDiterima();
}
