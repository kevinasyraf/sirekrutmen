package apap.tk.sirekrutmen.controller;


import apap.tk.sirekrutmen.model.RoleModel;
import apap.tk.sirekrutmen.model.UserModel;
import apap.tk.sirekrutmen.rest.BaseResponse;
import apap.tk.sirekrutmen.rest.UserDetail;
import apap.tk.sirekrutmen.service.*;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClientException;
import reactor.core.publisher.Mono;

import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;
import java.security.Principal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;


@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private UserRestService userRestService;

    @Autowired
    private RoleService roleService;

    @GetMapping(value = "/add")
    private  String addUserForm(Model model){
        UserModel user = new UserModel();
        List<RoleModel> listRole = roleService.findAll();

        model.addAttribute("user", user);
        model.addAttribute("listRole", listRole);

        return "form-pendaftaran-user";
    }

    @PostMapping(value = "/add")
    private String addUserSubmit(
            @ModelAttribute UserModel user,
            @RequestParam("nama") String nama,
            @RequestParam("noTelepon") String noTelepon,
            @RequestParam("tempatLahir") String tempatLahir,
            @RequestParam("tanggalLahir") String tanggalLahir,
            @RequestParam("alamat") String alamat,
            Model model) {
        try{
            if(userService.checkPassword(user.getPassword()) == true){
                UserModel addedUser = userService.addUser(user);
                model.addAttribute("user", addedUser);
                model.addAttribute("berhasil", "User berhasil ditambahkan");
                model.addAttribute("noTelepon", noTelepon);
                model.addAttribute("nama", nama);
                model.addAttribute("tempatLahir", tempatLahir);
                model.addAttribute("alamat", alamat);

                SimpleDateFormat readingFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
                SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");

                try {
                    Date date = readingFormat.parse(tanggalLahir);
                    model.addAttribute("tanggalLahir", outputFormat.format(date));
                } catch (Exception e){
                    System.out.println("parse failed");
                }

                Mono<String> response = userService.postPegawai(addedUser, nama, noTelepon, tempatLahir, alamat, tanggalLahir);
                System.out.println(response.block());

            }else{
                model.addAttribute("user", user);
                model.addAttribute("failed", "Password harus terdiri dari minimal 8 karakter yang mengandung huruf kapital, angka dan huruf kecil");
            }
            return "pendaftaran-user";

        } catch(Exception e){
            List<RoleModel> listRole = roleService.findAll();
            UserModel newUser = new UserModel();

            model.addAttribute("user", newUser);
            model.addAttribute("listRole", listRole);
            model.addAttribute("usernameTaken", true);

            return "form-pendaftaran-user";
        }
    }

    @GetMapping(value = "/test-post")
    private Mono<String> postPegawai(){
        Mono<String> response = userService.testPostPegawai();

        return response;
    }
//    @RequestMapping(value = "/info-pengguna", method = RequestMethod.GET)
//    private String infoPengguna(HttpServletRequest request, Model model)throws WebClientException {
//        UserModel user = userService.findUser(request.getUserPrincipal().getName());
//        ObjectMapper mapper = new ObjectMapper();
//        String json = userRestService.getUserStatus(user.getUsername());
//        System.out.println(json);
//
//        try{
//            BaseResponse baseResponse = mapper.readValue(json, BaseResponse.class);
//            System.out.println(baseResponse.getResult());
//            UserDetail userDetail = mapper.treeToValue(baseResponse.getResult(), UserDetail.class);
//            System.out.println(userDetail.getUsername());
//            System.out.println(userDetail.getIdPegawai());
//            model.addAttribute("info-pengguna", userDetail);
//        } catch(Exception e){
//            System.out.println(e);
//        }
//        return "info-pengguna";
//    }

    @RequestMapping(value = "/user-profile", method = RequestMethod.GET)
    private String getUserProfile(Authentication auth, Model model) throws WebClientException {
        UserModel user = userService.findByUsername(auth.getName());
        try{
            BaseResponse baseResponse = userRestService.getUserStatus(auth.getName());
            Object userDetail = baseResponse.getResult();
            model.addAttribute("isUser", true);
            model.addAttribute("userDetail", userDetail);
        }catch (WebClientException webClientException){ }
        model.addAttribute("username", user.getUsername());
        model.addAttribute("role", roleService.findById(user.getRole().getId()).getRole());

        return "info-pengguna";
    }

}