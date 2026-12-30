package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.StatusEntidades;
import br.com.taskcontroller.Modelo.StatusTransicao;
import br.com.taskcontroller.Record.Status.StatusTransicaoDTO;
import br.com.taskcontroller.Record.Status.StatusTransicaoListagemDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface StatusTransicaoRepository
        extends JpaRepository<StatusTransicao, Long> {

    @Query("""
    SELECT new br.com.taskcontroller.Record.Status.StatusTransicaoDTO(
        destino.idstatus,
        destino.descstatus,
        destino.ativo,
        destino.ordem,
        destino.cor
    )
    FROM StatusTransicao st
    JOIN st.statusOrigem origem
    JOIN st.statusDestino destino
    WHERE origem.idstatus = :idStatus
      AND origem.tipoentidade.idtipo_entidade = :idTipoEntidade
      AND destino.ativo = true
      AND (
          st.restringir_papel = false
          OR EXISTS (
              SELECT 1
              FROM StatusTransicaoPapel stp
              WHERE stp.status_transicao.idtransicao = st.idtransicao
                AND stp.papel.idpapel = :idPapel
          )
      )
    ORDER BY destino.ordem
""")
    List<StatusTransicaoDTO> buscarProximoStatus(
            @Param("idStatus") Long idStatus,
            @Param("idTipoEntidade") Long idTipoEntidade,
            @Param("idPapel") Long idPapel);

    @Query("""
    SELECT new br.com.taskcontroller.Record.Status.StatusTransicaoDTO(
                    idstatus,
                    descstatus,
                    ativo,
                    ordem,
                    cor)
          FROM StatusEntidades s
     WHERE s.tipoentidade.idtipo_entidade = :idTipoEntidade
       AND s.idstatus <> :idStatusOrigem
       AND NOT EXISTS (
            SELECT 1
              FROM StatusTransicao st
             WHERE st.statusOrigem.idstatus = :idStatusOrigem
               AND st.statusDestino.idstatus = s.idstatus
       )
     ORDER BY s.ordem
""")
    List<StatusTransicaoDTO> buscarStatusDisponiveis(
            @Param("idTipoEntidade") Long idTipoEntidade,
            @Param("idStatusOrigem") Long idStatusOrigem);

    @Query("""
    SELECT new br.com.taskcontroller.Record.Status.StatusTransicaoListagemDTO(
        st.idtransicao,
        o.idstatus,
        o.descstatus,
        o.cor,
        o.ordem,
        d.idstatus,
        d.descstatus,
        d.cor,
        d.ordem,
        st.restringir_papel
    )
    FROM StatusTransicao st
    JOIN st.statusOrigem o
    JOIN st.statusDestino d
    WHERE o.tipoentidade.idtipo_entidade = :idTipoEntidade
    ORDER BY o.idstatus, d.idstatus
""")
    List<StatusTransicaoListagemDTO> listarWorkflow(@Param("idTipoEntidade") Long idTipoEntidade);

    boolean existsByStatusOrigemIdstatusAndStatusDestinoIdstatus(Long idStatusOrigem, Long idStatusDestino);

    boolean existsByStatusOrigemAndStatusDestino(StatusEntidades origem, StatusEntidades destino);

    @Query("""
    SELECT stp.papel.descpapel
    FROM StatusTransicaoPapel stp
    WHERE stp.status_transicao.idtransicao = :idTransicao
    ORDER BY stp.papel.descpapel
""")
    List<String> listarNomePapeis(
            @Param("idTransicao") Long idTransicao);

    @Query("""
    SELECT st
    FROM StatusTransicao st
    WHERE st.statusOrigem.idstatus = :idOrigem
      AND st.statusDestino.idstatus = :idDestino
""")
    Optional<StatusTransicao> buscarTransicao(@Param("idOrigem") Long idOrigem, @Param("idDestino") Long idDestino);
}