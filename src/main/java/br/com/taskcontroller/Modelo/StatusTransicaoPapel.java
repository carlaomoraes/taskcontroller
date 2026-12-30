package br.com.taskcontroller.Modelo;

import jakarta.persistence.*;

@Entity
public class StatusTransicaoPapel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idstatus_transicao_papel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idstatus_transicao")
    private StatusTransicao status_transicao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idpapel")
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