package apap.tk.sirekrutmen.service;

import apap.tk.sirekrutmen.rest.OnBoardingDetail;
import apap.tk.sirekrutmen.rest.OnBoardingDetailResponse;
import apap.tk.sirekrutmen.rest.Setting;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import javax.transaction.Transactional;

@Service
@Transactional
public class OnBoardingServiceImpl implements OnBoardingService {
    private final WebClient webClient;

    public OnBoardingServiceImpl(WebClient.Builder webClient) {
        this.webClient = webClient.baseUrl(Setting.sipelatihanUrl).build();
    }

    @Override
    public OnBoardingDetailResponse buatPelatihan(OnBoardingDetail pelatihan) {
        return this.webClient.post().uri("/api/v1/pelatihan")
                .header("Content-Type", "application/json")
                .bodyValue(pelatihan)
                .retrieve()
                .bodyToMono(OnBoardingDetailResponse.class).block();
    }
}
