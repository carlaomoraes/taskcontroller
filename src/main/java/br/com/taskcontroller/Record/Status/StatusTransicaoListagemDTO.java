package br.com.taskcontroller.Record.Status;

import java.util.List;

public record StatusTransicaoListagemDTO(
        Long idTransicao,
        Long idStatusOrigem,
        String statusOrigem,
        String corOrigem,
        int ordemOrigem,
        Long idStatusDestino,
        String statusDestino,
        String corDestino,
        int ordemDestino,
        boolean restringir_papel,
        List<String> papeis
) {

    // Construtor utilizado pela consulta JPQL
    public StatusTransicaoListagemDTO(
            Long idTransicao,
            Long idStatusOrigem,
            String statusOrigem,
            String corOrigem,
            int ordemOrigem,
            Long idStatusDestino,
            String statusDestino,
            String corDestino,
            int ordemDestino,
            boolean restringir_papel) {

        this(
                idTransicao,
                idStatusOrigem,
                statusOrigem,
                corOrigem,
                ordemOrigem,
                idStatusDestino,
                statusDestino,
                corDestino,
                ordemDestino,
                restringir_papel,
                List.of()
        );
    }
}