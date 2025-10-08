package Mvc;

import com.sun.net.httpserver.HttpContext;
import org.springframework.web.HttpSessionRequiredException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@org.springframework.stereotype.Controller
public class Controller {
    @RequestMapping("/")
    public String hello(){
        System.out.println();
        String er = null;
        System.out.println(er.charAt(0));

        return "index";

    }
    @RequestMapping("/user/{id}")
    public String getUser(@PathVariable("id") int id){
        System.out.println(id);
        return "index";

    }
    @RequestMapping( path ="/about",method = RequestMethod.POST)
    public void about(@ModelAttribute("user") User user, @PathVariable("id")int id){
        System.out.println(id);

        System.out.println(user);
    }
    @ExceptionHandler(Exception.class)
    public String exception(){
        return "hello" ;

    }




}
