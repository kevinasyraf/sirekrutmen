package apap.tk.sirekrutmen.service;

import apap.tk.sirekrutmen.model.LamaranModel;
import apap.tk.sirekrutmen.rest.OnBoardingDetail;

import java.util.List;

public interface LamaranService {

    void addLamaran(LamaranModel lamaran);

    LamaranModel getLamaranByID(Long id);

    boolean deleteLamaranById(Long id);

    List<LamaranModel> getLamaranDitolak();

    List<LamaranModel> getAllLamaran();

    LamaranModel updateLamaran(LamaranModel lamaran);

    OnBoardingDetail requestOnBoarding(LamaranModel lamaran);
}
