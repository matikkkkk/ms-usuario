package com.example.ms_usuario.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ms_usuario.Model.Usuario;
import com.example.ms_usuario.Service.UsuarioService;

@RestController

@RequestMapping("/api/v1/usuarios")
public class usuarioController {

    @Autowired
    private UsuarioService service;

    @PostMapping
    public ResponseEntity<Usuario> crear (@RequestBody Usuario usuario){

        Usuario nuevoUsuario =service.save(usuario);
        return new ResponseEntity<>(nuevoUsuario,HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String,Object>> obtenerDetalleCompleto(@PathVariable int id){
        Map<String, Object> respueta =service.buscarUsuarioCompleto(id);
        if(respueta.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(respueta);
    }
    @GetMapping
public ResponseEntity<List<Usuario>> listarUsuarios() {
    List<Usuario> usuarios = service.findAll();
    return ResponseEntity.ok(usuarios);
}

}
