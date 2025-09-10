package apap.tk.sirekrutmen.controller;

import apap.tk.sirekrutmen.model.*;
import apap.tk.sirekrutmen.rest.BaseResponse;
import apap.tk.sirekrutmen.service.JenisLowonganService;
import apap.tk.sirekrutmen.service.LowonganService;
import apap.tk.sirekrutmen.service.RoleService;
import apap.tk.sirekrutmen.service.UserService;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClientException;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Controller
public class LowonganController {
    @Autowired
    LowonganService lowonganService;

    @Autowired
    JenisLowonganService jenisLowonganService;

    @Autowired
    UserService userService;

    @GetMapping("/lowongan/create/")
    private String createLowonganFormPage(Principal principal, Model model) {
        try {
            String username = principal.getName();
            UserModel user = userService.findUser(username);
            if(user == null) throw new NoSuchElementException();

            List<JenisLowonganModel> jenisLowongan = jenisLowonganService.getAllJenisLowongan();
            
            model.addAttribute("user", user);
            model.addAttribute("fail", false);
            model.addAttribute("lowongan", new LowonganModel());
            model.addAttribute("jenisLowongan", jenisLowongan);
    
            return "form-create-lowongan";
        } catch (Exception e) {
            model.addAttribute("status", "Anda bukan seorang pelamar!");
            return "redirect:/";
        }
    }

    @PostMapping("/lowongan/create/confirmation")
    private String createLowonganSubmit(@ModelAttribute LowonganModel lowonganModel, Principal principal, Model model) {
        try {
            String username = principal.getName();
            if(!lowonganService.fieldsAreValid(lowonganModel)) throw new Exception("Invalid input");
            
            UserModel user = userService.findUser(username);
            if(user == null) throw new NoSuchElementException();

            lowonganModel.setUser(user);
            lowonganService.addLowongan(lowonganModel);
            model.addAttribute("success", true);
            model.addAttribute("lowongan", lowonganModel);
            model.addAttribute("userId", lowonganModel.getUser().getId());
            model.addAttribute("jenisLowongan", lowonganModel.getJenisLowongan().getNama());
            
            return "pendaftaran-lowongan";
        } catch (Exception e) {
            String username = principal.getName();
            UserModel user = userService.findUser(username);
            List<JenisLowonganModel> jenisLowongan = jenisLowonganService.getAllJenisLowongan();

            model.addAttribute("fail", true);
            model.addAttribute("user", user);
            model.addAttribute("lowongan", new LowonganModel());
            model.addAttribute("jenisLowongan", jenisLowongan);
            
            return "form-create-lowongan";
        }
    }

    @GetMapping("/lowongan/update/{id}")
    private String updateLowonganFormPage(
            @PathVariable(value = "id") Integer id,
            Model model
    ) {
        List<JenisLowonganModel> jenisLowongan = jenisLowonganService.getAllJenisLowongan();
        LowonganModel lowongan = lowonganService.getLowonganById(id);
        List<LamaranModel> listLamaran = lowongan.getListLamaran();
        boolean pelamarExist = false;
        for (LamaranModel lamaran : listLamaran) {
            if (lamaran.getPelamarModel() != null) {
                pelamarExist = true;
            }
        }
        model.addAttribute("lowongan", lowongan);
        model.addAttribute("jenisLowongan", jenisLowongan);

        if (pelamarExist) {
            return "constraint-update-lamaran";
        }
        else {
            return "form-update-lowongan";
        }

    }

    @PostMapping("/lowongan/update")
    private String updateLowonganSubmit(
            @ModelAttribute LowonganModel lowongan,
            Model model
    ) {
        LowonganModel updatedLowongan = lowonganService.updateLowongan(lowongan);
        model.addAttribute("lowongan", updatedLowongan);

        return "update-lowongan";
    }

    @RequestMapping("/lowongan/delete/{id}")
    private String deleteLowongan (
            @PathVariable Integer id,
            Model model
    ) {
        List<JenisLowonganModel> jenisLowongan = jenisLowonganService.getAllJenisLowongan();
        LowonganModel lowongan = lowonganService.getLowonganById(id);
        List<LamaranModel> listLamaran = lowongan.getListLamaran();
        boolean pelamarStatus = false;
        for (LamaranModel lamaran : listLamaran) {
            if (lamaran.getStatus() == 0 || lamaran.getStatus() == 1) {
                pelamarStatus = true;
            }
        }
        if (pelamarStatus) {
            return "constraint-delete-lowongan";
        } else {
            lowonganService.deleteLowonganById(id);
            model.addAttribute("id", id);
            return "delete-lowongan";
        }
    }

    @GetMapping("/lowongan/detail/{id}")
    private String detailLowongan(
            @PathVariable Integer id,
            Authentication auth,
            Model model
    ) {
        LowonganModel lowongan = lowonganService.getLowonganById(id);
        Integer idJenisLowongan = lowongan.getJenisLowongan().getId();
        String usernamePembuat = lowongan.getUser().getUsername();
        model.addAttribute("lowongan", lowongan);
        model.addAttribute("idJenisLowongan", idJenisLowongan);
        model.addAttribute("usernamePembuat", usernamePembuat);

        UserModel user = userService.findByUsername(auth.getName());
        Long role = user.getRole().getId();
        List<LowonganModel> allLowongan = lowonganService.getAllLowongan();

        if(role == 1 || role == 7 || role == 2){
            model.addAttribute("listLowongan", allLowongan);
            model.addAttribute("stafRekrutmen", false);
            model.addAttribute("pelamar", role == 7? true:false);
        }

        return "detail-lowongan";
    }


    @GetMapping(value = "/lowongan/view-all")
    private String viewAllLowongan(
            Authentication auth,
            Model model
    ){
        UserModel user = userService.findByUsername(auth.getName());
        Long role = user.getRole().getId();
        List<LowonganModel> allLowongan = lowonganService.getAllLowongan();

        if(role == 1 || role == 7 || role == 2){
            model.addAttribute("listLowongan", allLowongan);
            model.addAttribute("stafRekrutmen", false);
            model.addAttribute("pelamar", role == 7? true:false);
        } else {
            List<LowonganModel> lowonganStaf = new ArrayList<LowonganModel>();
            for(LowonganModel lowongan : allLowongan){
                if(lowongan.getUser().getUsername().equals(user.getUsername())){
                    lowonganStaf.add(lowongan);
                }
            }
            model.addAttribute("listLowongan", lowonganStaf);
            model.addAttribute("stafRekrutmen", true);
        }
        return "viewall-lowongan";
    }

}
