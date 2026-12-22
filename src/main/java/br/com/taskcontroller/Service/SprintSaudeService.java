package br.com.taskcontroller.Service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class SprintSaudeService {

    public String calcularSaude(
            Long totalTarefa,
            BigDecimal progressoEsperado,
            BigDecimal progressoReal) {

        if (totalTarefa == 0) {
            return "SEM_PLANEJAMENTO";
        }

        BigDecimal atraso = progressoEsperado.subtract(progressoReal);

        if (atraso.compareTo(BigDecimal.valueOf(25)) > 0) {
            return "CRITICA";
        }

        if (atraso.compareTo(BigDecimal.valueOf(10)) > 0) {
            return "ATENCAO";
        }

        return "SAUDAVEL";
    }
}