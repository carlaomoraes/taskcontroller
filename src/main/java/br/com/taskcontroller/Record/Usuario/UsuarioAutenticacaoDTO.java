package br.com.taskcontroller.Record.Usuario;

public record UsuarioAutenticacaoDTO(
        Long idusuario,
        String nome,
        String login,
        String senha,
        Long idPapel,
        boolean superadmim,
        Long idperfil_acesso,
        String desc_perfil_acesso
)
{}