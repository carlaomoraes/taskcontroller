package br.com.taskcontroller.Modelo;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "permissao")
public class Permissao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idpermissao;
    private String codigo_permissao;
    private String desc_permissao;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idmodulo")
    private Modulo modulo;
    private boolean ativo;

    public Long getIdpermissao() {
        return idpermissao;
    }

    public void setIdpermissao(Long idpermissao) {
        this.idpermissao = idpermissao;
    }

    public String getCodigo_permissao() {
        return codigo_permissao;
    }

    public void setCodigo_permissao(String codigo_permissao) {
        this.codigo_permissao = codigo_permissao;
    }

    public String getDesc_permissao() {
        return desc_permissao;
    }

    public void setDesc_permissao(String desc_permissao) {
        this.desc_permissao = desc_permissao;
    }

    public Modulo getModulo() {
        return modulo;
    }

    public void setModulo(Modulo modulo) {
        this.modulo = modulo;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
