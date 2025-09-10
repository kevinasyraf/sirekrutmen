package apap.tk.sirekrutmen.service;

import java.util.List;

import apap.tk.sirekrutmen.repository.LowonganDb;
import apap.tk.sirekrutmen.rest.OnBoardingDetail;
import apap.tk.sirekrutmen.rest.OnBoardingDetailResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import apap.tk.sirekrutmen.service.OnBoardingService;

import apap.tk.sirekrutmen.model.LamaranModel;
import apap.tk.sirekrutmen.repository.LamaranDb;

@Service
@Transactional
public class LamaranServiceImpl implements LamaranService {

    @Autowired
    LamaranDb lamaranDb;

    @Autowired
    LowonganDb lowonganDb;

    @Override
    public void addLamaran(LamaranModel lamaran) {
        lamaranDb.save(lamaran);
    }

    @Override
    public boolean deleteLamaranById(Long id) {
        try {
            LamaranModel lamaran = lamaranDb.findById(id).get();
            if(lamaran.getStatus() != 3) throw new Exception("Status is not 'ditolak'");
            lamaranDb.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

	@Override
	public List<LamaranModel> getLamaranDitolak() {
		return lamaranDb.findByStatus(3).get();
	}

    @Override
    public LamaranModel getLamaranByID(Long id) {
        return lamaranDb.findById(id).get();
    }

    @Override
    public List<LamaranModel> getAllLamaran() { return lamaranDb.findAll(); }

    @Override
    public LamaranModel updateLamaran(LamaranModel lamaran) {
        lamaranDb.save(lamaran);
        return lamaran;
    }

    @Override
    public OnBoardingDetail requestOnBoarding(LamaranModel lamaran) {
        if (lamaranDb.countByLowonganModel(lamaran.getLowonganModel()) == lamaran.getLowonganModel().getJumlah()) {
            OnBoardingDetail pelatihan = new OnBoardingDetail();
            pelatihan.setNamaPelatihan("Pelatihan Untuk Anda yang Merasa Lelah");
            pelatihan.setDeskripsi("Dari judul udah ngerti lah ya");
            pelatihan.setKapasitas(50);
            pelatihan.setStatusPersetujuan(0);
            pelatihan.setTanggalMulai("2020-12-02");
            pelatihan.setTanggalSelesai("2020-12-04");
            pelatihan.setWaktuMulai("21:40:00");
            pelatihan.setWaktuSelesai("22:30:00");
            pelatihan.setTrainerModel((long) 1);
            pelatihan.setUserPengajuModel("yuyu");

            return pelatihan;
        }
        return null;
    }
}
