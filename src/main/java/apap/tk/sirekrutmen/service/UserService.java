package apap.tk.sirekrutmen.service;

import apap.tk.sirekrutmen.model.UserModel;

import java.security.Principal;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public interface UserService {
    UserModel addUser(UserModel user);
    public String encrypt(String password);
    UserModel findUser(String user);
    boolean checkPassword(String password);
    UserModel findUserById(String id);
    Mono<String> postPegawai(UserModel user,
                             String nama,
                             String noTelepon,
                             String tempatLahir,
                             String alamat,
                             String tanggalLahir);
    Mono<String> testPostPegawai();
    UserModel findByUsername(String username);

    boolean getUserValidity(String username, Principal principal);
}

