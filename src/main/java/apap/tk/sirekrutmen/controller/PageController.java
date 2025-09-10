package apap.tk.sirekrutmen.controller;

import apap.tk.sirekrutmen.model.LamaranModel;
import apap.tk.sirekrutmen.model.LowonganModel;
import apap.tk.sirekrutmen.model.PelamarModel;
import apap.tk.sirekrutmen.model.UserModel;
import apap.tk.sirekrutmen.service.LamaranService;
import apap.tk.sirekrutmen.service.LowonganService;
import apap.tk.sirekrutmen.service.PelamarService;
import apap.tk.sirekrutmen.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

@Controller
public class PageController {
    @Autowired
    LowonganService lowonganService;

    @Autowired
    PelamarService pelamarService;

    @Autowired
    UserService userService;

    @Autowired
    LamaranService lamaranService;

    @RequestMapping("/")
    public String home(
            Authentication auth,
            Model model){

        UserModel user = userService.findByUsername(auth.getName());
        Long role = user.getRole().getId();

        List<LowonganModel> allLowongan = lowonganService.getAllLowongan();
        List<PelamarModel> allPelamar = pelamarService.getAllPelamar();
        List<LamaranModel> allLamaran = lamaranService.getAllLamaran();

        if(role == 1 || role == 2 || role == 3 || role == 4 || role == 6){
            model.addAttribute("listPelamar", allPelamar);
            model.addAttribute("listLamaran", allLamaran);
            model.addAttribute("listLowongan", allLowongan);
        }else if(role == 7){
            List<LamaranModel> lamaranDilamar = new ArrayList<LamaranModel>();
            for(LamaranModel lamaran : allLamaran){
                if(lamaran.getPelamarModel().getUser().getUsername().equals(auth.getName())){
                    lamaranDilamar.add(lamaran);
                }
            }
            model.addAttribute("listLamaran", lamaranDilamar);
            model.addAttribute("listLowongan", allLowongan);
            model.addAttribute("listPelamar", allPelamar);
        }else if(role == 5){
            model.addAttribute("listPelamar", allPelamar);
            model.addAttribute("listLamaran", allLamaran);
            List<LowonganModel> lowonganDibuat = new ArrayList<LowonganModel>();
            for(LowonganModel lowongan : allLowongan){
                if(lowongan.getUser().getUsername().equals(auth.getName())){
                    lowonganDibuat.add(lowongan);
                }
            }
            model.addAttribute("listLowongan", lowonganDibuat);
        }

        model.addAttribute("role", role);
        return "home";
    }

    @RequestMapping("/login")
    public String login(Authentication authentication) {
        if(authentication == null){ 
            return "login";
        } else {
            return "redirect:/";
        }
    }
        

    @RequestMapping("/statistikgaji")
    public String statistikGaji() {return "statistik-gaji";}
}
