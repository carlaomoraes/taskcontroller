package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.PerfilAcesso;
import br.com.taskcontroller.Record.Perfil.PerfilComboDTO;
import br.com.taskcontroller.Record.Perfil.PerfilListagemDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PerfilAcessoRepository extends JpaRepository<PerfilAcesso, Long> {

    @Query("""
    SELECT distinct new br.com.taskcontroller.Record.Perfil.PerfilComboDTO(
        p.idperfil_acesso,
        p.desc_perfil_acesso
    )
    from PerfilAcesso p
    WHERE p.ativo = true
    ORDER BY p.desc_perfil_acesso
""")
    List<PerfilComboDTO> montaComboPerfil();

    @Query("""
    SELECT distinct new br.com.taskcontroller.Record.Perfil.PerfilListagemDTO(
        p.idperfil_acesso,
        p.desc_perfil_acesso,
        p.ativo
    )
    from PerfilAcesso p
    WHERE p.idperfil_acesso = :idPerfil
    ORDER BY p.desc_perfil_acesso
""")
    PerfilListagemDTO buscaPorIDDTO(@Param("idPerfil") Long idPerfil);


}
