package br.com.taskcontroller.Modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@Table(name = "perfil_acesso")
public class Perfil {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idperfil_acesso;
    private String desc_perfil_acesso;
    private boolean ativo;

    public Long getIdperfil_acesso() {
        return idperfil_acesso;
    }

    public void setIdperfil_acesso(Long idperfil_acesso) {
        this.idperfil_acesso = idperfil_acesso;
    }

    public String getDesc_perfil_acesso() {
        return desc_perfil_acesso;
    }

    public void setDesc_perfil_acesso(String desc_perfil_acesso) {
        this.desc_perfil_acesso = desc_perfil_acesso;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
