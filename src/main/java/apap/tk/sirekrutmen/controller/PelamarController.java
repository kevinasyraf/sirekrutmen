package apap.tk.sirekrutmen.controller;

import apap.tk.sirekrutmen.model.PelamarModel;
import apap.tk.sirekrutmen.model.UserModel;
import apap.tk.sirekrutmen.service.PelamarService;
import apap.tk.sirekrutmen.service.RoleService;
import apap.tk.sirekrutmen.service.UserService;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;
import java.util.NoSuchElementException;

@Controller
public class PelamarController {
    @Autowired
    PelamarService pelamarService;

    @Autowired
    UserService userService;

    @Autowired
    RoleService roleService;

    @GetMapping("/pelamar/register")
    private String registerPelamarFormPage(Model model) {
        model.addAttribute("pelamar", new PelamarModel());
        model.addAttribute("user", new UserModel());

        return "form-pendaftaran-pelamar";
    }

    @PostMapping("/pelamar/register")
    private String registerPelamarSubmit(
            @ModelAttribute PelamarModel pelamar,
            @ModelAttribute UserModel user,
            Model model
    ) {
        user.setRole(roleService.findById((long) 7));
        UserModel userAdded = userService.addUser(user);
        pelamar.setUser(userAdded);
        System.out.println(userAdded.getId());
        System.out.println(pelamar);
        pelamarService.registerPelamar(pelamar);
        model.addAttribute("userId", userAdded.getId());
        model.addAttribute("pelamar", pelamar);

        return "pendaftaran-pelamar";
    }

    @GetMapping("/pelamar/update")
    private String updatePelamarFormPage(Principal principal, Model model) {
        try {
            String username = principal.getName();
            if(username == null) throw new NoSuchElementException();

            UserModel user = userService.findUser(username);
            if(user == null) throw new Exception("No Matching User");

            PelamarModel pelamar = user.getPelamar();
            if(pelamar == null) throw new Exception("No Matching Pelamar");

            model.addAttribute("pelamar", pelamar);
            return "form-update-pelamar";
        } catch (Exception e) {
            return "redirect:/";
        }
    }

    @PostMapping("/pelamar/update")
    private String updatePelamarSubmit(@ModelAttribute PelamarModel pelamar, Model model) {
        try {
            PelamarModel pelamarUpdated = pelamarService.updatePelamar(pelamar);
            if(pelamarUpdated == null) throw new Exception("Invalid Input");

            model.addAttribute("success", true);
            model.addAttribute("pelamar", pelamar);
            model.addAttribute("userId", pelamar.getUser().getId());
        } catch (Exception e) {
            model.addAttribute("success", false);
            model.addAttribute("pelamar", pelamar);
            model.addAttribute("userId", pelamar.getUser().getId());
        }
        
        return "update-pelamar";
    }
}
