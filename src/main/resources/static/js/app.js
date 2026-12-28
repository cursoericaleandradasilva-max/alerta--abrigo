let listaAlertas = [];
let listaAbrigos = [];
let callbackConfirmarModal = null;

const LABELS_TIPO = {
    ENCHENTE: "Enchente",
    DESLIZAMENTO: "Deslizamento",
    INCENDIO: "Incêndio",
    VENDAVAL: "Vendaval",
    CALOR_EXTREMO: "Calor Extremo",
    EMERGENCIA_SANITARIA: "Emergência Sanitária"
};

const LABELS_GRAVIDADE = {
    CRITICA: "Crítica",
    ALTA: "Alta",
    MODERADA: "Moderada",
    BAIXA: "Baixa"
};

const LABELS_STATUS = {
    Ativo: "Ativo",
    EmAtendimento: "Em Atendimento",
    Encerrado: "Encerrado"
};

document.addEventListener("DOMContentLoaded", () => {
    carregarTudo();

    document.getElementById("formAlerta").addEventListener("submit", emitirAlerta);
    document.getElementById("formAbrigo").addEventListener("submit", cadastrarAbrigo);

    document.getElementById("btnRecarregarAlertas").addEventListener("click", carregarAlertas);
    document.getElementById("btnRecarregarAbrigos").addEventListener("click", carregarAbrigos);

    document.getElementById("filtroAlertaTexto").addEventListener("input", renderizarAlertas);
    document.getElementById("filtroAlertaStatus").addEventListener("change", renderizarAlertas);

    document.getElementById("filtroAbrigoRegiao").addEventListener("input", renderizarAbrigos);
    document.getElementById("filtroAbrigoDisponibilidade").addEventListener("change", renderizarAbrigos);

    document.getElementById("btnFecharModal").addEventListener("click", fecharModal);
    document.getElementById("btnCancelarModal").addEventListener("click", fecharModal);
    document.getElementById("btnConfirmarModal").addEventListener("click", () => {
        if (typeof callbackConfirmarModal === "function") {
            callbackConfirmarModal();
        }
    });
});

async function carregarTudo() {
    await Promise.all([carregarAlertas(), carregarAbrigos()]);
}

async function carregarAlertas() {
    try {
        const resp = await fetch("/api/v1/alertas");
        if (!resp.ok) throw new Error("Falha ao buscar alertas.");
        listaAlertas = await resp.json();
        atualizarKPIs();
        renderizarAlertas();
    } catch (err) {
        document.getElementById("tabelaAlertas").innerHTML =
            `<tr><td colspan="5" class="text-center py-4" style="color:#b91c1c;">${escapeHtml(err.message)}</td></tr>`;
    }
}

async function carregarAbrigos() {
    try {
        const resp = await fetch("/api/v1/abrigos");
        if (!resp.ok) throw new Error("Falha ao buscar abrigos.");
        listaAbrigos = await resp.json();
        atualizarKPIs();
        renderizarAbrigos();
    } catch (err) {
        document.getElementById("tabelaAbrigos").innerHTML =
            `<tr><td colspan="5" class="text-center py-4" style="color:#b91c1c;">${escapeHtml(err.message)}</td></tr>`;
    }
}

function atualizarKPIs() {
    const ativos = listaAlertas.filter(a => a.status !== "Encerrado").length;
    const criticos = listaAlertas.filter(a => a.gravidade === "CRITICA" && a.status !== "Encerrado").length;
    const abrigosAbertos = listaAbrigos.filter(a => a.aberto).length;
    const vagasDisponiveis = listaAbrigos.filter(a => a.aberto).reduce((soma, a) => soma + a.vagasDisponiveis, 0);

    document.getElementById("kpiAlertasAtivos").textContent = ativos;
    document.getElementById("kpiAlertasCriticos").textContent = criticos;
    document.getElementById("kpiAbrigosAbertos").textContent = abrigosAbertos;
    document.getElementById("kpiVagasDisponiveis").textContent = vagasDisponiveis;
}

