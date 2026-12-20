package br.com.taskcontroller.Record.Estoria;

import java.math.BigDecimal;
import java.time.LocalDate;

public record RoadmapFuturoDTO(
        Long idsprint,
        String descSprint,
        LocalDate dataInicio,
        LocalDate dataFim,
        Long quantidade,
        Long qtd_tarefas,
        BigDecimal horas_estimadas) {
}
