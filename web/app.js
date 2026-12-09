/*
  DaHorta : Capitulo 05
  O comportamento da tela, em JavaScript puro.
  Aqui acontece o consumo da API (fetch) e o desenho dos pratos (DOM).
  Nenhum framework: so o que o navegador ja oferece.
*/

const API = "http://localhost:8080/pratos";
const moeda = new Intl.NumberFormat("pt-BR", { style: "currency", currency: "BRL" });

const lista = document.getElementById("lista");
const status = document.getElementById("status");
const form = document.getElementById("form-prato");

async function carregarPratos() {
  mostrarStatus("Carregando o cardapio...");
  lista.innerHTML = "";
  try {
    const resposta = await fetch(API);
    if (!resposta.ok) {
      throw new Error("status " + resposta.status);
    }
    const pratos = await resposta.json();
    renderizar(pratos);
  } catch (erro) {
    mostrarStatus("Nao foi possivel carregar o cardapio. Confira se o servidor esta no ar e tente de novo.");
  }
}

function renderizar(pratos) {
  lista.innerHTML = "";
  if (pratos.length === 0) {
    mostrarStatus("O cardapio esta vazio. Adicione o primeiro prato abaixo.");
    return;
  }
  limparStatus();
  for (const prato of pratos) {
    lista.appendChild(criarCard(prato));
  }
}

function criarCard(prato) {
  const card = document.createElement("article");
  card.className = "card" + (prato.disponivel ? "" : " card--indisponivel");

  const titulo = document.createElement("h3");
  titulo.textContent = prato.nome;

  const descricao = document.createElement("p");
  descricao.className = "card__descricao";
  descricao.textContent = prato.descricao || "";

  const preco = document.createElement("span");
  preco.className = "card__preco";
  preco.textContent = moeda.format(Number(prato.preco));

  const selo = document.createElement("span");
  selo.className = "selo " + (prato.disponivel ? "selo--ok" : "selo--off");
  selo.textContent = prato.disponivel ? "Disponivel" : "Indisponivel";

  card.append(titulo, descricao, preco, selo);
  return card;
}

async function adicionarPrato(evento) {
  evento.preventDefault();

  const novo = {
    nome: form.nome.value.trim(),
    descricao: form.descricao.value.trim(),
    preco: Number(form.preco.value),
    categoriaId: Number(form.categoriaId.value),
    disponivel: form.disponivel.checked
  };

  try {
    const resposta = await fetch(API, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(novo)
    });
    if (!resposta.ok) {
      throw new Error("status " + resposta.status);
    }
    form.reset();
    carregarPratos();
  } catch (erro) {
    mostrarStatus("Nao foi possivel adicionar o prato. Tente novamente.");
  }
}

function mostrarStatus(mensagem) {
  status.textContent = mensagem;
  status.hidden = false;
}

function limparStatus() {
  status.textContent = "";
  status.hidden = true;
}

form.addEventListener("submit", adicionarPrato);
carregarPratos();
