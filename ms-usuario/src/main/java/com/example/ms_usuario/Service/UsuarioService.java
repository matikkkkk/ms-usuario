package com.example.ms_usuario.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ms_usuario.Client.JuegoFeingClient;
import com.example.ms_usuario.Model.Usuario;
import com.example.ms_usuario.Model.DTO.JuegoDTO;
import com.example.ms_usuario.Repository.UsuarioRepository;

@Service
public class UsuarioService {
@Autowired
private UsuarioRepository repository;
@Autowired
private JuegoFeingClient juegoClient;

public Usuario save (Usuario usuario){
    if(usuario.getPerfil() != null){
        usuario.getPerfil().setUsuario(usuario);
    }
    return repository.save(usuario);
}

public Map<String, Object> buscarUsuarioCompleto(Integer id) {
 Usuario usuario = repository.findById(id).orElse( null); 
 Map<String, Object> respuesta =new HashMap<>();
if (usuario != null) {
    List<JuegoDTO> juegosDetalle=usuario.getJuegosIds().stream()
    .map(JuegoId-> juegoClient.obtenerJuegoPorId(JuegoId))
    .collect(Collectors.toList());
    respuesta.put("id",usuario.getId());
    respuesta.put("nombre",usuario.getNombre());
    respuesta.put("perfil",usuario.getPerfil());
    respuesta.put("juegosFavoritos",juegosDetalle);
    
}
return respuesta;
}
public List<Usuario> findAll() {
    return repository.findAll();
}
}