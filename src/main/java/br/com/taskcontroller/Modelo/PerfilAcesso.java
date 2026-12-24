package br.com.taskcontroller.Modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "perfil_acesso")
public class PerfilAcesso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idperfil_acesso;

    @Column(nullable = false, length = 100, unique = true)
    private String desc_perfil_acesso;

    @Column(nullable = false)
    private boolean ativo = true;

}