package com.example.TravelAgency.logic.voyager;

import com.example.TravelAgency.data.model.Voyager;
import com.example.TravelAgency.data.repo.VoyagerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;
import org.springframework.ui.Model;

import java.util.Optional;

@Service
public class VoyagerService implements IVoyager {

    private final VoyagerRepo vr;

    @Autowired
    public VoyagerService(VoyagerRepo vr) {
        this.vr = vr;
    }

    public ModelAndView showSignupPage() {
        return new ModelAndView("signup");
    }

    public RedirectView signup(String name,
                         String email,
                         String password,
                         String phone,
                         Model model) {

        Optional<Voyager> existingUser = vr.findByEmail(email);
        if (existingUser.isPresent()) {
            model.addAttribute("message", "Email already exists! Please sign in.");
            return new RedirectView("/voyager/signin");
        }

        Voyager voyager = new Voyager(name, email, password, phone);
        vr.save(voyager);

        model.addAttribute("message", "Signup successful! Please sign in.");
        return new RedirectView("/voyager/signin");
    }

    public ModelAndView showSigninPage() {
        return new ModelAndView("signin");
    }

    public ModelAndView signin(String email, String password, Model model) {

        Optional<Voyager> voyagerOptional = vr.findByEmail(email);

        if (voyagerOptional.isPresent()) {
            Voyager voyager = voyagerOptional.get();

            if (voyager.getPassword().equals(password)) {
                model.addAttribute("message", "Welcome back, " + voyager.getName() + "!");
                return new ModelAndView("/dashboard");
            } else {
                model.addAttribute("message", "Invalid password! Please try again.");
            }
        } else {
            model.addAttribute("message", "Account not found! Please sign up.");
        }

        return showSigninPage();
    }

    public Optional<Voyager> getUserById() {
        return vr.findById(1L);
    }

    public Optional<Voyager> getUserByEmail(String email) {
        return vr.findByEmail(email);
    }

    public void increaseNONR(String email) {
        vr.incrementNotificationCount(email);
    }

    public String findMostNotifiedEmail() {
        return vr.findMostNotifiedEmail();
    }
}
