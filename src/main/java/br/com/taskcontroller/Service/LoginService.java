package br.com.taskcontroller.Service;

import br.com.taskcontroller.Modelo.Papel;
import br.com.taskcontroller.Modelo.Perfil;
import br.com.taskcontroller.Record.Usuario.UsuarioAutenticacaoDTO;
import br.com.taskcontroller.Record.Usuario.UsuarioLoginDTO;
import br.com.taskcontroller.Respository.LoginRepository;
import br.com.taskcontroller.Respository.PapelPermissaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoginService {
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Autowired
    private LoginRepository repository;

    @Autowired
    private PapelService papelService;

    @Autowired
    private PapelPermissaoRepository papelPermissaoRepository;

    public Optional<UsuarioLoginDTO> autenticar(String login, String senha) {
        UsuarioAutenticacaoDTO usuario = repository.findByLogin(login);
/*
        07/08/2026 - Se der problema na senha
        System.out.println(usuario);
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hash = encoder.encode("admin");
        System.out.println(hash); // -> Gravar esse conteudo na base
*/
        if (usuario != null && encoder.matches(senha, usuario.senha())) {
            // Recuperar o papel
            Papel papel = papelService.buscarPorId(usuario.idPapel());

            // Recuperar o perfil
            Perfil perfil = papel.getPerfil();

            // Recuperar permissões
            List<String> permissoes = papelPermissaoRepository.listarCodigosPermissoes(usuario.idPapel());
            UsuarioLoginDTO dto = new UsuarioLoginDTO(
                    usuario.idusuario(),
                    usuario.nome(),
                    usuario.login(),
                    usuario.idPapel(),
                    perfil.getIdperfil_acesso(),
                    perfil.getDesc_perfil_acesso(),
                    usuario.superadmim(),
                    permissoes);

            return Optional.of(dto);
        }

        return Optional.empty();
    }
}