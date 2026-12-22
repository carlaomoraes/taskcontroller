package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.Tarefa;
import br.com.taskcontroller.Record.Sprint.TarefaQuadroDTO;
import br.com.taskcontroller.Record.Tarefa.TarefaConsultaDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    @Query("""
            SELECT new br.com.taskcontroller.Record.Tarefa.TarefaConsultaDTO(
                t.idtarefa,
                t.desctarefa,
                t.estoria.idestoria,
                s.idstatus,
                s.descstatus,
                s.cor,
                t.criador.idusuario,
                c.nome,
                t.responsavel.idusuario,
                r.nome,
                coalesce(t.horas_estimadas,0),
                coalesce(t.horas_realizadas,0),
                tt.idtipo_tarefa,
                tt.desctipo_tarefa,
                t.bloqueada,
                t.data_fim_prevista,
                t.data_conclusao,
                t.data_inicio,
                CAST(COALESCE(100.0 * COALESCE(t.horas_realizadas, 0) / NULLIF(t.horas_estimadas, 0), 0.0) AS BigDecimal)
            )
            FROM Tarefa t
            JOIN t.status s
            join t.responsavel r
            join t.criador c
            join t.tipotarefa tt
           WHERE t.idtarefa = :idtarefa
    """)
    TarefaConsultaDTO buscarPorId(@Param("idtarefa") Long idtarefa);

    @Query("""
    SELECT new br.com.taskcontroller.Record.Tarefa.TarefaConsultaDTO(
        t.idtarefa,
        t.desctarefa,
        t.estoria.idestoria,
        s.idstatus,
        s.descstatus,
        s.cor,
        t.criador.idusuario,
        c.nome,
        t.responsavel.idusuario,
        r.nome,
        coalesce(t.horas_estimadas,0),
        coalesce(t.horas_realizadas,0),
        tt.idtipo_tarefa,
        tt.desctipo_tarefa,
        t.bloqueada,
        t.data_fim_prevista,
        t.data_conclusao,
        t.data_inicio,
        CAST(COALESCE(100.0 * COALESCE(t.horas_realizadas, 0) / NULLIF(t.horas_estimadas, 0), 0.0) AS BigDecimal)
    )
    FROM Tarefa t
    JOIN t.status s
    JOIN t.responsavel r
    JOIN t.criador c
    JOIN t.tipotarefa tt
    WHERE t.estoria.idestoria = :idestoria
""")
    List<TarefaConsultaDTO> buscarTarefaPorEstoria(@Param("idestoria") Long idestoria);

    @Modifying
    @Transactional
    @Query("""
        DELETE
          FROM Tarefa t
         WHERE t.idtarefa = :idTarefa
    """)
    void apagarTarefa(@Param("idTarefa") Long idTarefa);

    @Query("""
    SELECT new br.com.taskcontroller.Record.Sprint.TarefaQuadroDTO(
        s.idsprint,
        s.descsprint,
        es.idestoria,
        es.descestoria,
        ep.idepico,
        ep.nome,
        ep.cor,
        t.idtarefa,
        t.desctarefa,
        COALESCE(t.horas_estimadas, 0),
        COALESCE(t.horas_realizadas, 0),
        c.idusuario,
        c.nome,
        r.idusuario,
        r.nome,
        sen.idstatus,
        sen.descstatus,
        sen.cor
    )
    FROM Sprint s
    JOIN SprintEstoria se ON se.sprint.idsprint = s.idsprint
    JOIN Estoria es ON es.idestoria = se.estoria.idestoria
    JOIN Epico ep ON ep.idepico = es.epico.idepico
    JOIN Tarefa t ON t.estoria.idestoria = es.idestoria
    JOIN Usuario c ON t.criador.idusuario = c.idusuario
    JOIN Usuario r ON t.responsavel.idusuario = r.idusuario
    JOIN StatusEntidades sen ON sen.idstatus = t.status.idstatus
    WHERE s.idsprint IN :idsSprints
    ORDER BY s.dtiniciosprint, es.idestoria, t.idtarefa
""")
    List<TarefaQuadroDTO> montaQuadro(@Param("idsSprints") List<Long> idsSprints);

    @Query("""
    SELECT COUNT(t)
    FROM Tarefa t
    WHERE t.estoria.idestoria = :idEstoria
      AND t.data_conclusao is null
      AND t.status.finalizado = false
      AND t.status.cancelado = false
""")
    Long contarTarefasPendentes(Long idEstoria);

    @Query("""
    SELECT COALESCE(SUM(t.horas_estimadas), 0)
    FROM Tarefa t
    JOIN SprintEstoria se
      ON se.estoria = t.estoria
    WHERE se.sprint.idsprint = :idSprint
      AND t.status.cancelado = false
      AND t.status.ativo = true
""")
    BigDecimal somarHorasEstimadasSprint(@Param("idSprint") Long idSprint);

    @Query("""
    SELECT COALESCE(count(t.idtarefa), 0)
    FROM Tarefa t
    JOIN SprintEstoria se
      ON se.estoria = t.estoria
    WHERE se.sprint.idsprint = :idSprint
      AND t.data_conclusao is not null
      AND t.status.finalizado = false
      AND t.status.cancelado = false
""")
    Long contarConcluidas(@Param("idSprint") Long idSprint);

    @Query("""
    SELECT COALESCE(count(t.idtarefa), 0)
    FROM Tarefa t
    JOIN SprintEstoria se
      ON se.estoria = t.estoria
    WHERE se.sprint.idsprint = :idSprint
      AND t.status.finalizado = false
      AND t.status.cancelado = false
""")
    Long contarTotalTarefas(@Param("idSprint") Long idSprint);

}