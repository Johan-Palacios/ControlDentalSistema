package com.sistema.controldental.shared.infraestructure.data;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AdminProperties {

    @Value("${admin.email}")
    private String email;

    @Value("${admin.passwd}")
    private String password;

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}