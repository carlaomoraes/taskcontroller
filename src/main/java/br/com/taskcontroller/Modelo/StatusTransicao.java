package br.com.taskcontroller.Modelo;

import jakarta.persistence.*;

@Entity
public class StatusTransicao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idtransicao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idstatus_origem")
    private StatusEntidades statusOrigem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idstatus_destino")
    private StatusEntidades statusDestino;

    @Column(name = "restringir_papel", nullable = false)
    private boolean restringir_papel = false;

    public Long getIdtransicao() {
        return idtransicao;
    }

    public void setIdtransicao(Long idtransicao) {
        this.idtransicao = idtransicao;
    }

    public StatusEntidades getStatusOrigem() {
        return statusOrigem;
    }

    public void setStatusOrigem(StatusEntidades statusOrigem) {
        this.statusOrigem = statusOrigem;
    }

    public StatusEntidades getStatusDestino() {
        return statusDestino;
    }

    public void setStatusDestino(StatusEntidades statusDestino) {
        this.statusDestino = statusDestino;
    }

    public boolean isRestringir_papel() {
        return restringir_papel;
    }

    public void setRestringir_papel(boolean restringir_papel) {
        this.restringir_papel = restringir_papel;
    }
}