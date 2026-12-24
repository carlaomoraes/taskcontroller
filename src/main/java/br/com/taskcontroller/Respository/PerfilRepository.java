package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.Perfil;
import br.com.taskcontroller.Record.COMBO.EmpreendimentoComboDTO;
import br.com.taskcontroller.Record.Perfil.PerfilComboDTO;
import br.com.taskcontroller.Record.Perfil.PerfilListagemDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PerfilRepository extends JpaRepository<Perfil, Long> {

    @Query("""
    SELECT distinct new br.com.taskcontroller.Record.Perfil.PerfilComboDTO(
           p.idperfil_acesso,
           p.desc_perfil_acesso,
           p.ativo
    )
    from Perfil p
    WHERE p.ativo = true
    ORDER BY p.desc_perfil_acesso
""")
    List<PerfilComboDTO> mostrarComboPerfil();
}
