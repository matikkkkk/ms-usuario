package com.example.ms_usuario.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.ms_usuario.Model.DTO.JuegoDTO;

@FeignClient(name="ms-juego", url = "localhost:8082")
public interface JuegoFeingClient {
    @GetMapping("/api/v1/juegos/{id}")
    JuegoDTO obtenerJuegoPorId(@PathVariable("id") int id);

}
