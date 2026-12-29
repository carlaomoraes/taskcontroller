package br.com.taskcontroller.DTO.Papel;

import java.math.BigDecimal;

public class PapelResponseDTO {
    private Long idpapel;
    private String descpapel;
    private BigDecimal valorhora;
    private int tipopapel;
    private boolean ativo;
    private Long idperfil_acesso;
    private boolean superadmim;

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

    public int getTipopapel() {
        return tipopapel;
    }

    public void setTipopapel(int tipopapel) {
        this.tipopapel = tipopapel;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public Long getIdperfil_acesso() {
        return idperfil_acesso;
    }

    public void setIdperfil_acesso(Long idperfil_acesso) {
        this.idperfil_acesso = idperfil_acesso;
    }

    public boolean isSuperadmim() {
        return superadmim;
    }

    public void setSuperadmim(boolean superadmim) {
        this.superadmim = superadmim;
    }
}
