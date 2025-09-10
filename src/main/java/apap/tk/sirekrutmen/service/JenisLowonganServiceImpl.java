package apap.tk.sirekrutmen.service;

import apap.tk.sirekrutmen.model.JenisLowonganModel;
import apap.tk.sirekrutmen.repository.JenisLowonganDb;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class JenisLowonganServiceImpl implements JenisLowonganService {
    @Autowired
    JenisLowonganDb jenisLowonganDb;

    @Override
    public List<JenisLowonganModel> getAllJenisLowongan() {
        return jenisLowonganDb.findAll();
    }
}
