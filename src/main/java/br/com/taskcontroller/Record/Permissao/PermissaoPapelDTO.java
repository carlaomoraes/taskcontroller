package br.com.taskcontroller.Record.Permissao;

public record PermissaoPapelDTO(
        Long idpermissao,
        String codigo_permissao,
        String desc_permissao,
        Long idmodulo,
        String descmodulo,
        boolean ativo        )
{
}
