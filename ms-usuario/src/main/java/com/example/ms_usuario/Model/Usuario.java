package com.example.ms_usuario.Model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;


    @JsonManagedReference
    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
    private Perfil perfil;
    @ElementCollection
    @CollectionTable(
        name = "usuario_juego_ids",
        joinColumns = @JoinColumn(name = "usuario_id")
    )
    @Column(name = "juego_id")
    private List<Integer> juegosIds;
}

