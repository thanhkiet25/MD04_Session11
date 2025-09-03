package com.ra.controller;

import com.ra.dto.UserDtoLogin;
import com.ra.dto.UserDtoRegister;
import com.ra.model.User;
import com.ra.repository.UserRepository;
import com.ra.service.UserService;
import jakarta.validation.Valid;
import lombok.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletResponse;

@Controller
@RequestMapping("/")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("userLogin", new UserDtoLogin());
        return "login";
    }

   @PostMapping("/login")
    public String handleLogin(HttpServletResponse response, @Valid @ModelAttribute UserDtoLogin userDtoLogin, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("userLogin", new UserDtoLogin());
            return "login";
        }
        User user = userService.login(userDtoLogin);
        if (user != null) {
            model.addAttribute("user", user);
            return  "redirect:/";
        }else{
            model.addAttribute("userLogin", new UserDtoLogin());
            model.addAttribute("message","userName or password is invalid");
            return "login";
        }
   }

   @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("userRegister", new UserDtoRegister());
        return "register";

   }

   @PostMapping("/register")
    public String handleRegister(HttpServletResponse response, @Valid @ModelAttribute UserDtoRegister userDtoRegister, BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("userRegister", new UserDtoRegister());
            return "register";
        }
        User user = userService.register(userDtoRegister);
        if (user != null) {
            redirectAttributes.addFlashAttribute("message","Đăng ký thành công");
            return "redirect:/login";
        }else{
          model.addAttribute("message","Đăng ký thất bại");
          return "register";
        }
   }

}
