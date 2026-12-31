package br.com.taskcontroller.Record.Status;


import java.util.List;

public record WorkflowDTO(
        StatusTransicaoDTO statusAtual,
        List<StatusTransicaoDTO> proximosStatus
) {
}