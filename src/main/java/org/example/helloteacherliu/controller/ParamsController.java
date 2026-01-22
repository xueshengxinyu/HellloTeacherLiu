package org.example.helloteacherliu.controller;

import org.example.helloteacherliu.entity.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

//@RestController 类变成控制器，可以接受请求
@RestController
public class ParamsController {

    @RequestMapping(value = "postTest1",method = RequestMethod.POST)
    public String postTest1(){

        return "postTest1";

    }
    @RequestMapping(value = "postTest2",method = RequestMethod.POST)
    public String postTest2(String username,String password){
        System.out.println(username);
        System.out.println(password);
        return "postTest2";
    }
    @RequestMapping(value = "postTest3",method = RequestMethod.POST)
    public String postTest2(User user){
        System.out.println(user);

        return "postTest3";
    }
    @GetMapping("/test/*")
    public String test(){
        return "test 通配符";
    }
    @GetMapping("/test2/**")
    public String test2(){
        return "test2多个通配符";
    }


}
