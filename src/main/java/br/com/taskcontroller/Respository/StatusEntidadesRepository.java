package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.StatusEntidades;
import br.com.taskcontroller.Record.Status.StatusDTO;
import br.com.taskcontroller.Record.Status.StatusTransicaoDTO;
import br.com.taskcontroller.Record.Status.TipoEntidadeDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StatusEntidadesRepository
        extends JpaRepository<StatusEntidades, Long> {

    @Query("""
    SELECT COALESCE(MAX(s.ordem), 0)
    FROM StatusEntidades s
    WHERE s.tipoentidade.idtipo_entidade = :idTipoEntidade
         AND s.finalizado = false
         AND s.cancelado = false
         AND s.ativo = true
""")
    Integer buscarMaiorOrdem(@Param("idTipoEntidade") Long idTipoEntidade);

    @Query("""
        SELECT new br.com.taskcontroller.Record.Status.TipoEntidadeDTO(
                    idstatus,
                descstatus,
                ativo)
        FROM StatusEntidades s
       WHERE s.tipoentidade.idtipo_entidade = :idTipoEntidade
         AND s.finalizado = false
         AND s.cancelado = false
         AND ativo = true
""")
    List<TipoEntidadeDTO> montaComboOrigem(@Param("idTipoEntidade") Long idTipoEntidade);

    @Query("""
        SELECT new br.com.taskcontroller.Record.Status.StatusDTO(
                    idstatus,
                    descstatus,
                    ativo,
                    cor)
        FROM StatusEntidades s
       WHERE s.tipoentidade.idtipo_entidade = :idTipoEntidade
         AND s.finalizado = false
         AND s.cancelado = false
         AND s.ativo = true
         AND s.ordem > (select ordem FROM StatusEntidades s 
                        WHERE s.tipoentidade.idtipo_entidade = :idTipoEntidade
                        AND s.idstatus = :idStatusOrigem
                        AND s.finalizado = false
                        AND s.cancelado = false
                        AND ativo = true) 
     ORDER BY s.ordem                   
""")
    List<StatusDTO> mostraStatusDisponiveis(@Param("idTipoEntidade") Long idTipoEntidade,
                                            @Param("idStatusOrigem") Long idStatusOrigem);


    @Query("""
        SELECT COALESCE(idstatus,0) as Origem
        FROM StatusEntidades s
       WHERE s.tipoentidade.idtipo_entidade = :idTipoEntidade
         
         AND s.ativo = true
         AND s.inicial = true
""")
    Long achaOrigem(@Param("idTipoEntidade") Long idTipoEntidade);

    @Query("""
    SELECT new br.com.taskcontroller.Record.Status.StatusTransicaoDTO(
        s.idstatus,
        s.descstatus,
        s.ativo,
        s.ordem,
        s.cor
    )
    FROM StatusEntidades s
    WHERE s.idstatus = :idStatus
      AND s.tipoentidade.idtipo_entidade = :idTipoEntidade
""")
    Optional<StatusTransicaoDTO> buscarStatusAtual(
            @Param("idStatus") Long idStatus,
            @Param("idTipoEntidade") Long idTipoEntidade);
}