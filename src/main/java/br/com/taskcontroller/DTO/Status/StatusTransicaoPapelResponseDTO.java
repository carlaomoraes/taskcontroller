package br.com.taskcontroller.DTO.Status;

import br.com.taskcontroller.Modelo.Papel;
import br.com.taskcontroller.Modelo.StatusTransicao;

public class StatusTransicaoPapelResponseDTO {
    private Long idstatus_transicao_papel;
    private StatusTransicao status_transicao;
    private Papel papel;

    public Long getIdstatus_transicao_papel() {
        return idstatus_transicao_papel;
    }

    public void setIdstatus_transicao_papel(Long idstatus_transicao_papel) {
        this.idstatus_transicao_papel = idstatus_transicao_papel;
    }

    public StatusTransicao getStatus_transicao() {
        return status_transicao;
    }

    public void setStatus_transicao(StatusTransicao status_transicao) {
        this.status_transicao = status_transicao;
    }

    public Papel getPapel() {
        return papel;
    }

    public void setPapel(Papel papel) {
        this.papel = papel;
    }
}
