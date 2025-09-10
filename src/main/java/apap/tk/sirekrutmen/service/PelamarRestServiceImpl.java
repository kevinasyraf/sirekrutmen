package apap.tk.sirekrutmen.service;

import apap.tk.sirekrutmen.model.LamaranModel;
import apap.tk.sirekrutmen.model.PelamarModel;
import apap.tk.sirekrutmen.repository.LamaranDb;
import apap.tk.sirekrutmen.repository.PelamarDB;
import apap.tk.sirekrutmen.rest.KaryawanDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import javax.transaction.Transactional;
import java.util.*;

@Service
@Transactional
public class PelamarRestServiceImpl implements PelamarRestService {
    @Autowired
    private PelamarDB pelamarDb;

    @Autowired
    private LamaranDb lamaranDb;

    @Override
    public List<KaryawanDto> retrieveListKaryawanDiterima() {
        List<LamaranModel> allLamaran = lamaranDb.findAll();
        List<KaryawanDto> listKaryawanDto = new ArrayList<KaryawanDto>();

        for(LamaranModel lamaran: allLamaran){
            if(lamaran.getStatus() == 2){
                PelamarModel pelamar = pelamarDb.findById(lamaran.getPelamarModel().getId()).get();
                KaryawanDto karyawan = new KaryawanDto();
                karyawan.setIdPelamar(pelamar.getId());
                karyawan.setAlamat(pelamar.getAlamat());
                karyawan.setNamaPelamar(pelamar.getNamaPelamar());
                karyawan.setNoTelepon(pelamar.getNoTelepon());
                karyawan.setTanggalLahir(pelamar.getTanggalLahir());
                karyawan.setTempatLahir(pelamar.getTempatLahir());
                karyawan.setDivisi(lamaran.getLowonganModel().getDivisi());
                listKaryawanDto.add(karyawan);
            }
        }

        return  listKaryawanDto;
    }
}
