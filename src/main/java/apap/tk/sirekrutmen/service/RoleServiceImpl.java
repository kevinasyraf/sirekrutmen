package apap.tk.sirekrutmen.service;

import apap.tk.sirekrutmen.model.RoleModel;
import apap.tk.sirekrutmen.repository.RoleDb;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class RoleServiceImpl implements RoleService{
    @Autowired
    private RoleDb roleDb;

    @Override
    public List<RoleModel> findAll(){
        return roleDb.findAll();
    }

    @Override
    public RoleModel findById(Long id) {
        return roleDb.findById(id).get();
    }
}