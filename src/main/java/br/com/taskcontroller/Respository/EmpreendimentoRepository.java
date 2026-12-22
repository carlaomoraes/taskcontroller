package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.Empreendimento;
import br.com.taskcontroller.Record.COMBO.EmpreendimentoComboDTO;
import br.com.taskcontroller.Record.Empreendimento.EmpreendimentoDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmpreendimentoRepository extends JpaRepository<Empreendimento, Long> {
    @Query("""
    SELECT new br.com.taskcontroller.Record.Empreendimento.EmpreendimentoDTO(
        ee.idempreendimento,
        ee.descempreendimento,
        ee.codempreendimento,
        ee.data_inicio,
        ee.data_fim,
        ee.data_cadastro,
        ee.siglaempreendimento,
        ee.ativo,
        ee.status.idstatus,
        ee.status.descstatus,
        p.idprioridade,
        p.descprioridade,
        p.corprioridade,
        ee.cor,
        CAST(
            (
                SELECT COALESCE(
                    100.0 * SUM(
                        CASE
                            WHEN t.status.finalizado = true THEN 1
                            ELSE 0
                        END
                    ) / NULLIF(COUNT(t.idtarefa), 0),
                    0.0
                )
                FROM Tarefa t
                WHERE t.estoria.epico.empreendimento.idempreendimento
                      = ee.idempreendimento
                  AND t.estoria.ativa = true
                  AND t.estoria.epico.ativo = 1
            ) AS BigDecimal
        ),
        u.idusuario,
        u.nome,
        ee.duracao_sprint,
        ee.permitir_sprint_sobreposta,
        ee.permitir_multiplas_sprint_ativas,
        ee.horas_trabalho_dia,
        ee.considerar_feriados
    )
    FROM Empreendimento ee
    JOIN StatusEntidades se ON ee.status.idstatus = se.idstatus
    JOIN Prioridades p ON ee.prioridade.idprioridade = p.idprioridade
    JOIN Usuario u ON ee.gestor.idusuario = u.idusuario
    WHERE ee.ativo = 1
    ORDER BY ee.prioridade.idprioridade DESC
""")
    List<EmpreendimentoDTO> findByAtivoTrue();

    @Query("""
    SELECT distinct new br.com.taskcontroller.Record.COMBO.EmpreendimentoComboDTO(
        e.idempreendimento,
        e.descempreendimento
    )
    from Empreendimento e
    JOIN Empreendimento_Equipe ee ON ee.empreendimento.idempreendimento = e.idempreendimento
    JOIN Equipe eq ON eq.idequipe = ee.equipe.idequipe
    JOIN Equipe_Usuario eu on eu.equipe.idequipe = eq.idequipe
    JOIN usuario u on u.idusuario = eu.usuario.idusuario
    WHERE e.ativo = 1
    ORDER BY e.descempreendimento
""")
    List<EmpreendimentoComboDTO> montaComboEmpreendimento();
    @Query("""
    SELECT new br.com.taskcontroller.Record.Empreendimento.EmpreendimentoDTO(
        ee.idempreendimento,
        ee.descempreendimento,
        ee.codempreendimento,
        ee.data_inicio,
        ee.data_fim,
        ee.data_cadastro,
        ee.siglaempreendimento,
        ee.ativo,
        ee.status.idstatus,
        ee.status.descstatus,
        p.idprioridade,
        p.descprioridade,
        p.corprioridade,
        ee.cor,
        CAST(
            (
                SELECT COALESCE(
                    100.0 * SUM(
                        CASE
                            WHEN t.status.finalizado = true THEN 1
                            ELSE 0
                        END
                    ) / NULLIF(COUNT(t.idtarefa), 0),
                    0.0
                )
                FROM Tarefa t
                WHERE t.estoria.epico.empreendimento.idempreendimento
                      = ee.idempreendimento
                  AND t.estoria.ativa = true
                  AND t.estoria.epico.ativo = 1
            ) AS BigDecimal
        ),
        u.idusuario,
        u.nome,
        ee.duracao_sprint,
        ee.permitir_sprint_sobreposta,
        ee.permitir_multiplas_sprint_ativas,
        ee.horas_trabalho_dia,
        ee.considerar_feriados
    )
    FROM Empreendimento ee
    JOIN StatusEntidades se ON ee.status.idstatus = se.idstatus
    JOIN Prioridades p ON ee.prioridade.idprioridade = p.idprioridade
    JOIN Usuario u ON ee.gestor.idusuario = u.idusuario
    WHERE ee.idempreendimento = :idempreendimento
""")
    EmpreendimentoDTO buscaPorIdDTO(Long idempreendimento);
}
