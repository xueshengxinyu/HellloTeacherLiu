package org.example.helloteacherliu.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    //    http://localhost:8080/hello
    //    http://localhost:8080/hello?NickName=zhangsan&NickName2=zhangsan2
    //    @GetMapping("/hello")
    @RequestMapping(value = "/hello",method = RequestMethod.GET)
    public String hello(String NickName,String NickName2){
        System.out.println(NickName2);
        return "hello world by"+NickName;
    }

}

