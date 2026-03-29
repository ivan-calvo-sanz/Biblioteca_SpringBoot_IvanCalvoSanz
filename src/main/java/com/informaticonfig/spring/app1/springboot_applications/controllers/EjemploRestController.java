package com.informaticonfig.spring.app1.springboot_applications.controllers;

import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.informaticonfig.spring.app1.springboot_applications.models.Empleados;

@RestController
public class EjemploRestController {

    @GetMapping("/detalles_info_HashMap")
    public Map<String, Object> detalles_info_HashMap() {
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("Titulo", "Servidor en linea!");
        respuesta.put("Servidor", "Informaticonfig");
        respuesta.put("Ip", "192.168.1.1");
        return respuesta;
    }

    @GetMapping("/detalles_info_Empleado")
    public Map<String, Object> detalles_info_Empleado() {
        Empleados empleado1 = new Empleados("Juan", "Rodriguez", "Calle 1", "Gerente", 35, 123, 001);
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("Empleado", empleado1);
        return respuesta;
    }
}