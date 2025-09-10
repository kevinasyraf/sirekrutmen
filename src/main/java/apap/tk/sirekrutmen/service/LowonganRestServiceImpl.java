package apap.tk.sirekrutmen.service;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;

import apap.tk.sirekrutmen.model.JenisLowonganModel;
import apap.tk.sirekrutmen.model.LowonganModel;
import apap.tk.sirekrutmen.model.UserModel;
import apap.tk.sirekrutmen.repository.JenisLowonganDb;
import apap.tk.sirekrutmen.repository.LowonganDb;
import apap.tk.sirekrutmen.repository.UserDb;
import apap.tk.sirekrutmen.rest.LowonganDto;
import apap.tk.sirekrutmen.rest.Setting;

@Service
@Transactional
public class LowonganRestServiceImpl implements LowonganRestService {
    private final WebClient webClient;

    @Autowired
    private LowonganDb lowonganDb;

    @Autowired
    private UserDb userDb;

    @Autowired
    private JenisLowonganDb jenisLowonganDb;

    public LowonganRestServiceImpl(WebClient.Builder webClientBuilder) {
        // this.webClient = webClientBuilder.baseUrl(Setting.sipegawaiUrl).build();
        this.webClient = webClientBuilder.baseUrl("https://e5a5eea8-48c9-4c6e-8843-ab87e2f6eaba.mock.pstmn.io").build();
    }

    @Override
    public List<LowonganModel> getAllLowongan() {
        return lowonganDb.findAll();
    }

    @Override
    public LowonganModel createLowongan(LowonganModel lowongan) {
        return lowonganDb.save(lowongan);
    }

	@Override
	public boolean fieldsAreValid(LowonganModel lowongan) {
		try {
            boolean jumlahIsValid = (lowongan.getJumlah() <= Integer.MAX_VALUE) && (lowongan.getJumlah() > 0);
            boolean divisiIsValid = (lowongan.getDivisi().length() >= 2);
            boolean posisiIsValid = (lowongan.getPosisi().length() >= 2);
            boolean kodeIsValid = !(lowongan.getKodeLowongan().equals("")) && (lowongan.getKodeLowongan() != null) && (lowongan.getKodeLowongan().contains("-"));

            return jumlahIsValid && divisiIsValid && posisiIsValid && kodeIsValid;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public LowonganModel fillData(LowonganModel lowonganModel, LowonganDto lowonganDto) {
        if (lowonganModel.getDivisi().length() < 2 || lowonganModel.getPosisi().length() < 2) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Nama divisi atau posisi terlalu pendek atau tidak sesuai!");
        }

        Optional<UserModel> user = userDb.findById(lowonganDto.getUuidUser());
        if (user.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "User dengan id " + lowonganDto.getUuidUser() + " tidak ada!");
        }

        Optional<JenisLowonganModel> jenisLowongan = jenisLowonganDb.findById(lowonganDto.getIdJenisLowongan());
        if (jenisLowongan.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Jenis lowongan dengan id " + lowonganDto.getIdJenisLowongan() + " tidak ada!");
        }

        lowonganModel.setUser(user.get());
        lowonganModel.setJenisLowongan(jenisLowongan.get());
        lowonganModel.setKodeLowongan(createKodeLowongan(lowonganModel));

        return lowonganModel;
    }

    @Override
    public String createKodeLowongan(LowonganModel lowongan) {
        String divisi = lowongan.getDivisi().substring(0, 2).toUpperCase();
        String posisi = lowongan.getPosisi().substring(0, 2).toUpperCase();
        String jenisLowongan = Integer.toString(lowongan.getJenisLowongan().getId());

        String result = getUniqueCode(divisi, posisi, jenisLowongan);
        if (result == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Tidak ada kode unik yang dapat di generate. Ganti divisi, posisi, atau jenisLowongan!");
        }
        return result;

    }

    @Override
    public String getUniqueCode(String divisi, String posisi, String jenisLowongan) {
        Integer num = 1;
        String temp = "01";
        String code = divisi + "-" + posisi + "-" + jenisLowongan + "-";
        if (lowonganDb.findAllByOrderByKodeLowonganDesc().isEmpty()) {
            return code + temp;
        } else {
            while (true) {
                if (lowonganDb.findByKodeLowongan(code + temp).isEmpty()) {
                    return code + temp;
                } else {
                    num++;
                    if (num == 100)
                        return null;
                    temp = String.format("%02d", num);
                }
            }
        }
    }

    @Override
    public LowonganModel fillId(LowonganModel lowonganModel) {
        lowonganModel.setId((new LowonganModel()).getId());
        return lowonganModel;
    }
}
