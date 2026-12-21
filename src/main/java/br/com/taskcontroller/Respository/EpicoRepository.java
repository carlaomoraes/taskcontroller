package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.Epico;
import br.com.taskcontroller.Projection.IndicadorEquipeProjection;
import br.com.taskcontroller.Record.Epico.EpicoConsultaDTO;
import br.com.taskcontroller.Record.Epico.EpicoListagemDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EpicoRepository extends JpaRepository<Epico, Long> {
    @Query("""
    SELECT new br.com.taskcontroller.Record.Epico.EpicoListagemDTO(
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
                WHERE t.estoria.epico.idepico = e.idepico
                  AND t.estoria.ativa = true
            ) AS BigDecimal
        ),
        e.idepico,
        e.codepico,
        e.nome,
        ep.idempreendimento,
        ep.descempreendimento,
        s.idstatus,
        s.descstatus,
        s.cor,
        p.idprioridade,
        p.descprioridade,
        p.corprioridade,
        e.data_inicio,
        e.data_fim_prevista,
        e.cor
    )
    FROM Epico e
    JOIN e.empreendimento ep
    JOIN e.status s
    JOIN e.prioridade p
    WHERE e.ativo = 1
""")
    List<EpicoListagemDTO> listar();
    @Query("""
    SELECT new br.com.taskcontroller.Record.Epico.EpicoConsultaDTO(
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
                WHERE t.estoria.epico.idepico = e.idepico
                  AND t.estoria.ativa = true
            ) AS BigDecimal
        ),
        e.idepico,
        e.codepico,
        e.nome,
        ep.idempreendimento,
        ep.descempreendimento,
        s.idstatus,
        s.descstatus,
        s.cor,
        p.idprioridade,
        p.descprioridade,
        p.corprioridade,
        e.data_inicio,
        e.data_fim_prevista,
        e.cor,
        u.idusuario,
        u.nome
    )
    FROM Epico e
    JOIN e.empreendimento ep
    JOIN e.status s
    JOIN e.prioridade p
    join e.responsavel u
    WHERE e.idepico = :id_epico
""")
    EpicoConsultaDTO buscaPorID(Long id_epico);

    @Query(value = """
        SELECT eq.idequipe AS idEquipe,
               eq.nomeequipe AS nomeEquipe,
               COUNT(e.idestoria) AS totalEstorias,
               COALESCE(SUM(tt.total_tarefas),0) AS totalTarefas,
               COALESCE(SUM(e.horas_estimadas),0) AS horasEstimadas,
               COALESCE(SUM(e.horas_realizadas),0) AS horasRealizadas,
               CASE WHEN e.considerar_valorhoras = 1 THEN ROUND(COALESCE(SUM(e.horas_estimadas * p.valorhora),0),2) ELSE 0 END AS custoEstimado,
               CASE WHEN e.considerar_valorhoras = 1 THEN ROUND(COALESCE(SUM(e.horas_realizadas * p.valorhora),0),2) ELSE 0 END AS custoRealizado
        FROM estoria e
        JOIN empreendimento_equipe ee ON ee.idempreendimento_equipe = e.idempreendimento_equipe
        JOIN equipe eq ON eq.idequipe = ee.idequipe
        LEFT JOIN (SELECT idestoria, COUNT(*) AS total_tarefas
                    FROM tarefa
                    GROUP BY idestoria) tt ON tt.idestoria = e.idestoria
        LEFT JOIN usuario u ON u.idusuario = e.idresponsavel
        LEFT JOIN papel p ON p.idpapel = u.idpapel
    WHERE ee.id_empreendimento = :id_empreendimento    
    GROUP BY
    eq.idequipe,
    eq.nomeequipe
""", nativeQuery = true)
    List<IndicadorEquipeProjection> buscarIndicadoresEquipe(Long id_empreendimento);

}