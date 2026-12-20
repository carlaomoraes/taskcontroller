package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.Sprint;
import br.com.taskcontroller.Record.Estoria.RoadmapFuturoDTO;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import br.com.taskcontroller.Record.Sprint.SprintDataDTO;
import br.com.taskcontroller.Record.Sprint.TarefaQuadroDTO;
import br.com.taskcontroller.Projection.CabecalhoProjection;
import br.com.taskcontroller.Record.Sprint.SprintListagemDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.taskcontroller.Record.Sprint.SprintIndicadoresTarefaDTO;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SprintRepository extends JpaRepository<Sprint, Long> {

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
    WHERE s.idsprint IN (:idsSprints)
    ORDER BY s.dtiniciosprint, es.idestoria, t.idtarefa
""")
    List<TarefaQuadroDTO> montaQuadro(@Param("idsSprints") List<Long> idsSprints);

    @Query("""
    select count(s)
    from Sprint s
    where s.dtiniciosprint <= :data_fim
      and s.dtfinalsprint >= :data_inicio
      and s.empreendimento.idempreendimento = :idempreendimento
      and (:idsprint is NULL OR s.idsprint <> :idsprint)
""")
    int buscaSprintPorIntervalo(@Param("data_inicio") LocalDate data_inicio,
                                @Param("data_fim") LocalDate data_fim,
                                @Param("idempreendimento") Long idempreendimento,
                                @Param("idsprint") Long idsprint);

    @Query("""
    select s.idsprint, s.empreendimento.idempreendimento, s.dtiniciosprint, s.dtfinalsprint
    from Sprint s
    JOIN StatusEntidades se on s.status.idstatus = se.idstatus
    where s.dtiniciosprint <= :data_fim
      and s.dtfinalsprint >= :data_inicio
      and s.empreendimento.idempreendimento = :idempreendimento
      and se.ativo = true
      and s.visivel = true
 ORDER BY s.idsprint
     
""")
    CabecalhoProjection montaCabecalho(@Param("idempreendimento") Long idempreendimento,
                                       @Param("idsprint") Long idsprint,
                                       @Param("data_inicio") LocalDate data_inicio,
                                       @Param("data_fim") LocalDate data_fim);

    @Query("""
    select new br.com.taskcontroller.Record.Sprint.SprintListagemDTO(
            s.empreendimento.idempreendimento,
            s.idsprint,
            s.descsprint,
            s.dtiniciosprint,
            s.dtfinalsprint,
            s.visivel,
            s.status.idstatus,
            s.status.descstatus,
            s.status.cor,
            DATEDIFF(s.dtfinalsprint,s.dtiniciosprint))
    from Sprint s
    JOIN StatusEntidades se on s.status.idstatus = se.idstatus
   WHERE s.empreendimento.idempreendimento = :idempreendimento
     and se.ativo = true
      AND s.visivel = true
ORDER BY s.idsprint
""")
    List<SprintListagemDTO> listar(@Param("idempreendimento") Long idempreendimento);

    @Query("""
    SELECT new br.com.taskcontroller.Record.Sprint.SprintDataDTO(
        s.idsprint,
        s.empreendimento.idempreendimento,
        s.descsprint,
        s.dtiniciosprint,
        s.dtfinalsprint,
        s.visivel,
        DATEDIFF(s.dtfinalsprint,s.dtiniciosprint),
        s.status.idstatus,
        s.status.descstatus,
        s.status.cor)
    FROM Sprint s
    JOIN StatusEntidades se on s.status.idstatus = se.idstatus and se.inicial = true
    WHERE s.empreendimento.idempreendimento = :idEmpreendimento
      AND :hoje BETWEEN s.dtiniciosprint AND s.dtfinalsprint
 ORDER BY s.idsprint
""")
    Optional<SprintDataDTO> buscarSprintValida(
            @Param("idEmpreendimento") Long idEmpreendimento,
            @Param("hoje") LocalDate hoje
    );
    @Query("""
    SELECT new br.com.taskcontroller.Record.Sprint.SprintDataDTO(
        s.idsprint,
        s.empreendimento.idempreendimento,
        s.descsprint,
        s.dtiniciosprint,
        s.dtfinalsprint,
        s.visivel,
        DATEDIFF(s.dtfinalsprint,s.dtiniciosprint),
        s.status.idstatus,
        s.status.descstatus,
        s.status.cor)
    FROM Sprint s
    JOIN StatusEntidades se on s.status.idstatus = se.idstatus
    WHERE s.empreendimento.idempreendimento = :idEmpreendimento
      and se.ativo = true
      AND s.visivel = true
 ORDER BY s.dtiniciosprint asc
""")
    List<SprintDataDTO> buscarSprintAtiva(@Param("idEmpreendimento") Long idEmpreendimento);

    @Modifying
    @Query("""
    DELETE FROM SprintEstoria se
    WHERE se.sprint.idsprint = :idSprint
      AND se.estoria.idestoria = :idEstoria
""")
    void excluirDoRoadmap(Long idSprint, Long idEstoria);

    @Query("""
    SELECT COUNT(ordem) + 1
    FROM SprintEstoria se
    WHERE se.sprint.idsprint = :idSprint
""")
    int retornaOrdem(Long idSprint);

    @Query("""
    SELECT new br.com.taskcontroller.Record.Sprint.SprintListagemDTO(
        s.empreendimento.idempreendimento,
        s.idsprint,
        s.descsprint,
        s.dtiniciosprint,
        s.dtfinalsprint,
        s.visivel,
        s.status.idstatus,
        s.status.descstatus,
        s.status.cor,
        DATEDIFF(s.dtfinalsprint,s.dtiniciosprint)
        )
    FROM Sprint s
    JOIN StatusEntidades se on s.status.idstatus = se.idstatus
    WHERE s.idsprint = :idSprint
       and se.ativo = true
      AND s.visivel = true
 ORDER BY s.idsprint
""")
    SprintListagemDTO buscar(@Param("idSprint") Long idSprint);

    @Query("""
    SELECT COUNT(t)
    FROM Tarefa t
    JOIN t.estoria e
    JOIN SprintEstoria se ON se.estoria = e
    WHERE se.sprint.idsprint = :idSprint
      AND t.status.finalizado = true
""")
    Long contarConcluidas(@Param("idSprint") Long idSprint);

    @Query("""
    SELECT COUNT(t)
    FROM Tarefa t
    JOIN SprintEstoria se ON se.estoria = t.estoria
    WHERE se.sprint.idsprint = :idSprint
      AND t.status.inicial = false
      AND t.status.finalizado = false
      AND t.status.cancelado = false
      AND t.status.ativo = true
      AND (
          t.data_fim_prevista IS NULL
          OR t.data_fim_prevista >= :hoje
      )
""")
    Long contarEmAndamento(Long idSprint, LocalDate hoje);

    @Query("""
    SELECT COUNT(t)
    FROM Tarefa t
    JOIN SprintEstoria se ON se.estoria = t.estoria
    WHERE se.sprint.idsprint = :idSprint
      AND t.status.finalizado = false
      AND t.status.cancelado = false
      AND t.status.ativo = true
      AND t.data_fim_prevista < :hoje
""")
    Long contarAtrasadas(Long idSprint, LocalDate hoje);
    @Query("""
    select new br.com.taskcontroller.Record.Sprint.SprintListagemDTO(
            s.empreendimento.idempreendimento,
            s.idsprint,
            s.descsprint,
            s.dtiniciosprint,
            s.dtfinalsprint,
            s.visivel,
            s.status.idstatus,
            s.status.descstatus,
            s.status.cor,
            DATEDIFF(s.dtfinalsprint,s.dtiniciosprint))
    from Sprint s
    JOIN StatusEntidades se on s.status.idstatus = se.idstatus
   where s.status.finalizado = false
     and s.status.cancelado = false
ORDER BY s.idsprint
""")
    List<SprintListagemDTO> listarTodas();

    @Query("""
    SELECT new br.com.taskcontroller.Record.Sprint.SprintIndicadoresTarefaDTO(
        se.idstatus,
        se.descstatus,
        se.cor,
        COUNT(DISTINCT CASE
            WHEN sp_es.sprint.idsprint = :idsprint
            THEN t.idtarefa
            ELSE NULL
        END)
    )
    FROM StatusEntidades se
    LEFT JOIN Tarefa t ON t.status.idstatus = se.idstatus
    LEFT JOIN Estoria e ON e.idestoria = t.estoria.idestoria
    LEFT JOIN SprintEstoria sp_es ON sp_es.estoria.idestoria = e.idestoria
    WHERE se.tipoentidade.idtipo_entidade = 3
      AND se.ativo = true
    GROUP BY se.idstatus,
             se.descstatus,
             se.cor,
             se.ordem
    ORDER BY se.ordem
""")
    List<SprintIndicadoresTarefaDTO> carregaIndicadoresTarefa(
            @Param("idsprint") Long idsprint);

    @Query("""
    SELECT new br.com.taskcontroller.Record.Estoria.RoadmapFuturoDTO(
                            s.idsprint,
                            s.descsprint,
                            s.dtiniciosprint,
                            s.dtfinalsprint,
                            COUNT(e.idestoria) AS qtd_estorias,
                            COUNT(t.idtarefa) AS qtd_tarefas,
                            COALESCE(SUM(e.horas_estimadas), 0) AS horas_estimadas)
                     FROM Sprint s
                     LEFT JOIN SprintEstoria se ON se.sprint.idsprint = s.idsprint
                     LEFT JOIN Estoria e ON e.idestoria = se.estoria.idestoria
                     LEFT JOIN Tarefa t ON t.estoria.idestoria = e.idestoria
                     WHERE s.empreendimento.idempreendimento = :idEmpreendimento
                       AND s.dtiniciosprint > CURRENT_DATE()
                     GROUP BY s.empreendimento.idempreendimento,
                              s.idsprint,
                              s.descsprint,
                              s.dtiniciosprint,
                              s.dtfinalsprint
                     ORDER BY s.dtiniciosprint
""")
    List<RoadmapFuturoDTO> refinarSprint(@Param("idEmpreendimento") Long idEmpreendimento);
}