package br.com.taskcontroller.Record.Papel;

import java.math.BigDecimal;

public record PapelListagemDTO(
        Long idpapel,
        String descpapel,
        BigDecimal valorhora,
        boolean ativo,
        int tipopapel,
        String desctipopapel,
        Long tipoperfil,
        String desctipoperfil,
        boolean superadmim) {
}
