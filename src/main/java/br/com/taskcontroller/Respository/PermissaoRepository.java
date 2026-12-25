package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.Permissao;
import br.com.taskcontroller.Record.Perfil.PerfilComboDTO;
import br.com.taskcontroller.Record.Permissao.PermissaoComboDTO;
import br.com.taskcontroller.Record.Permissao.PermissaoListagemDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PermissaoRepository extends JpaRepository<Permissao, Long> {

    @Query("""
    SELECT distinct new br.com.taskcontroller.Record.Permissao.PermissaoComboDTO(
           p.idpermissao,
           p.codigo_permissao,
           p.desc_permissao
    )
    from Permissao p
    WHERE p.ativo = true
    ORDER BY p.desc_permissao
""")
    List<PermissaoComboDTO> mostrarComboPermissao();

    @Query("""
    SELECT distinct new br.com.taskcontroller.Record.Permissao.PermissaoListagemDTO(
           p.idpermissao,
           p.codigo_permissao,
           p.desc_permissao,
           p.modulo,
           p.ativo
    )
    from Permissao p
    ORDER BY p.idpermissao
""")
    List<PermissaoListagemDTO> listarPermissao();

}
