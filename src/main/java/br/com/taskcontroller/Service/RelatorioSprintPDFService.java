package br.com.taskcontroller.Service;

import br.com.taskcontroller.DTO.Relatorios.RelatorioCustoSprintDTO;
import br.com.taskcontroller.DTO.Relatorios.RelatorioEmpreendimentoCustoDetalhadoDTO;
import br.com.taskcontroller.DTO.Relatorios.RelatorioEmpreendimentoDTO;
import br.com.taskcontroller.DTO.Relatorios.RelatorioEmpreendimentoDetalhadoDTO;
import br.com.taskcontroller.Utilidades.ResolveTempo;
import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;
import br.com.taskcontroller.Record.Relatorios.RelatorioSprintDTO;

import java.awt.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.io.ByteArrayOutputStream;
import java.util.Locale;

@Service
public class RelatorioSprintPDFService {

    public byte[] gerarPDF_Sprint(List<RelatorioSprintDTO> sprints) {
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DecimalFormat formatoPorc = new DecimalFormat(
                "0.00",
                DecimalFormatSymbols.getInstance(
                        Locale.forLanguageTag("pt-BR")
                )
        );

        try (ByteArrayOutputStream output = new ByteArrayOutputStream()) {

            Document document = new Document(PageSize.A4.rotate());

            PdfWriter.getInstance(document, output);
            document.open();

            Font titulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);

            Paragraph cabecalho = new Paragraph("TaskController 1.0 - Relatório Gerencial de Sprints", titulo);

            cabecalho.setAlignment(Element.ALIGN_CENTER);
            cabecalho.setSpacingAfter(20);

            document.add(cabecalho);

            PdfPTable tabela = new PdfPTable(10);
            tabela.setWidthPercentage(100);

            String[] colunas = {
                    "ID", "Sprint", "Início", "Fim",
                    "Status", "Estórias", "Tarefas",
                    "Estimadas", "Realizadas", "Progresso"
            };

            for (String coluna : colunas) {
                PdfPCell celula = new PdfPCell(
                        new Phrase(coluna)
                );
                celula.setBackgroundColor(Color.LIGHT_GRAY);
                celula.setPadding(5);
                tabela.addCell(celula);
            }

            for (RelatorioSprintDTO sprint : sprints) {
                tabela.addCell(String.valueOf(sprint.idsprint()));
                tabela.addCell(sprint.descsprint());
                tabela.addCell(sprint.dtiniciosprint().format(formatoData));
                tabela.addCell(sprint.dtfinalsprint().format(formatoData));
                tabela.addCell(sprint.descstatus());
                tabela.addCell(String.valueOf(sprint.contEstorias()));
                tabela.addCell(String.valueOf(sprint.contTarefas()));
                tabela.addCell(sprint.totalHorasEstimadas60());
                tabela.addCell(sprint.totalHorasRealizadas60());
                tabela.addCell(formatoPorc.format(sprint.progresso()) + "%");
            }

            document.add(tabela);
            document.close();

            return output.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Erro ao gerar relatório PDF de Sprints", e
            );
        }
    }
    public byte[] gerarPDF_Empreendimento(List<RelatorioEmpreendimentoDTO> consolidado,
                                          List<RelatorioEmpreendimentoDetalhadoDTO> detalhado) {
        String[] colunas = new String[0];
        int numColunas = 0;
        long totalEpicos = 0;
        long totalEstorias;
        long totalTarefas;
        long totalEstimadas;
        long totalRealizadas;
        long totalSaldo;

        ResolveTempo resolveTempo = new ResolveTempo();

        try (ByteArrayOutputStream output = new ByteArrayOutputStream()) {

            Document document = new Document(PageSize.A4.rotate());

            PdfWriter.getInstance(document, output);
            document.open();

            Font titulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);

            Paragraph cabecalho = new Paragraph("TaskController 1.0 - Relatório Gerencial de Empreendimento", titulo);

            cabecalho.setAlignment(Element.ALIGN_CENTER);
            cabecalho.setSpacingAfter(20);

            document.add(cabecalho);
            if(consolidado != null) {
                colunas = new String[]{
                        "ID","Empreendimento", "Qtde Épicos", "Qtde Estórias", "Qtde Tarefas",
                        "Estimadas", "Realizadas", "Saldo"
                };
                numColunas = colunas.length;
            } else if (detalhado != null) {
                colunas = new String[] {
                        "ID",
                        "Empreendimento",
                        "ID Épico",
                        "Descrição",
                        "ID Estória",
                        "Descrição",
                        "ID Tarefa",
                        "Descrição",
                        "Criador",
                        "Responsável",
                        "Estimadas",
                        "Realizadas",
                        "Saldo"
                };
                numColunas = colunas.length;
            }
            PdfPTable tabela = new PdfPTable(numColunas);
            if(consolidado != null) {
                tabela.setWidths(new float[]{
                        0.5f,  // ID
                        2.5f,  // Empreendimento
                        1.2f,  // Qtde Épicos
                        1.2f,  // Qtde Estórias
                        1.2f,  // Qtde Tarefas
                        1.3f,  // Estimadas
                        1.3f,  // Realizadas
                        1.3f   // Saldo
                });
            } else if (detalhado != null) {
                tabela.setWidths(new float[]{
                        0.5f,  // ID
                        2.5f,  // Empreendimento
                        1.2f,  // ID EPICO
                        1.2f,  // DESCRIÇÃO ÉPICO
                        1.2f,  // ID ESTÓRIA
                        1.3f,  // DESCRIÇÃO ESTÓRIA
                        1.3f,  // ID TAREFA
                        1.3f,  // DESCRIÇÃO TAREFA
                        1.2f,  // CRIADOR
                        1.3f,  // RESPONSAVEL
                        1.3f,  // Realizadas
                        1.3f,  // Estimadas
                        1.3f   // Saldo
                });
            }

            tabela.setWidthPercentage(100);

            for (String coluna : colunas) {
                PdfPCell celula = new PdfPCell(
                        new Phrase(coluna)
                );
                celula.setBackgroundColor(Color.LIGHT_GRAY);
                celula.setPadding(5);
                tabela.addCell(celula);
            }
            totalEpicos = 0;
            totalEstorias = 0;
            totalTarefas = 0;
            totalEstimadas = 0;
            totalRealizadas = 0;
            totalSaldo = 0;

            if (consolidado != null) {
                for (RelatorioEmpreendimentoDTO empreendimentoDTO : consolidado) {
                    tabela.addCell(empreendimentoDTO.idempreendimento().toString());
                    tabela.addCell(empreendimentoDTO.descempreendimento());
                    tabela.addCell(empreendimentoDTO.contepico().toString());
                    tabela.addCell(empreendimentoDTO.contestoria().toString());
                    tabela.addCell(empreendimentoDTO.conttarefa().toString());
                    tabela.addCell(empreendimentoDTO.totalHorasEstimadas60());
                    tabela.addCell(empreendimentoDTO.totalHorasRealizadas60());
                    tabela.addCell(empreendimentoDTO.Saldo60());
                    // Totalização
                    totalEpicos += empreendimentoDTO.contepico();
                    totalEstorias += empreendimentoDTO.contestoria();
                    totalTarefas += empreendimentoDTO.conttarefa();
                    totalEstimadas += empreendimentoDTO.totalHorasEstimadas();
                    totalRealizadas += empreendimentoDTO.totalHorasRealizadas();
                }

                totalSaldo = totalEstimadas - totalRealizadas;

            } else if (detalhado != null) {
                totalEstimadas = 0;
                totalRealizadas = 0;
                for (RelatorioEmpreendimentoDetalhadoDTO empreendimentoDTO : detalhado) {
                    tabela.addCell(empreendimentoDTO.idempreendimento().toString());
                    tabela.addCell(empreendimentoDTO.descempreendimento());
                    tabela.addCell(empreendimentoDTO.idepico().toString());
                    tabela.addCell(empreendimentoDTO.nomeepico());
                    tabela.addCell(empreendimentoDTO.idestoria().toString());
                    tabela.addCell(empreendimentoDTO.descestoria());
                    tabela.addCell(empreendimentoDTO.idtarefa().toString());
                    tabela.addCell(empreendimentoDTO.desctarefa());
                    tabela.addCell(empreendimentoDTO.criador());
                    tabela.addCell(empreendimentoDTO.responsavel());
                    tabela.addCell(empreendimentoDTO.totalHorasEstimadas60());
                    tabela.addCell(empreendimentoDTO.totalHorasRealizadas60());
                    tabela.addCell(empreendimentoDTO.Saldo60());
                    // Totalização
                    totalEstimadas += empreendimentoDTO.totalHorasEstimadas();
                    totalRealizadas += empreendimentoDTO.totalHorasRealizadas();
                }
                totalSaldo = totalEstimadas - totalRealizadas;
            }
            PdfPCell celulaTotal = new PdfPCell(
                    new Phrase("TOTAL GERAL")
            );

            celulaTotal.setColspan(consolidado != null ? 2 : 10);
            celulaTotal.setBackgroundColor(Color.LIGHT_GRAY);

            tabela.addCell(celulaTotal);

// Quantidades somente no consolidado
            if (consolidado != null) {
                tabela.addCell(String.valueOf(totalEpicos));
                tabela.addCell(String.valueOf(totalEstorias));
                tabela.addCell(String.valueOf(totalTarefas));
            }

// Horas para ambos os relatórios
            tabela.addCell(resolveTempo.transformarToSexagesimal(totalEstimadas));
            tabela.addCell(resolveTempo.transformarToSexagesimal(totalRealizadas));
            tabela.addCell(resolveTempo.transformarToSexagesimal(totalSaldo));

            document.add(tabela);
            document.close();

            return output.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public byte[] gerarPDF_Empreendimento_Custos(
            List<RelatorioCustoSprintDTO> consolidado,
            List<RelatorioEmpreendimentoCustoDetalhadoDTO> detalhado) {

        if ((consolidado == null && detalhado == null) ||
                (consolidado != null && detalhado != null)) {

            throw new IllegalArgumentException(
                    "Informe somente um tipo de relatório."
            );
        }

        String[] colunas;

        long totalEstimadas = 0;
        long totalRealizadas = 0;
        long totalSaldo = 0;

        BigDecimal totalCustoEstimado = BigDecimal.ZERO;
        BigDecimal totalCustoRealizado = BigDecimal.ZERO;
        BigDecimal totalSaldoFinanceiro = BigDecimal.ZERO;

        ResolveTempo resolveTempo = new ResolveTempo();

        NumberFormat moeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

        try (ByteArrayOutputStream output = new ByteArrayOutputStream()) {

            Document document = new Document(consolidado != null ? PageSize.A4.rotate(): PageSize.A3.rotate());
            PdfWriter.getInstance(document, output);
            document.open();

            // ==========================================
            // FONTES
            // ==========================================

            Font titulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);

            Font fonteCabecalho = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9);

            Font fonteDados = FontFactory.getFont(FontFactory.HELVETICA, 9);

            // ==========================================
            // TÍTULO
            // ==========================================

            Paragraph cabecalho = new Paragraph(
                    "TaskController 1.0 - Relatório Gerencial "
                            + "de Custos por Empreendimento",
                    titulo
            );

            cabecalho.setAlignment(Element.ALIGN_CENTER);
            cabecalho.setSpacingAfter(20);

            document.add(cabecalho);

            // ==========================================
            // DEFINIÇÃO DAS COLUNAS
            // ==========================================

            if (consolidado != null) {

                colunas = new String[]{
                        "ID",
                        "Empreendimento",
                        "ID Sprint",
                        "Sprint",
                        "ID Tarefa",
                        "Estimadas",
                        "Realizadas",
                        "Saldo Horas",
                        "Custo Estimado",
                        "Custo Realizado",
                        "Saldo Financeiro"
                };
            } else {
                colunas = new String[]{
                        "ID",
                        "Empreendimento",
                        "ID Épico",
                        "Descrição",
                        "ID Estória",
                        "Descrição",
                        "ID Tarefa",
                        "Descrição",
                        "Criador",
                        "Responsável",
                        "Estimadas",
                        "Realizadas",
                        "Saldo Horas",
                        "Custo Estimado",
                        "Custo Realizado",
                        "Saldo Financeiro"
                };
            }

            int numColunas = colunas.length;

            PdfPTable tabela = new PdfPTable(numColunas);

            tabela.setWidthPercentage(100);

            // ==========================================
            // LARGURA DAS COLUNAS
            // ==========================================

            if (consolidado != null) {

                tabela.setWidths(new float[]{
                        0.5f,  // ID
                        2.5f,  // Empreendimento
                        0.7f,  // ID Sprint
                        2.0f,  // Sprint
                        0.7f,  // ID Tarefa
                        1.3f,  // Estimadas
                        1.3f,  // Realizadas
                        1.3f,  // Saldo Horas
                        1.8f,  // Custo Estimado
                        1.8f,  // Custo Realizado
                        1.8f   // Saldo Financeiro
                });

            } else {

                tabela.setWidths(new float[]{
                        0.5f,  // ID
                        2.0f,  // Empreendimento
                        0.7f,  // ID Épico
                        2.0f,  // Descrição Épico
                        0.7f,  // ID Estória
                        2.0f,  // Descrição Estória
                        0.7f,  // ID Tarefa
                        2.5f,  // Descrição Tarefa
                        1.5f,  // Criador
                        1.5f,  // Responsável
                        1.3f,  // Estimadas
                        1.3f,  // Realizadas
                        1.3f,  // Saldo Horas
                        1.8f,  // Custo Estimado
                        1.8f,  // Custo Realizado
                        1.8f   // Saldo Financeiro
                });
            }

            // ==========================================
            // CABEÇALHO DA TABELA
            // ==========================================

            for (String coluna : colunas) {

                PdfPCell celula = new PdfPCell(
                        new Phrase(coluna, fonteCabecalho)
                );

                celula.setBackgroundColor(Color.LIGHT_GRAY);
                celula.setPadding(5);
                celula.setHorizontalAlignment(
                        Element.ALIGN_CENTER
                );

                tabela.addCell(celula);
            }

            tabela.setHeaderRows(1);

            // ==========================================
            // RELATÓRIO CONSOLIDADO
            // ==========================================

            if (consolidado != null) {

                for (RelatorioCustoSprintDTO dto : consolidado) {
                    String Saldo60 = resolveTempo.transformarToSexagesimal(dto.getTotalHorasEstimadas() - dto.getTotalHorasRealizadas());

                    BigDecimal custoEstimado = dto.getCustoRealizado() != null ? dto.getCustoRealizado(): BigDecimal.ZERO;

                    BigDecimal custoRealizado = dto.getCustoRealizado() != null ? dto.getCustoRealizado(): BigDecimal.ZERO;

                    BigDecimal saldoFinanceiro = custoEstimado.subtract(custoRealizado);

                    tabela.addCell(new Phrase(String.valueOf(dto.getIdEmpreendimento()), fonteDados));

                    tabela.addCell(new Phrase(dto.getDescempreendimento(), fonteDados));

                    tabela.addCell(new Phrase(String.valueOf(dto.getIdsprint()), fonteDados));

                    tabela.addCell(new Phrase(dto.getDescsprint(), fonteDados));

                    tabela.addCell(new Phrase(String.valueOf(dto.getIdtarefa()), fonteDados));

                    tabela.addCell(new Phrase(dto.getTotalHorasEstimadas60(), fonteDados));

                    tabela.addCell(new Phrase(dto.getTotalHorasRealizadas60(), fonteDados));

                    tabela.addCell(new Phrase(Saldo60, fonteDados));

                    tabela.addCell(new Phrase(
                            moeda.format(custoEstimado), fonteDados));

                    tabela.addCell(new Phrase(
                            moeda.format(custoRealizado), fonteDados));

                    tabela.addCell(new Phrase(
                            moeda.format(saldoFinanceiro), fonteDados));

                    // Totalização de horas

                    totalEstimadas += dto.getTotalHorasEstimadas();
                    totalRealizadas += dto.getTotalHorasRealizadas();

                    // Totalização financeira

                    totalCustoEstimado = totalCustoEstimado.add(
                            custoEstimado
                    );

                    totalCustoRealizado = totalCustoRealizado.add(
                            custoRealizado
                    );
                }

                // ==========================================
                // RELATÓRIO DETALHADO
                // ==========================================

            } else {
                for (RelatorioEmpreendimentoCustoDetalhadoDTO dto: detalhado) {
                    BigDecimal custoEstimado = dto.getCustoEstimado() != null ? dto.getCustoEstimado() : BigDecimal.ZERO;

                    BigDecimal custoRealizado = dto.getCustoRealizado() != null ? dto.getCustoRealizado(): BigDecimal.ZERO;

                    BigDecimal saldoFinanceiro = custoEstimado.subtract(custoRealizado);

                    tabela.addCell(new Phrase(String.valueOf(dto.getIdempreendimento()), fonteDados));

                    tabela.addCell(new Phrase(dto.getDescempreendimento(), fonteDados));

                    tabela.addCell(new Phrase(String.valueOf(dto.getIdepico()), fonteDados));

                    tabela.addCell(new Phrase(dto.getNomeepico(), fonteDados));

                    tabela.addCell(new Phrase(String.valueOf(dto.getIdestoria()), fonteDados));

                    tabela.addCell(new Phrase(dto.getDescestoria(), fonteDados));

                    tabela.addCell(new Phrase(String.valueOf(dto.getIdtarefa()), fonteDados));

                    tabela.addCell(new Phrase(dto.getDesctarefa(), fonteDados));

                    tabela.addCell(new Phrase(dto.getCriador(), fonteDados));

                    tabela.addCell(new Phrase(dto.getResponsavel(), fonteDados));

                    tabela.addCell(new Phrase(dto.getTotalHorasEstimadas60(), fonteDados));

                    tabela.addCell(new Phrase(dto.getTotalHorasRealizadas60(), fonteDados));

                    tabela.addCell(new Phrase(dto.getSaldo60(), fonteDados));

                    tabela.addCell(new Phrase(moeda.format(custoEstimado), fonteDados));

                    tabela.addCell(new Phrase(moeda.format(custoRealizado), fonteDados));

                    tabela.addCell(new Phrase(moeda.format(saldoFinanceiro), fonteDados));

                    // Totalização de horas

                    totalEstimadas += dto.getTotalHorasEstimadas();
                    totalRealizadas += dto.getTotalHorasRealizadas();

                    // Totalização financeira

                    totalCustoEstimado = totalCustoEstimado.add(
                            custoEstimado
                    );

                    totalCustoRealizado = totalCustoRealizado.add(
                            custoRealizado
                    );
                }
            }

            // ==========================================
            // CÁLCULO DOS SALDOS
            // ==========================================

            totalSaldo = totalEstimadas - totalRealizadas;

            totalSaldoFinanceiro = totalCustoEstimado.subtract(
                    totalCustoRealizado
            );

            // ==========================================
            // TOTAL GERAL
            // ==========================================

            PdfPCell celulaTotal = new PdfPCell(
                    new Phrase("TOTAL GERAL", fonteCabecalho)
            );

            celulaTotal.setColspan(numColunas - 6);
            celulaTotal.setBackgroundColor(Color.LIGHT_GRAY);
            celulaTotal.setPadding(5);

            tabela.addCell(celulaTotal);

            // Totalização de horas

            tabela.addCell(new Phrase(
                    resolveTempo.transformarToSexagesimal(
                            totalEstimadas), fonteCabecalho));

            tabela.addCell(new Phrase(
                    resolveTempo.transformarToSexagesimal(
                            totalRealizadas), fonteCabecalho));

            tabela.addCell(new Phrase(
                    resolveTempo.transformarToSexagesimal(
                            totalSaldo), fonteCabecalho));

            // Totalização financeira

            tabela.addCell(new Phrase(
                    moeda.format(totalCustoEstimado),
                    fonteCabecalho));

            tabela.addCell(new Phrase(
                    moeda.format(totalCustoRealizado),
                    fonteCabecalho));

            tabela.addCell(new Phrase(
                    moeda.format(totalSaldoFinanceiro),
                    fonteCabecalho));

            // ==========================================
            // FINALIZAÇÃO DO PDF
            // ==========================================

            document.add(tabela);

            document.close();

            return output.toByteArray();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Erro ao gerar relatório de custos: "
                            + e.getMessage(), e
            );
        }
    }
}
