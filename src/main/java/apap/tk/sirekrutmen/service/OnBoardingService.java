package apap.tk.sirekrutmen.service;

import apap.tk.sirekrutmen.rest.OnBoardingDetail;
import apap.tk.sirekrutmen.rest.OnBoardingDetailResponse;
import org.json.JSONException;

public interface OnBoardingService {
    OnBoardingDetailResponse buatPelatihan(OnBoardingDetail pelatihan);
}
