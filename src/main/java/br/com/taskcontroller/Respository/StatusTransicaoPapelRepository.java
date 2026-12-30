package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.StatusTransicaoPapel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StatusTransicaoPapelRepository extends JpaRepository<StatusTransicaoPapel, Long> {
    @Query("""
        SELECT stp
        FROM StatusTransicaoPapel stp
        WHERE stp.status_transicao.idtransicao = :idTransicao
    """)
    List<StatusTransicaoPapel> listarPapeis(
                @Param("idTransicao") Long idTransicao);

    @Query("""
        SELECT CASE WHEN COUNT(stp) > 0
                    THEN true ELSE false END
        FROM StatusTransicaoPapel stp
        WHERE stp.status_transicao.idtransicao = :idTransicao
          AND stp.papel.idpapel = :idPapel
    """)
    boolean possuiPermissao(
                @Param("idTransicao") Long idTransicao,
                @Param("idPapel") Long idPapel);

    @Query("""
    SELECT stp.papel.descpapel
    FROM StatusTransicaoPapel stp
    WHERE stp.status_transicao.idtransicao = :idTransicao
    ORDER BY stp.papel.descpapel
""")
    List<String> listarNomePapeis(@Param("idTransicao") Long idTransicao);

    @Modifying
    @Query("""
    DELETE FROM StatusTransicaoPapel stp
    WHERE stp.status_transicao.idtransicao = :idTransicao
""")
    void removerPapeis(
            @Param("idTransicao") Long idTransicao);
 }
