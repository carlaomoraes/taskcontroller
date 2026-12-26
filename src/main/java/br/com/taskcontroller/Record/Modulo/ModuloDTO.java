package br.com.taskcontroller.Record.Modulo;

public record ModuloDTO(
        Long idmodulo,
        String descmodulo,
        String codigo,
        int ordem,
        boolean ativo)
{
}
