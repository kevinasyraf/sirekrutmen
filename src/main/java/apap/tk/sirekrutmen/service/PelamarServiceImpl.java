package apap.tk.sirekrutmen.service;

import apap.tk.sirekrutmen.model.PelamarModel;
import apap.tk.sirekrutmen.repository.PelamarDB;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class PelamarServiceImpl implements PelamarService {
    @Autowired
    PelamarDB pelamarDB;

    @Override
    public void registerPelamar(PelamarModel pelamar) {
        pelamarDB.save(pelamar);
    }

    @Override
    public List<PelamarModel> getAllPelamar() { return pelamarDB.findAll(); }

    @Override
    public PelamarModel updatePelamar(PelamarModel pelamar){
        if(validatePelamar(pelamar)) {
            pelamarDB.save(pelamar);
        } else {
            return null;
        }
        return pelamar;
    }

	@Override
	public PelamarModel getPelamarById(Long id) {
        try {
            return pelamarDB.findById(id).get();
        } catch (Exception e) {
            return null;
        }
	}

    @Override
    public boolean validatePelamar(PelamarModel pelamar) {
        return !(pelamar.getNoTelepon().matches(".*[a-zA-Z].*"));
    }
}
