/*
  DaHorta : Capitulo 05
  O comportamento da tela, em JavaScript puro.
  Aqui acontece o consumo da API (fetch) e o desenho dos pratos (DOM).
  Nenhum framework: so o que o navegador ja oferece.
*/

// O endereco da API construida no Capitulo 04.
const API = "http://localhost:8080/pratos";

// Formata numero como dinheiro em real (R$).
const moeda = new Intl.NumberFormat("pt-BR", { style: "currency", currency: "BRL" });

// Referencias aos pontos da pagina que vamos manipular.
const lista = document.getElementById("lista");
const status = document.getElementById("status");
const form = document.getElementById("form-prato");

// Busca os pratos na API e manda desenhar.
async function carregarPratos() {
  mostrarStatus("Carregando o cardapio...");
  lista.innerHTML = "";
  try {
    const resposta = await fetch(API);
    // O fetch NAO falha sozinho em 404 ou 500: precisamos checar.
    if (!resposta.ok) {
      throw new Error("status " + resposta.status);
    }
    const pratos = await resposta.json();
    renderizar(pratos);
  } catch (erro) {
    mostrarStatus("Nao foi possivel carregar o cardapio. Confira se o servidor esta no ar e tente de novo.");
  }
}

// Desenha a lista de pratos na tela.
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

// Cria um card de prato no DOM, elemento por elemento.
function criarCard(prato) {
  const card = document.createElement("article");
  card.className = "card" + (prato.disponivel ? "" : " card--indisponivel");

  const titulo = document.createElement("h3");
  // textContent insere como texto puro: o conteudo nunca vira HTML.
  // Por isso e seguro. Montar HTML com dados externos abriria espaco
  // para injecao (XSS), tema do Capitulo 07.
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

// Envia um novo prato para a API (POST) e recarrega a lista.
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

// Liga o formulario e dispara a primeira carga.
form.addEventListener("submit", adicionarPrato);
carregarPratos();
