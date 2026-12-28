package br.com.taskcontroller.Record.Estoria;

import java.math.BigDecimal;
import java.sql.Blob;
import java.time.LocalDate;

public record EstoriaConsultaDTO(
        Long idepico,
        Long idestoria,
        String descestoria,
        Long idstatus,
        String descstatus,
        String corstatus,
        Long idcriador,
        String nomecriador,
        Long idresponsavel,
        String nomeresponsavel,
        String nomeepico,
        String corepico,
        Long idprioridade,
        String descprioridade,
        String corprioridade,
        int pontos,
        BigDecimal horas_estimadas,
        BigDecimal horas_realizadas,
        LocalDate data_inicio,
        LocalDate data_fim,
        Boolean bloqueada,
        String resumo,
        BigDecimal percentual
) {
}