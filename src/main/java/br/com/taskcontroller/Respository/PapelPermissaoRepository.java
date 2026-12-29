package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.Papel_Permissao;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.taskcontroller.Record.Permissao.PermissaoListagemDTO;

import java.util.List;

public interface PapelPermissaoRepository
        extends JpaRepository<Papel_Permissao, Long> {

    @Query("""
    SELECT new br.com.taskcontroller.Record.Permissao.PermissaoListagemDTO(
        p.idpermissao,
        p.codigo_permissao,
        p.desc_permissao,
        m.idmodulo,
        m.descmodulo,
        p.ativo
    )
    FROM Permissao p
    JOIN p.modulo m
    WHERE p.ativo = true
      AND p.idpermissao NOT IN (
          SELECT pp.permissao.idpermissao
          FROM Papel_Permissao pp
          WHERE pp.papel.idpapel = :idPapel
      )
    ORDER BY m.descmodulo, p.desc_permissao
""")
    List<PermissaoListagemDTO> listarDisponiveis(@Param("idPapel") Long idPapel);

    @Query("""
    SELECT new br.com.taskcontroller.Record.Permissao.PermissaoListagemDTO(
        p.idpermissao,
        p.codigo_permissao,
        p.desc_permissao,
        m.idmodulo,
        m.descmodulo,
        p.ativo
    )
    FROM Papel_Permissao pp
    JOIN pp.permissao p
    JOIN p.modulo m
    WHERE pp.papel.idpapel = :idPapel
      AND p.ativo = true
    ORDER BY m.descmodulo, p.desc_permissao
""")
    List<PermissaoListagemDTO> listarVinculadas(@Param("idPapel") Long idPapel);

    @Query("""
    SELECT DISTINCT p.codigo_permissao
    FROM Papel_Permissao pp
    JOIN pp.permissao p
    WHERE pp.papel.idpapel = :idPapel
      AND p.ativo = true
    ORDER BY p.codigo_permissao
""")
    List<String> listarCodigosPermissoes(@Param("idPapel") Long idPapel);
}