package br.com.taskcontroller.Record.Permissao;

import java.util.List;

public record PapelPermissaoRequestDTO(
        Long idpapel,
        List<Long> permissoes
) {
}
