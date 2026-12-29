package br.com.taskcontroller.Modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
public class Papel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idpapel;
    private String descpapel;
    private BigDecimal valorhora;
    private boolean ativo;
    private int tipopapel;
    @Column(nullable = false)
    private boolean superadmin = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idperfil")
    private Perfil perfil;


    public Long getIdpapel() {
        return idpapel;
    }

    public void setIdpapel(Long idpapel) {
        this.idpapel = idpapel;
    }

    public String getDescpapel() {
        return descpapel;
    }

    public void setDescpapel(String descpapel) {
        this.descpapel = descpapel;
    }

    public BigDecimal getValorhora() {
        return valorhora;
    }

    public void setValorhora(BigDecimal valorhora) {
        this.valorhora = valorhora;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public int getTipopapel() {
        return tipopapel;
    }

    public void setTipopapel(int tipopapel) {
        this.tipopapel = tipopapel;
    }

    public boolean isSuperadmin() {
        return superadmin;
    }

    public void setSuperadmin(boolean superadmin) {
        this.superadmin = superadmin;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }
}