function renderizarAlertas() {
    const texto = document.getElementById("filtroAlertaTexto").value.toLowerCase().trim();
    const status = document.getElementById("filtroAlertaStatus").value;

    const filtrados = listaAlertas.filter(item => {
        const tipoExibido = (LABELS_TIPO[item.tipo] || item.tipo).toLowerCase();
        const bateTexto = texto === "" ||
            item.tipo.toLowerCase().includes(texto) ||
            tipoExibido.includes(texto) ||
            item.regiao.toLowerCase().includes(texto) ||
            item.descricao.toLowerCase().includes(texto);
        const bateStatus = status === "TODOS" || item.status === status;
        return bateTexto && bateStatus;
    });

    const tbody = document.getElementById("tabelaAlertas");
    if (filtrados.length === 0) {
        tbody.innerHTML = '<tr><td colspan="5" class="text-center py-4">Nenhum alerta encontrado.</td></tr>';
        return;
    }

    tbody.innerHTML = filtrados.map(item => `
        <tr>
            <td>
                <strong>${escapeHtml(LABELS_TIPO[item.tipo] || item.tipo)}</strong>
                <div class="sub-text">${escapeHtml(item.descricao)}</div>
            </td>
            <td><span class="badge badge-${escapeHtml(item.gravidade)}">${escapeHtml(LABELS_GRAVIDADE[item.gravidade] || item.gravidade)}</span></td>
            <td>${escapeHtml(item.regiao)}</td>
            <td>
                <span class="badge badge-${escapeHtml(item.status)}">${escapeHtml(LABELS_STATUS[item.status] || item.status)}</span>
                <div class="sub-text">${escapeHtml(item.detalheStatus)}</div>
            </td>
            <td class="text-right">
                <div class="action-btns">${botoesAlerta(item.id, item.status)}</div>
            </td>
        </tr>
    `).join("");
}

function botoesAlerta(id, status) {
    if (status === "Ativo") {
        return `
            <button class="btn btn-sm btn-outline" onclick="abrirModalStatusAlerta('${escapeHtml(id)}', 'EM_ATENDIMENTO')">Atender</button>
            <button class="btn btn-sm btn-primary" onclick="abrirModalStatusAlerta('${escapeHtml(id)}', 'ENCERRADO')">Encerrar</button>
        `;
    }
    if (status === "EmAtendimento") {
        return `<button class="btn btn-sm btn-primary" onclick="abrirModalStatusAlerta('${escapeHtml(id)}', 'ENCERRADO')">Encerrar</button>`;
    }
    return '<span class="sub-text">Concluído</span>';
}

function renderizarAbrigos() {
    const filtro = document.getElementById("filtroAbrigoRegiao").value.toLowerCase().trim();
    const modo = document.getElementById("filtroAbrigoDisponibilidade").value;

    const filtrados = listaAbrigos.filter(item => {
        const bateTexto = filtro === "" ||
            item.nome.toLowerCase().includes(filtro) ||
            item.endereco.toLowerCase().includes(filtro) ||
            item.regiao.toLowerCase().includes(filtro);
        const bateDisp = modo === "TODOS" || (item.aberto && item.vagasDisponiveis > 0);
        return bateTexto && bateDisp;
    });

    const tbody = document.getElementById("tabelaAbrigos");
    if (filtrados.length === 0) {
        tbody.innerHTML = '<tr><td colspan="5" class="text-center py-4">Nenhum abrigo encontrado.</td></tr>';
        return;
    }

    tbody.innerHTML = filtrados.map(item => {
        const percentual = item.capacidadeTotal > 0
            ? Math.round((item.vagasOcupadas / item.capacidadeTotal) * 100)
            : 0;
        const classeBarra = percentual >= 85 ? "progress-fill high" : "progress-fill";

        return `
            <tr>
                <td>
                    <strong>${escapeHtml(item.nome)}</strong>
                    <div class="sub-text">${escapeHtml(item.endereco)}</div>
                </td>
                <td>${escapeHtml(item.regiao)}</td>
                <td>
                    <span>${item.vagasOcupadas} / ${item.capacidadeTotal} (${percentual}%)</span>
                    <div class="progress-bar"><div class="${classeBarra}" style="width:${percentual}%;"></div></div>
                </td>
                <td><strong>${item.vagasDisponiveis}</strong></td>
                <td class="text-right">
                    <div class="action-btns">
                        <button class="btn btn-sm btn-primary" onclick="abrirModalVagas('${escapeHtml(item.id)}', 'ocupar')">Ocupar</button>
                        <button class="btn btn-sm btn-outline" onclick="abrirModalVagas('${escapeHtml(item.id)}', 'liberar')">Liberar</button>
                    </div>
                </td>
            </tr>
        `;
    }).join("");
}

