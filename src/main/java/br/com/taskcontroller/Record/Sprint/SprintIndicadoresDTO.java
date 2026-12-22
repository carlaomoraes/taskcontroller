package br.com.taskcontroller.Record.Sprint;

import java.math.BigDecimal;
import java.util.List;
public record SprintIndicadoresDTO(
        Long idsprint,
        String descsprint,
        Long concluidas,
        Long emandamento,
        Long atrasadas,
        BigDecimal capacidade,
        BigDecimal bruta,
        BigDecimal liquida,
        BigDecimal porcentagem,
        BigDecimal ausencias,
        BigDecimal horasEstimadas,
        BigDecimal ocupacao,
        BigDecimal saldoHoras,
        String saude,
        BigDecimal progressoEsperado,
        BigDecimal progressoReal,
        BigDecimal desvioPercentual,
        List<SprintIndicadoresTarefaDTO> sprintIndicadoresTarefaDTO
) {}