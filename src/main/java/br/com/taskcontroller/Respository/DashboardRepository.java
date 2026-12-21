package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.Estoria;
import br.com.taskcontroller.Projection.IndicadorEquipeProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface DashboardRepository extends JpaRepository<Estoria, Long> {

    @Query(value = """
    SELECT
        eq.idequipe AS idEquipe,
        eq.nomeequipe AS nomeEquipe,
        COUNT(e.idestoria) AS totalEstorias,
        COALESCE(SUM(tt.total_tarefas), 0) AS totalTarefas,
        COALESCE(SUM(tt.horas_estimadas), 0) AS horasEstimadas,
        COALESCE(SUM(tt.horas_realizadas), 0) AS horasRealizadas,

        CASE
            WHEN MAX(em.considerar_valorhoras) = 1
            THEN ROUND(COALESCE(SUM(tt.custo_estimado), 0), 2)
            ELSE 0
        END AS custoEstimado,

        CASE
            WHEN MAX(em.considerar_valorhoras) = 1
            THEN ROUND(COALESCE(SUM(tt.custo_realizado), 0), 2)
            ELSE 0
        END AS custoRealizado

    FROM estoria e

    INNER JOIN empreendimento_equipe ee
        ON ee.idempreendimento_equipe = e.idempreendimento_equipe

    INNER JOIN empreendimento em
        ON em.idempreendimento = ee.idempreendimento

    INNER JOIN equipe eq
        ON eq.idequipe = ee.idequipe

    LEFT JOIN (
        SELECT
            t.idestoria,
            COUNT(*) AS total_tarefas,
            SUM(t.horas_estimadas) AS horas_estimadas,
            SUM(t.horas_realizadas) AS horas_realizadas,
            SUM(
                (t.horas_estimadas / 3600)
                * t.valorhora_estimado
            ) AS custo_estimado,
            SUM(COALESCE(tg.custo_realizado, 0)) AS custo_realizado

        FROM tarefa t

        LEFT JOIN (
            SELECT
                idtarefa,
                SUM(
                    (TIME_TO_SEC(hora_execucao) / 3600)
                    * valorhora
                ) AS custo_realizado
            FROM tempo_gasto
            GROUP BY idtarefa
        ) tg ON tg.idtarefa = t.idtarefa

        GROUP BY t.idestoria

    ) tt ON tt.idestoria = e.idestoria

    WHERE ee.idempreendimento = :idEmpreendimento

    GROUP BY
        eq.idequipe,
        eq.nomeequipe

    """, nativeQuery = true)
    List<IndicadorEquipeProjection> buscarIndicadoresEquipe(Long idEmpreendimento);
}