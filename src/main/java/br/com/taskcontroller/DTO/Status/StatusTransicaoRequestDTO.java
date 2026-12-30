package br.com.taskcontroller.DTO.Status;

public class StatusTransicaoRequestDTO {
    private Long idtransicao;
    private Long statusOrigem;
    private Long statusDestino;
    private boolean restringir_papel = false;
    private Long idpapel;


    public Long getIdtransicao() {
        return idtransicao;
    }

    public void setIdtransicao(Long idtransicao) {
        this.idtransicao = idtransicao;
    }

    public Long getStatusOrigem() {
        return statusOrigem;
    }

    public void setStatusOrigem(Long statusOrigem) {
        this.statusOrigem = statusOrigem;
    }

    public Long getStatusDestino() {
        return statusDestino;
    }

    public void setStatusDestino(Long statusDestino) {
        this.statusDestino = statusDestino;
    }

    public boolean isRestringir_papel() {
        return restringir_papel;
    }

    public void setRestringir_papel(boolean restringir_papel) {
        this.restringir_papel = restringir_papel;
    }

    public Long getIdpapel() {
        return idpapel;
    }

    public void setIdpapel(Long idpapel) {
        this.idpapel = idpapel;
    }
}
