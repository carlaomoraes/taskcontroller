package br.com.taskcontroller.Record.Usuario;

import java.util.List;

public record UsuarioLoginDTO(
        Long idusuario,
        String nome,
        String login,
        Long idpapel,
        Long idperfil,
        String descperfil,
        boolean superadmin,
        List<String> permissoes
) {}