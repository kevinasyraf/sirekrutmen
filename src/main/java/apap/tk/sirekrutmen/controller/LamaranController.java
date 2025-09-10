package apap.tk.sirekrutmen.controller;


import apap.tk.sirekrutmen.model.UserModel;
import apap.tk.sirekrutmen.rest.OnBoardingDetail;
import apap.tk.sirekrutmen.rest.OnBoardingDetailResponse;
import apap.tk.sirekrutmen.service.OnBoardingService;
import apap.tk.sirekrutmen.service.UserService;
import apap.tk.sirekrutmen.model.LowonganModel;
import apap.tk.sirekrutmen.model.PelamarModel;
import apap.tk.sirekrutmen.service.LowonganService;
import apap.tk.sirekrutmen.service.PelamarService;
import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import apap.tk.sirekrutmen.model.LamaranModel;
import apap.tk.sirekrutmen.service.LamaranService;

import java.time.LocalDate;
import java.util.List;

@Controller
public class LamaranController {

    @Autowired
    LamaranService lamaranService;

    @Autowired
    UserService userService;

    @Autowired
    OnBoardingService onBoardingService;

    @Autowired
    LowonganService lowonganService;

    @Autowired
    PelamarService pelamarService;

    @GetMapping("/lamaran/create/{lowonganId}")
    public String createLamaranPage(@PathVariable(value = "lowonganId") Integer id,
                                    Authentication auth,
                                    Model model
    ) {
        UserModel user = userService.findByUsername(auth.getName());
        PelamarModel pelamar = user.getPelamar();
        LamaranModel lamaran = new LamaranModel();
        LowonganModel lowongan = lowonganService.getLowonganById(id);
        lamaran.setLowonganModel(lowongan);
        model.addAttribute("lowongan", lowongan);
        model.addAttribute("lamaran", lamaran);
        model.addAttribute("pelamar", pelamar);
        model.addAttribute("user", user);

        return "form-create-lamaran";
    }

    @PostMapping("/lamaran/create")
    public String createLamaranSubmit(
            @ModelAttribute LamaranModel lamaran,
            Authentication auth,
            Model model
    ) {
        LocalDate date = LocalDate.now();
        UserModel user = userService.findByUsername(auth.getName());
        PelamarModel pelamar = user.getPelamar();
        lamaran.setPelamarModel(pelamar);
        lamaran.setTanggalDiterima(date);
        lamaranService.addLamaran(lamaran);
        model.addAttribute("lamaran", lamaran);

        return "create-lamaran";
    }

    @GetMapping("/lamaran/delete")
    public String deleteLamaranPage(Model model){
        model.addAttribute("lamaranDitolakIsEmpty", true);
        try {
            List<LamaranModel> listLamaran = lamaranService.getLamaranDitolak();
            model.addAttribute("allLamaran", listLamaran);
            if(listLamaran == null || listLamaran.isEmpty()){
                throw new Exception("Lamaran is empty");
            }
            model.addAttribute("lamaranDitolakIsEmpty", false);
        } catch (Exception e){
            System.out.println("\n\n\nEMPTY\n\n\n");
        }

        return "form-delete-lamaran";
    }

    @PostMapping("/lamaran/delete/{id}")
    public String deleteLamaran(@PathVariable(value = "id") Long id, Model model){
        model.addAttribute("success", false);
        try {
            LamaranModel lamaran = lamaranService.getLamaranByID(id);
            boolean success = lamaranService.deleteLamaranById(id);
            if(!success){
                throw new Exception("Failed");
            }
            model.addAttribute("lamaran", lamaran);
            model.addAttribute("success", true);
        } catch (Exception e){
            System.out.println("\n\n\nFailed!!!\n\n\n");
        }

        return "delete-lamaran";
    }

    @GetMapping("/lamaran/update")
    public String ubahStatusLamaran(Model model, Authentication auth) {
        List<LamaranModel> listLamaran = lamaranService.getAllLamaran();
        UserModel user = userService.findByUsername(auth.getName());
        Long role = user.getRole().getId();

        model.addAttribute("listLamaran", listLamaran);
        model.addAttribute("role", role);

        return "list-ubah-status-lamaran";
    }

    @GetMapping("/lamaran/update/{id}")
    public String ubahStatusLamaranForm(
            @PathVariable Long id,
            Authentication auth,
            Model model) {
        LamaranModel lamaran = lamaranService.getLamaranByID(id);
        UserModel user = userService.findByUsername(auth.getName());
        Long role = user.getRole().getId();

        model.addAttribute("lamaran", lamaran);
        model.addAttribute("role", role);

        return "form-ubah-status-lamaran";
    }

    @PostMapping("lamaran/update")
    public String ubahStatusLamaranSubmit(
            @ModelAttribute LamaranModel lamaran,
            Model model
    ) {
        if (lamaran.getStatus() == 2) {
            LocalDate tanggalDiterima = LocalDate.now();
            lamaran.setTanggalDiterima(tanggalDiterima);
        }
        LamaranModel lamaranUpdated = lamaranService.updateLamaran(lamaran);
        model.addAttribute("lamaran", lamaranUpdated);

        OnBoardingDetail pelatihan = lamaranService.requestOnBoarding(lamaran);
        OnBoardingDetailResponse pelatihanResponse = onBoardingService.buatPelatihan(pelatihan);

        if (pelatihanResponse.getStatus().equals("200")){
            model.addAttribute("message", "success");
            System.out.println("success");
        }
        if (pelatihanResponse.getStatus().equals("400")){
            model.addAttribute("message", "failed");
            System.out.println("failed");
        }

        System.out.println(pelatihanResponse.getStatus());
        System.out.println(pelatihanResponse.getResult());
        System.out.println(pelatihanResponse.getResult());

        return "ubah-status-lamaran";
    }
}