async function emitirAlerta(e) {
    e.preventDefault();
    const payload = {
        tipo: document.getElementById("alertaTipo").value,
        gravidade: document.getElementById("alertaGravidade").value,
        regiao: document.getElementById("alertaRegiao").value.trim(),
        descricao: document.getElementById("alertaDescricao").value.trim()
    };

    try {
        const resp = await fetch("/api/v1/alertas", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        if (!resp.ok) throw new Error(await lerErro(resp));
        document.getElementById("formAlerta").reset();
        showToast("Alerta emitido com sucesso.", "success");
        await carregarAlertas();
    } catch (err) {
        showToast(err.message, "error");
    }
}

async function cadastrarAbrigo(e) {
    e.preventDefault();
    const payload = {
        nome: document.getElementById("abrigoNome").value.trim(),
        endereco: document.getElementById("abrigoEndereco").value.trim(),
        regiao: document.getElementById("abrigoRegiao").value.trim(),
        capacidadeTotal: parseInt(document.getElementById("abrigoCapacidade").value, 10)
    };

    try {
        const resp = await fetch("/api/v1/abrigos", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });
        if (!resp.ok) throw new Error(await lerErro(resp));
        document.getElementById("formAbrigo").reset();
        document.getElementById("abrigoCapacidade").value = "100";
        showToast("Abrigo cadastrado com sucesso.", "success");
        await carregarAbrigos();
    } catch (err) {
        showToast(err.message, "error");
    }
}

function abrirModalStatusAlerta(id, novoStatus) {
    document.getElementById("modalCampoTexto").classList.remove("hidden");
    document.getElementById("modalCampoNumero").classList.add("hidden");

    const input = document.getElementById("modalInputTexto");
    if (novoStatus === "EM_ATENDIMENTO") {
        document.getElementById("modalTitulo").textContent = "Iniciar Atendimento";
        document.getElementById("modalLabelTexto").textContent = "Equipe Responsável:";
        input.value = "Defesa Civil Municipal";
    } else {
        document.getElementById("modalTitulo").textContent = "Encerrar Alerta";
        document.getElementById("modalLabelTexto").textContent = "Resolução / Motivo:";
        input.value = "Situação normalizada na região.";
    }

    callbackConfirmarModal = async () => {
        try {
            const resp = await fetch(`/api/v1/alertas/${id}/status`, {
                method: "PATCH",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ novoStatusTipo: novoStatus, detalhe: input.value.trim() })
            });
            if (!resp.ok) throw new Error(await lerErro(resp));
            fecharModal();
            showToast("Status do alerta atualizado.", "success");
            await carregarAlertas();
        } catch (err) {
            showToast(err.message, "error");
        }
    };

    document.getElementById("modalAcao").classList.remove("hidden");
}

function abrirModalVagas(id, acao) {
    document.getElementById("modalCampoTexto").classList.add("hidden");
    document.getElementById("modalCampoNumero").classList.remove("hidden");

    const inputNum = document.getElementById("modalInputNumero");
    inputNum.value = "10";
    document.getElementById("modalTitulo").textContent = acao === "ocupar" ? "Ocupar Vagas" : "Liberar Vagas";
    document.getElementById("modalLabelNumero").textContent =
        acao === "ocupar" ? "Quantidade de pessoas a abrigar:" : "Quantidade de vagas a liberar:";

    const rota = acao === "ocupar" ? "ocupacoes" : "liberacoes";

    callbackConfirmarModal = async () => {
        try {
            const qtd = parseInt(inputNum.value, 10);
            const resp = await fetch(`/api/v1/abrigos/${id}/${rota}`, {
                method: "PATCH",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ quantidade: qtd })
            });
            if (!resp.ok) throw new Error(await lerErro(resp));
            fecharModal();
            showToast(acao === "ocupar" ? "Vagas ocupadas com sucesso." : "Vagas liberadas com sucesso.", "success");
            await carregarAbrigos();
        } catch (err) {
            showToast(err.message, "error");
        }
    };

    document.getElementById("modalAcao").classList.remove("hidden");
}

function fecharModal() {
    document.getElementById("modalAcao").classList.add("hidden");
    callbackConfirmarModal = null;
}

async function lerErro(resp) {
    try {
        const body = await resp.json();
        return body.detail || body.title || "Erro na operação.";
    } catch {
        return "Erro na comunicação com a API.";
    }
}

function escapeHtml(valor) {
    if (valor === null || valor === undefined) return "";
    return String(valor)
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#39;");
}

function showToast(mensagem, tipo = "success") {
    const container = document.getElementById("toastContainer");
    const toast = document.createElement("div");
    toast.className = `toast toast-${tipo}`;
    toast.textContent = mensagem;
    container.appendChild(toast);
    setTimeout(() => toast.remove(), 4000);
}
