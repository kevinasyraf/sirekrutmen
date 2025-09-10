package apap.tk.sirekrutmen.service;

import apap.tk.sirekrutmen.model.RoleModel;

import java.util.List;

public interface RoleService {
    List<RoleModel> findAll();
    RoleModel findById(Long id);
}

