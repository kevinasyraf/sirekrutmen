package apap.tk.sirekrutmen.restcontroller;
import apap.tk.sirekrutmen.model.PelamarModel;
import apap.tk.sirekrutmen.rest.BaseResponse;
import apap.tk.sirekrutmen.rest.KaryawanDto;
import apap.tk.sirekrutmen.service.PelamarRestService;
import apap.tk.sirekrutmen.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

import javax.validation.Valid;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/v1")
public class PelamarRestController {
    @Autowired
    private PelamarRestService pelamarRestService;

    @Autowired
    private UserService userService;

    @GetMapping(value = "/karyawan-diterima")
    private BaseResponse<List<KaryawanDto>> retrieveKaryawanDiterima() {
        BaseResponse<List<KaryawanDto>> response = new BaseResponse<>();
        response.setResult(pelamarRestService.retrieveListKaryawanDiterima());
        response.setStatus(200);
        response.setMessage("success");
        return response;
    }

//    @GetMapping(value = "/test-tambah-karyawan")
//    private Mono<String> postKaryawan() { return userService.postPegawai(); }

}
