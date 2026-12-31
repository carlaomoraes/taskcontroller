function mostrarMensagemNaTela(resultado, mensagem, tipoMensagem = "error") {
    const container = document.getElementById(resultado);
    let cor;
    switch (tipoMensagem) {
        case "clear":
            container.innerHTML = '';
            break;
        case "success":
            cor = "#16a34a";
            break;
        case "warning":
            cor = "#c2d329";
            break;
        case "error":
        default:
            cor = "#dc2626";
            break;
    }
    if (container) {
        container.innerHTML = `<p class="mensagem-centralizada" style="color:${cor}; text-align: center;">${mensagem}</p>`;
    } else {
        alert(mensagem); // Feedback visual simples caso não tenha o container
    }

}

//Verifica se a cor é válida
function corHexValida(cor) {
    return typeof cor === "string" &&
        /^#([0-9A-F]{3}){1,2}$/i.test(cor);
}

function formatarData(data) {
    if (!data) return "";

    const [ano, mes, dia] = data.split("-");
    return `${dia}/${mes}/${ano}`;
}

function formatarHora(horas) {
    if (!horas) return "00:00:00";

    const h = Math.floor(horas / 3600);
    const m = Math.floor((horas % 3600) / 60);
    const s = horas % 60;

    return `${String(h).padStart(2, '0')}:${String(m).padStart(2, '0')}:${String(s).padStart(2, '0')}`;
}
// ==============================================================
// FORMATAR DATA BR
// ==============================================================
function formatarDataBR(dataString) {
    if (!dataString) return '';
    const partes =dataString.split('-');
    if (partes.length !== 3) {
        return dataString;
    }
    return `${partes[2]}/${partes[1]}/${partes[0]}`;
}
function formatarDataHora(data) {
    if (!data) return "-";

    const [dataParte, horaParte] = data.split("T");
    const [ano, mes, dia] = dataParte.split("-");

    return `${dia}/${mes}/${ano} ${horaParte.substring(0, 8)}`;
}

function formatarMoeda(valor) {
    return Number(valor ?? 0).toLocaleString("pt-BR", {
        style: "currency",
        currency: "BRL"
    });
}

function converterMaiusculo(campo) {
    campo.value = campo.value.toUpperCase();
}
function transformarToSexagesimal(segundos) {

    const sinal = segundos < 0 ? "-" : "";

    segundos = Math.abs(segundos);

    const h = Math.floor(segundos / 3600);
    const m = Math.floor((segundos % 3600) / 60);
    const s = segundos % 60;

    return sinal +
        String(h).padStart(2, "0") + ":" +
        String(m).padStart(2, "0") + ":" +
        String(s).padStart(2, "0");
}

function obterIconeTipo(tipo) {
    switch (tipo) {
        case "BUG":
            return '<i class="bi bi-bug-fill text-danger"></i>';
        case "FUNCIONALIDADE":
            return '<i class="bi bi-stars text-primary"></i>';

        case "MELHORIA":
            return '<i class="bi bi-wrench text-warning"></i>';

        case "DOCUMENTACAO":
            return '<i class="bi bi-file-earmark-text text-secondary"></i>';

        case "TESTE":
            return '<i class="bi bi-check2-square text-success"></i>';

        default:
            return '<i class="bi bi-circle-fill text-secondary"></i>';
    }

}
function montarProgresso(percentual, tipo = "conclusao") {

    percentual = Number(percentual) || 0;

    const largura = Math.max(0, Math.min(percentual, 100));

    let cor = "#dc3545";

    if (tipo === "consumo") {

        // CONSUMO DE HORAS
        if (percentual > 100) {
            cor = "#dc3545"; // Vermelho
        } else if (percentual >= 100) {
            cor = "#fd7e14"; // Laranja
        } else if (percentual >= 75) {
            cor = "#ffc107"; // Amarelo
        } else {
            cor = "#198754"; // Verde
        }

    } else {

        // PERCENTUAL DE CONCLUSÃO
        if (percentual >= 100) {
            cor = "#198754";
        } else if (percentual >= 75) {
            cor = "#20c997";
        } else if (percentual >= 50) {
            cor = "#ffc107";
        } else if (percentual >= 25) {
            cor = "#fd7e14";
        }
    }

    return `
        <div class="progresso-grid">
            <div class="barra">
                <div class="preenchimento"
                     style="width:${largura}%; background:${cor};">
                </div>
            </div>
            <span>${percentual}%</span>
        </div>
    `;
}
function possuiPermissao(codigo) {

    const login = sessionStorage.getItem("usuarioLogin");

    const superadmin =
        sessionStorage.getItem("superadmin") === "true";

    if (superadmin) {
        return true;
    }

    const permissoes = JSON.parse(sessionStorage.getItem("permissoes") || "[]");

    return permissoes.includes(codigo);
}

