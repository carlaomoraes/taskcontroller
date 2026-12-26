package br.com.taskcontroller.DTO.Permissao;

public class PermissaoRequestDTO {
    private Long idpermissao;
    private String codigo_permissao;
    private String desc_permissao;
    private Long idmodulo;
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

    public Long getIdmodulo() {
        return idmodulo;
    }

    public void setIdmodulo(Long idmodulo) {
        this.idmodulo = idmodulo;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
