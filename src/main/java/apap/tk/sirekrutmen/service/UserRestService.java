package apap.tk.sirekrutmen.service;

import apap.tk.sirekrutmen.model.UserModel;
import apap.tk.sirekrutmen.rest.BaseResponse;

public interface UserRestService {
    BaseResponse getUserStatus(String username);
}
