package com.example.TravelAgency.presentation;

import com.example.TravelAgency.logic.notification.*;
import com.example.TravelAgency.data.model.NotificationTemplate;
import com.example.TravelAgency.logic.voyager.IVoyager;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/voyager")
public class VoyagerController {

    private final IVoyager vs;
    private final INotificationQueueService nqs;
    private final INotificationTemplateService nts;
    private final INotificationSenderService nss;

    @Autowired
    public VoyagerController(IVoyager vs, INotificationQueueService nqs, INotificationTemplateService nts, INotificationSenderService nss) {
        this.vs = vs;
        this.nqs = nqs;
        this.nts = nts;
        this.nss = nss;
    }

    @GetMapping("/signup")
    public ModelAndView showSignupPage() {
        return vs.showSignupPage();
    }

    @PostMapping("/signup")
    public RedirectView  signup(@RequestParam("name") String name,
                         @RequestParam("email") String email,
                         @RequestParam("password") String password,
                         @RequestParam("phone") String phone,
                         Model model) {

        RedirectView redirectView = vs.signup(name, email, password, phone, model);

        NotificationTemplate template = nts.getTemplate("Registration Confirmation");
        if (template != null) {
            Map<String, String> placeholders = new HashMap<>();
            placeholders.put("username", name);

            String content = nts.applyPlaceholders(template, placeholders);

            nqs.queueNotification(email, template.getName(), content);
            nss.sendQueuedNotifications();
        }

        return redirectView;
    }

    @GetMapping("/signin")
    public ModelAndView showSigninPage() {
        return vs.showSigninPage();
    }

    @PostMapping("/signin")
    public ModelAndView signin(@RequestParam("email") String email,
                               @RequestParam("password") String password,
                               Model model) {

        return vs.signin(email, password, model);
    }

    @GetMapping("/forgotPassword")
    public ModelAndView showForgotPasswordPage() {
        return new ModelAndView("forgotPassword");
    }

    @PostMapping("/forgotPassword")
    public RedirectView handleForgotPasswordSubmit(@RequestParam("email") String email) {
        NotificationTemplate template = nts.getTemplate("Forgot Password");
        if (template != null) {
            Map<String, String> placeholders = new HashMap<>();

            String username = vs.getUserByEmail(email).get().getName();
            String password = vs.getUserByEmail(email).get().getPassword();

            placeholders.put("username", username);
            placeholders.put("password", password);

            String content = nts.applyPlaceholders(template, placeholders);

            nqs.queueNotification(email, template.getName(), content);
            nss.sendQueuedNotifications();
        }

        return new RedirectView("/voyager/signin");
    }
}
