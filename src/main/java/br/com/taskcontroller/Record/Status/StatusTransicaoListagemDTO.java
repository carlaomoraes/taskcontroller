package br.com.taskcontroller.Record.Status;

public record StatusTransicaoListagemDTO(
        Long idTransicao,
        Long idStatusOrigem,
        String statusOrigem,
        String corOrigem,
        int ordemOrigem,
        Long idStatusDestino,
        String statusDestino,
        String corDestino,
        int ordemDestino
) {}