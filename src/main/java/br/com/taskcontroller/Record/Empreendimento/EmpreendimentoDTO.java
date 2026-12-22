package br.com.taskcontroller.Record.Empreendimento;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmpreendimentoDTO(
        Long idempreendimento,
        String descempreendimento,
        String codempreendimento,
        LocalDate data_inicio,
        LocalDate data_fim,
        LocalDate data_cadastro,
        String siglaempreendimento,
        int ativo,
        Long idstatus,
        String descstatus,
        Long idprioridade,
        String descprioridade,
        String corprioridade,
        String cor,
        BigDecimal percentual,
        Long idusuario,
        String nomme,
        int duracao_sprint,
        int permitir_sprint_sobreposta,
        int permitir_multiplas_sprint_ativas,
        int horas_trabalho_dia,
        int considerar_feriados
) {
}
