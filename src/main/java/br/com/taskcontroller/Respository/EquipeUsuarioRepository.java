package br.com.taskcontroller.Respository;

import br.com.taskcontroller.Modelo.Equipe_Usuario;
import br.com.taskcontroller.Modelo.Usuario;
import br.com.taskcontroller.Record.Equipe.EquipeEmpreendimentoDTO;
import br.com.taskcontroller.Record.Equipe.EquipeUsuarioDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface EquipeUsuarioRepository extends JpaRepository<Equipe_Usuario, Long> {
    @Query("""
       select distinct new br.com.taskcontroller.Record.Equipe.EquipeUsuarioDTO(
              eu.usuario.idusuario,
              eu.usuario.nome
       )
       from Equipe_Usuario eu
       where eu.equipe.idequipe = :idequipe
       """)
    List<EquipeUsuarioDTO> listarMembros(Long idequipe);
    @Modifying
    @Transactional
    @Query("""
       delete
       from Equipe_Usuario eu
       where eu.equipe.idequipe = :idEquipe
       and eu.usuario.idusuario = :idUsuario
       """)
    void removerMembro(@Param("idEquipe") Long idEquipe,
                    @Param("idUsuario") Long idUsuario);

    @Query("""
        select distinct new br.com.taskcontroller.Record.Equipe.EquipeUsuarioDTO(
              eu.usuario.idusuario,
              eu.usuario.nome
       )
       from Equipe_Usuario eu
     WHERE eu.equipe.idequipe = :idequipe
    ORDER BY eu.usuario.nome
""")
    List<EquipeUsuarioDTO> buscarUsuariosPorEquipe(@Param("idequipe") Long idequipe);

    @Query("""
    SELECT DISTINCT new br.com.taskcontroller.Record.Equipe.EquipeUsuarioDTO(
        u.idusuario,
        u.nome
       )
      FROM Usuario u
     WHERE u.idusuario NOT IN (SELECT eu.usuario.idusuario
                                 FROM Equipe_Usuario eu
                                WHERE eu.equipe.idequipe = :idequipe)
  ORDER BY u.nome""")
    List<EquipeUsuarioDTO> buscarUsuariosDisponiveis(@Param("idequipe") Long idequipe);

    @Query("""
    SELECT DISTINCT new br.com.taskcontroller.Record.Equipe.EquipeEmpreendimentoDTO(
                eu.usuario.idusuario,
                eu.usuario.nome,
                ee.empreendimento.idempreendimento)
    FROM Equipe_Usuario eu
    JOIN Empreendimento_Equipe ee ON ee.equipe = eu.equipe
    WHERE ee.empreendimento.idempreendimento = :idEmpreendimento
      AND eu.usuario.ativo = true
      AND eu.equipe.ativa = true
""")
    List<EquipeEmpreendimentoDTO> buscarUsuariosEmpreendimento(@Param("idEmpreendimento") Long idEmpreendimento);
}
