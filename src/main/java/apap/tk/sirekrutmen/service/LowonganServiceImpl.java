package apap.tk.sirekrutmen.service;

import apap.tk.sirekrutmen.model.LowonganModel;
import apap.tk.sirekrutmen.repository.LowonganDb;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class LowonganServiceImpl implements LowonganService {

    @Autowired
    LowonganDb lowonganDb;
    
    @Override
    public void addLowongan(LowonganModel lowongan) {
        lowongan.setKodeLowongan(createKodeLowongan(lowongan));
        lowonganDb.save(lowongan);
    }

    @Override
    public LowonganModel getLowonganById(Integer id) {
        return lowonganDb.findById(id).get();
    }

    @Override
    public LowonganModel updateLowongan(LowonganModel lowongan) {
        lowonganDb.save(lowongan);
        return lowongan;
    }

    @Override
    public void deleteLowonganById(Integer id) {
        lowonganDb.deleteById(id);
    }

	@Override
	public boolean fieldsAreValid(LowonganModel lowongan) {
		try {
            boolean jumlahIsValid = (lowongan.getJumlah() <= Integer.MAX_VALUE) && (lowongan.getJumlah() > 0);
            boolean divisiIsValid = (lowongan.getDivisi().length() >= 2) && (lowongan.getDivisi() != null);
            boolean posisiIsValid = (lowongan.getPosisi().length() >= 2) && (lowongan.getPosisi() != null);

            return jumlahIsValid && divisiIsValid && posisiIsValid;
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public String createKodeLowongan(LowonganModel lowongan) {
        try {
            String divisi = lowongan.getDivisi().substring(0, 2).toUpperCase();
            String posisi = lowongan.getPosisi().substring(0, 2).toUpperCase();
            String jenisLowongan = Integer.toString(lowongan.getJenisLowongan().getId());
    
            String result = getUniqueCode(divisi, posisi, jenisLowongan);
            if (result == null) throw new Exception();
            return result;
        } catch (Exception e) {
            return null;
        }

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
    public List<LowonganModel> getAllLowongan() {
        return lowonganDb.findAll();
    }

}
