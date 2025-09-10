package apap.tk.sirekrutmen.service;

import apap.tk.sirekrutmen.model.UserModel;
import apap.tk.sirekrutmen.rest.BaseResponse;
import apap.tk.sirekrutmen.rest.Setting;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import javax.transaction.Transactional;

@Service
@Transactional
public class UserRestServiceImpl implements UserRestService {
    private final WebClient webClient;

    public UserRestServiceImpl(WebClient.Builder webClientBuilder){
        this.webClient = webClientBuilder.baseUrl(Setting.sipegawaiUrl).build();
    }

    @Override
    public BaseResponse getUserStatus(String username) {
        return this.webClient.get().uri("/api/v1/pegawai/" + username).retrieve().bodyToMono(BaseResponse.class).block();
    }
//    @Override
//    public BaseResponse getUserStatus(String username) {
//        return this.webClient
//                .get()
//                .uri("/api/v1/pegawai/" + username)
//                .retrieve()
//                .bodyToMono(BaseResponse.class)
//                .block();
//    }

}

