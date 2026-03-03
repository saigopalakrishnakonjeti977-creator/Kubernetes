package com.tejait.kubernetes;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("kubernetes")
public class KubernetesController {
    @GetMapping("welcome")
    public String welcome(){
        return "welcome to Sai kubernetes APP";

    }
    @GetMapping("hello")
    public String hello(){
        return "hello Sai";
    }
}
