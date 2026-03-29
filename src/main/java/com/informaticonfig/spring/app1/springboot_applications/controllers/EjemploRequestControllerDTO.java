package com.informaticonfig.spring.app1.springboot_applications.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.informaticonfig.spring.app1.springboot_applications.models.DTO.ClaseDTO;

@RestController
@RequestMapping("/api")

public class EjemploRequestControllerDTO {

    @GetMapping(path = "/detalles_info_DTO")
    public ClaseDTO detalles_info_DTO() {
        ClaseDTO usuario1 = new ClaseDTO();
        usuario1.setTitulo("Administrador");
        usuario1.setUsuario("Informaticonfig");
        return usuario1;
    }
}
