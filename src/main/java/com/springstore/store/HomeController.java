package com.springstore.store;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

// to create a controller, first we wrap it with the controller annotation
@Controller
public class HomeController {
//    part of the web starter dependency
//    maps the correct route of our http request (i.e., just like a view)
    @RequestMapping("/")
    public String index(){
        String viewName = getViewName();
        System.out.println(viewName);
        return viewName;
    }

    private String getViewName(){
        return "index.html";
    }
}