function aplicarPermissoesMenu() {

    const superadmin =
        sessionStorage.getItem("superadmin") === "true";

    // 1. Superadministrador: liberar todos os menus
    if (superadmin) {

        document.querySelectorAll(
            ".menu-principal li"
        ).forEach(item => {
            item.hidden = false;
        });

        return;
    }

    // 2. Verificar permissões individuais
    document.querySelectorAll(
        ".menu-principal [data-permissao]"
    ).forEach(item => {

        item.hidden = !possuiPermissao(
            item.dataset.permissao
        );

    });

    // 3. Ocultar submenus do terceiro nível
    document.querySelectorAll(
        ".menu-principal .item-submenu"
    ).forEach(menu => {

        const itens = menu.querySelectorAll(
            ".menu-terceiro-nivel > li"
        );

        menu.hidden = ![...itens].some(
            item => !item.hidden
        );

    });

    // 4. Ocultar menus principais sem opções
    document.querySelectorAll(
        ".menu-principal .com-filho"
    ).forEach(menu => {

        const itens = menu.querySelectorAll(
            ".menu-suspenso > li"
        );

        menu.hidden = ![...itens].some(
            item => !item.hidden
        );

    });
}
function verificarAcessoFormulario(codigo) {

    if (!possuiPermissao(codigo)) {

        alert("Você não possui permissão para acessar este formulário.");

        window.location.replace("home.html");

        return false;
    }

    return true;
}
async function carregarStatus(
    idStatusAtual,
    ENTIDADE,
    idCombo,
    idResultado = "resultado"
) {

    const combo = document.getElementById(idCombo);

    if (!combo) {
        console.error(`Combo ${idCombo} não encontrado.`);
        return;
    }

    combo.innerHTML = '<option value="">Carregando...</option>';

    try {

        const linha = `${API_STATUS}/${encodeURIComponent(idStatusAtual)}/proximo/${ENTIDADE}`;

        const resposta = await fetch(linha);

        if (!resposta.ok) {
            throw new Error(`Erro ${resposta.status}`);
        }

        const dados = await resposta.json();

        const statusAtual = dados.statusAtual;
        const proximosStatus = dados.proximosStatus;

        combo.innerHTML = "";

        // Manter o status atual
        const opcaoAtual = document.createElement("option");

        opcaoAtual.value = statusAtual.idstatus;
        opcaoAtual.textContent = `Manter: ${statusAtual.descstatus}`;
        opcaoAtual.selected = true;

        combo.appendChild(opcaoAtual);

        // Montar as transições autorizadas
        proximosStatus.forEach(status => {

            const opcao = document.createElement("option");

            opcao.value = status.idstatus;

            opcao.textContent =
                `${statusAtual.descstatus} → ${status.descstatus}`;

            combo.appendChild(opcao);
        });

    } catch (error) {

        combo.innerHTML = '<option value="">Erro ao carregar status</option>';

        mostrarMensagemNaTela(
            idResultado,
            "Erro ao carregar status: " + error.message,
            "error"
        );
    }
}
async function acharOrdem(ENTIDADE, idResultado = "resultado") {

    try {

        const linha = `${API_STATUS}/acharOrigem?idTipoEntidade=${ENTIDADE}`;

        const resposta = await fetch(linha);

        if (!resposta.ok) {
            throw new Error(`Erro ${resposta.status}`);
        }

        return await resposta.json();

    } catch (error) {

        mostrarMensagemNaTela(
            idResultado,
            "Erro ao carregar status: " + error.message,
            "error"
        );
    }
}
async function verificarSessao() {

    try {

        const resposta = await fetch("/taskcontroller/sessao");

        if (resposta.status === 401) {

            sessionStorage.clear();

            window.location.replace("login.html");

            return false;
        }

        if (!resposta.ok) {
            throw new Error(`Erro ${resposta.status}`);
        }

        return true;

    } catch (error) {

        console.error("Erro ao verificar sessão:", error);

        return false;
    }
}