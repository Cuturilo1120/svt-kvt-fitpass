package com.fitPass.demo.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.fitPass.demo.service.UserService;

@Component
public class WebSecurity {

    @Autowired
    private UserService userService;

//    public boolean checkUser(Authentication authentication, HttpServletRequest request, int id) {
//        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
//        User user = userService.findByEmail(userDetails.getUsername());
//        if(id == user.getId()) {
//            return true;
//        }
//        return false;
//    }

}
