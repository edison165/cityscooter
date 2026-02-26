package com.cesde.cityscooter.services;

import org.springframework.stereotype.Service;

@Service
public class HelloWorldServicesImpl implements HelloWorldServices {

    @Override
    public String createSalute(){
        return "Hello World From ServicesImpl";
    }
}
