const PRODUTOS_INICIAIS = [
  { id: 1, nome: "Bowl Vegano", descricao: "Arroz integral, grão-de-bico, abacate e molho tahine", preco: 26.50 },
  { id: 2, nome: "Wrap de Grão-de-Bico", descricao: "Tortilha integral, homus, mix de folhas e legumes", preco: 22.00 },
  { id: 3, nome: "Salada da Horta", descricao: "Folhas orgânicas, tomate cereja, sementes e azeite", preco: 18.90 },
  { id: 4, nome: "Suco Verde Refrescante", descricao: "Couve, abacaxi, hortelã e gengibre prensado na hora", preco: 11.50 }
];

let catalogo = [...PRODUTOS_INICIAIS];
const comanda = new Map();

const fmtBRL = (valor) =>
  valor.toLocaleString("pt-BR", { style: "currency", currency: "BRL" });

async function carregarCardapio() {
  const statusEl = document.getElementById("status-api");
  try {
    const resp = await fetch("http://localhost:8080/produtos");
    if (!resp.ok) throw new Error("HTTP " + resp.status);
    const dados = await resp.json();
    if (Array.isArray(dados) && dados.length > 0) {
      catalogo = dados.map((p, idx) => ({
        id: p.id ?? idx + 1,
        nome: p.nome ?? "Produto",
        descricao: p.descricao ?? "Item do cardápio DaHorta",
        preco: Number(p.preco ?? 0)
      }));
      statusEl.textContent = "Conectado à API (:8080)";
    }
  } catch (_) {
    catalogo = [...PRODUTOS_INICIAIS];
    statusEl.textContent = "Modo local / demo";
  }
  renderizarCardapio();
}

function renderizarCardapio() {
  const filtro = (document.getElementById("busca-nome").value || "").trim().toLowerCase();
  const container = document.getElementById("lista-produtos");
  const filtrados = catalogo.filter(
    (p) => !filtro || p.nome.toLowerCase().includes(filtro) || p.descricao.toLowerCase().includes(filtro)
  );

  container.innerHTML = filtrados
    .map(
      (p) => `
      <article class="card-produto">
        <div>
          <h3>${p.nome}</h3>
          <p>${p.descricao}</p>
        </div>
        <div>
          <div class="preco">${fmtBRL(p.preco)}</div>
          <button type="button" class="btn-adicionar" data-id="${p.id}">Adicionar</button>
        </div>
      </article>
    `
    )
    .join("");

  container.querySelectorAll(".btn-adicionar").forEach((btn) => {
    btn.addEventListener("click", () => {
      const id = Number(btn.getAttribute("data-id"));
      const item = catalogo.find((x) => Number(x.id) === id);
      if (!item) return;
      const atual = comanda.get(id) || { produto: item, qtd: 0 };
      atual.qtd += 1;
      comanda.set(id, atual);
      renderizarComanda();
    });
  });
}

function renderizarComanda() {
  const ul = document.getElementById("itens-comanda");
  const totalEl = document.getElementById("total-comanda");
  let total = 0;

  if (comanda.size === 0) {
    ul.innerHTML = '<li class="item-comanda"><span>Nenhum item adicionado</span></li>';
    totalEl.textContent = fmtBRL(0);
    return;
  }

  ul.innerHTML = Array.from(comanda.values())
    .map(({ produto, qtd }) => {
      const subtotal = produto.preco * qtd;
      total += subtotal;
      return `
        <li class="item-comanda">
          <span>${qtd}x ${produto.nome}</span>
          <strong>${fmtBRL(subtotal)}</strong>
        </li>
      `;
    })
    .join("");

  totalEl.textContent = fmtBRL(total);
}

document.getElementById("busca-nome").addEventListener("input", renderizarCardapio);
document.getElementById("btn-recarregar").addEventListener("click", carregarCardapio);
document.getElementById("btn-enviar-pedido").addEventListener("click", () => {
  const msg = document.getElementById("mensagem-comanda");
  if (comanda.size === 0) {
    msg.textContent = "Adicione pelo menos um item antes de confirmar.";
    return;
  }
  const resumo = Array.from(comanda.values())
    .map(({ produto, qtd }) => `${qtd}x ${produto.nome}`)
    .join(", ");
  comanda.clear();
  renderizarComanda();
  msg.textContent = `Pedido enviado para a cozinha: ${resumo}.`;
});

carregarCardapio();
renderizarComanda();
