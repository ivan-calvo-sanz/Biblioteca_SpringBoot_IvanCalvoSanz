package com.informaticonfig.spring.app1.springboot_applications.controllers;

import java.util.Map;
import java.util.HashMap;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMethod;

@RestController
@RequestMapping("/api")

public class EjemploRequestMapping {

    @RequestMapping(path = "/detalles_info2", method = RequestMethod.GET)
    public Map<String, Object> detalles_info2() {
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("Titulo", "Servidor en linea!");
        respuesta.put("Servidor", "Informaticonfig");
        respuesta.put("Ip", "192.168.1.1");
        return respuesta;
    }
}
