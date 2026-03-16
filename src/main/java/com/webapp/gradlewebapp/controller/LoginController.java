package com.webapp.gradlewebapp.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.webapp.gradlewebapp.services.LoginService;

@Controller
@SessionAttributes("name")
public class LoginController {
    private static final Logger logger = LogManager.getLogger(LoginController.class);

    @Autowired
    LoginService service;
 
    @RequestMapping(value="/login", method = RequestMethod.GET)
    public String showLoginPage(ModelMap model){
        return "login";
    }
 
    @RequestMapping(value="/login", method = RequestMethod.POST)
    public String showWelcomePage(ModelMap model, @RequestParam(name = "username") String username, @RequestParam(name = "password") String password){
 
        info("User Name :"+username + "\n Password :"+password);

        debug("debug-User Name :"+username + "\n Password :"+password);

        boolean isValidUser = service.validateUser(username, password);
 
        info("Validity :"+isValidUser);

        if (!isValidUser) {
            model.put("errorMessage", "Access Denied , Invalid Credentials");
          info("User Credentials not matching ...");
            return "login";
        }
 
        if(isValidUser){
        model.put("name", username);
        model.put("password", password);
    }
        return "welcome";
    

    }
     
    @RequestMapping(value="/logout", method = RequestMethod.GET)
    public String showLogoutPage(ModelMap model){
        return "login";
    }
 
 
    private void debug(String strPrint){
        logger.debug(strPrint);
    } // End of debug

    private void info(String strPrint){
        logger.info(strPrint);
    } // End of debug

}
