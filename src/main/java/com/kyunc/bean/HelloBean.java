package com.kyunc.bean;

import com.kyunc.service.HelloService;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named
@RequestScoped
public class HelloBean {

    @EJB
    private HelloService helloService;

    private String name;
    private String message;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void sayHello() {
        this.message = helloService.sayHello(name);
    }

    public String getCurrentTime() {
        return helloService.getCurrentTime();
    }
}
