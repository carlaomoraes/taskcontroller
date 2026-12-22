package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.Estoria;
import br.com.taskcontroller.Record.Estoria.EstoriaBacklogDTO;
import br.com.taskcontroller.Record.Estoria.EstoriaConsultaDTO;
import br.com.taskcontroller.Record.Estoria.EstoriaRoadmapDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface EpicoEstoriasRepository extends JpaRepository<Estoria, Long> {

    @Query("""
    SELECT new br.com.taskcontroller.Record.Estoria.EstoriaConsultaDTO(
        ep.idepico,
        e.idestoria,
        e.descestoria,
        s.idstatus,
        s.descstatus,
        s.cor,
        c.idusuario,
        c.nome,
        r.idusuario,
        r.nome,
        ep.nome,
        ep.cor,
        p.idprioridade,
        p.descprioridade,
        p.corprioridade,
        COALESCE(e.pontos, 1),
        COALESCE(e.horas_estimadas, 0),
        COALESCE(e.horas_realizadas, 0),
        e.data_inicio,
        e.data_fim,
        e.bloqueada,
        e.resumo,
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
                WHERE t.estoria.idestoria = e.idestoria
                  AND t.estoria.ativa = true
            ) AS BigDecimal
        )
    )
    FROM Estoria e
        JOIN e.epico ep
        JOIN e.status s
        JOIN e.responsavel r
        JOIN e.criador c
        JOIN ep.prioridade p
    WHERE e.idestoria = :idestoria
""")
    EstoriaConsultaDTO buscarPorId(@Param("idestoria") Long idestoria);
    @Query("""
    SELECT new br.com.taskcontroller.Record.Estoria.EstoriaConsultaDTO(
        ep.idepico,
        e.idestoria,
        e.descestoria,
        s.idstatus,
        s.descstatus,
        s.cor,
        c.idusuario,
        c.nome,
        r.idusuario,
        r.nome,
        ep.nome,
        ep.cor,
        p.idprioridade,
        p.descprioridade,
        p.corprioridade,
        COALESCE(e.pontos, 1),
        COALESCE(e.horas_estimadas, 0),
        COALESCE(e.horas_realizadas, 0),
        e.data_inicio,
        e.data_fim,
        e.bloqueada,
        e.resumo,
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
                WHERE t.estoria.idestoria = e.idestoria
                  AND t.estoria.ativa = true
            ) AS BigDecimal
        )
    )
    FROM Estoria e
        JOIN e.epico ep
        JOIN e.status s
        JOIN e.responsavel r
        JOIN e.criador c
        JOIN ep.prioridade p
    WHERE ep.idepico = :idepico
""")
    List<EstoriaConsultaDTO> listaEstoriasPorEpico(@Param("idepico") Long idepico);

    @Query("""
        SELECT e
          FROM Estoria e
         WHERE e.epico.idepico IS NULL
         ORDER BY e.descestoria
    """)
    List<Estoria> buscarEstoriasDisponiveis();

    @Modifying
    @Transactional
    @Query("""
        DELETE
          FROM Estoria e
         WHERE e.idestoria = :idEstoria
    """)
    void apagarEstoria(@Param("idEstoria") Long idEstoria);


    @Query("""
       SELECT COUNT(e)
       FROM Estoria e
      WHERE e.ativa = true
       AND  e.epico.idepico = :idepico
    """)
    long contarRelacionamentos(@Param("idEpico") Long idEpico);


    @Query("""
    SELECT new br.com.taskcontroller.Record.Estoria.EstoriaBacklogDTO(
        e.idestoria,
        e.descestoria,
        s.idstatus,
        s.descstatus,
        s.cor,
        c.idusuario,
        c.nome,
        r.idusuario,
        r.nome,
        ep.idepico,
        ep.nome,
        ep.cor,
        p.idprioridade,
        p.descprioridade,
        p.corprioridade,
        0
    )
    FROM Estoria e
    JOIN e.status s
    JOIN e.responsavel r
    JOIN e.criador c
    JOIN e.epico ep
    JOIN ep.prioridade p
    WHERE e.ativa = true
      AND ep.empreendimento.idempreendimento = :idempreendimento
      AND NOT EXISTS (
          SELECT 1
          FROM SprintEstoria se
          WHERE se.estoria.idestoria = e.idestoria
      )
""")
    List<EstoriaBacklogDTO> listaEstoriasBacklog(@Param("idempreendimento") Long idempreendimento);

    @Query("""
    SELECT new br.com.taskcontroller.Record.Estoria.EstoriaRoadmapDTO(
        e.idestoria,
        e.descestoria,
        ep.idepico,
        ep.nome,
        ep.cor,
        s.idsprint,
        s.descsprint,
        s.dtiniciosprint,
        s.dtfinalsprint,
        s.visivel,
        se.ordem,
        p.idprioridade,
        p.descprioridade,
        p.corprioridade,
        s.status.idstatus,
        s.status.descstatus,
        s.status.cor
    )
    FROM Estoria e
    JOIN e.epico ep
    JOIN ep.prioridade p
    JOIN SprintEstoria se ON se.estoria.idestoria = e.idestoria
    JOIN Sprint s ON s.idsprint = se.sprint.idsprint
    WHERE e.ativa = true
      AND ep.empreendimento.idempreendimento = :idempreendimento
 ORDER BY se.sprint.idsprint, se.ordem
""")
    List<EstoriaRoadmapDTO> listaEstoriasRoadmap(Long idempreendimento);
}