package com.kyunc.service;

import jakarta.ejb.Local;

@Local
public interface HelloService {
    String sayHello(String name);

    String getCurrentTime();
}
