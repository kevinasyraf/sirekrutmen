package apap.tk.sirekrutmen.service;

import apap.tk.sirekrutmen.model.UserModel;
import apap.tk.sirekrutmen.repository.UserDb;
import apap.tk.sirekrutmen.rest.Setting;
import com.fasterxml.jackson.databind.util.TypeKey;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ReactiveHttpOutputMessage;
import org.springframework.http.client.reactive.ClientHttpRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserter;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import javax.transaction.Transactional;

import java.security.Principal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
public class UserServiceImpl implements UserService{
    private final WebClient webClient;

    public UserServiceImpl(WebClient.Builder webClientBuilder){
        this.webClient = webClientBuilder.baseUrl(Setting.sipegawaiUrl)
//                                        .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                                        .build();
    }

    @Autowired
    private UserDb userDB;

    @Override
    public UserModel addUser(UserModel user) {
        String pass = encrypt(user.getPassword());
        user.setPassword(pass);

        return userDB.save(user);
    }

    @Override
    public String encrypt(String password) {
        String hashedPassword = new BCryptPasswordEncoder().encode(password);
        return hashedPassword;
    }

    @Override
    public UserModel findUser(String user) {
        return userDB.findByUsername(user);
    }

    @Override
    public boolean checkPassword(String password) {
        boolean atleastOneAlpha = password.matches(".*[a-zA-Z]+.*");
        boolean atleastOneNumber = password.matches(".*[0-9]+.*");
        boolean atleastEightChar = password.length() >= 8;
        return atleastOneAlpha && atleastOneNumber && atleastEightChar;
    }

    @Override
    public UserModel findUserById(String id) {
        return userDB.findById(id).get();
    }

    @Override
    public UserModel findByUsername(String username){ return userDB.findByUsername(username);}

    @Override
    public Mono<String> postPegawai(UserModel user,
                                    String nama,
                                    String noTelepon,
                                    String tempatLahir,
                                    String alamat,
                                    String tanggalLahir) {

        Map<String, String> data = new HashMap<>();
        data.put("username", user.getUsername());
        data.put("nama", nama);
        data.put("noTelepon", noTelepon);
        data.put("tempatLahir", tempatLahir);
        data.put("tanggalLahir", tanggalLahir);
        data.put("alamat",alamat);
        data.put("roleId", Long.toString(user.getRole().getId()));

        return this.webClient.post().uri("/api/v1/pegawai")
//                .contentType(MediaType.APPLICATION_JSON)
                .syncBody(data)
                .retrieve()
                .bodyToMono(String.class);
    }

    @Override
    public Mono<String> testPostPegawai() {

        Map<String, String> data = new HashMap<>();
        data.put("username", "bismillahMiko");
        data.put("nama", "Miko Will Survive");
        data.put("noTelepon", "087773371966");
        data.put("tempatLahir", "Jakarta");
        data.put("tanggalLahir", "2000-12-28T13:00");
        data.put("alamat", "Jl Tebet Timur");
        data.put("roleId", "1");

        return this.webClient.post().uri("/api/v1/pegawai")
//                .contentType(MediaType.APPLICATION_JSON)
                .syncBody(data)
                .retrieve()
                .bodyToMono(String.class);
    }

    @Override
    public boolean getUserValidity(String username, Principal principal) {
        boolean usernameNotEmpty = !username.equals("");
        boolean usernameNotNull = (username != null);
        boolean usernameMatchUser = principal.getName().equals(username);
        return usernameNotEmpty && usernameNotNull && usernameMatchUser;
    }
}
