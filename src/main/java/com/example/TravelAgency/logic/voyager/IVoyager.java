package com.example.TravelAgency.logic.voyager;

import com.example.TravelAgency.data.model.Voyager;
import org.springframework.ui.Model;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Optional;

public interface IVoyager {

    ModelAndView showSignupPage();

    RedirectView signup(String name, String email, String password, String phone, Model model);

    ModelAndView showSigninPage();

    ModelAndView signin(String email, String password, Model model);

    Optional<Voyager> getUserById();

    Optional<Voyager> getUserByEmail(String email);

    void increaseNONR(String email);

    String findMostNotifiedEmail();
}
