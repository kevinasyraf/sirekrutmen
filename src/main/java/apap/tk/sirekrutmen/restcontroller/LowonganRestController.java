package apap.tk.sirekrutmen.restcontroller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.ParseException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;

import org.modelmapper.ModelMapper;

import apap.tk.sirekrutmen.model.LowonganModel;
import apap.tk.sirekrutmen.rest.BaseResponse;
import apap.tk.sirekrutmen.rest.LowonganDto;
import apap.tk.sirekrutmen.service.LowonganRestService;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/lowongan")
public class LowonganRestController {
    @Autowired
    private LowonganRestService lowonganRestService;

    @Autowired
    private ModelMapper modelMapper;

    private LowonganModel convertToEntity(LowonganDto lowonganDto) throws ParseException {
        LowonganModel lowonganModel = modelMapper.map(lowonganDto, (new LowonganModel()).getClass());
        lowonganModel = lowonganRestService.fillId(lowonganModel);
        return lowonganModel;
    }

    @GetMapping(value = "/get-all")
    private BaseResponse<List<LowonganModel>> retrieveListLowongan() {
        BaseResponse<List<LowonganModel>> response = new BaseResponse<>();
        response.setResult(lowonganRestService.getAllLowongan());
        response.setStatus(200);
        response.setMessage("success");
        return response;
    }

    @PostMapping(value = "/create")
    private BaseResponse<LowonganModel> createLowongan(@Valid @RequestBody LowonganDto lowongan, BindingResult bindingResult) {
        BaseResponse<LowonganModel> response = new BaseResponse<>();

        if (bindingResult.hasFieldErrors()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Request body has invalid or missing field!");
        } else {
            LowonganModel lowonganModel = convertToEntity(lowongan);
            lowonganModel = lowonganRestService.fillData(lowonganModel, lowongan);

            if(!(lowonganRestService.fieldsAreValid(lowonganModel))) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Request body has invalid values!");
            lowonganModel = lowonganRestService.createLowongan(lowonganModel);
            response.setResult(lowonganModel);
            response.setStatus(200);
            response.setMessage("success");
            return response;
        }
    }
}
