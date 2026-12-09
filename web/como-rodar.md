# Como rodar a tela do Capítulo 05

A tela consome a API do Capítulo 04. Os dois precisam estar no ar ao mesmo tempo.

## 1. Suba a API (Capítulo 04)

Na pasta `base/`, com o banco já criado:

```bash
java -cp ".:mysql-connector-j-9.0.0.jar" ServidorDaHorta
```

Deixe esse terminal aberto. A API fica em `http://localhost:8080/pratos`.

## 2. Abra a tela

Abra o arquivo `index.html` no navegador. Ele carrega o `estilo.css` e o `app.js`, que busca os pratos na API e os desenha.

## 3. O que você deve ver

- O cardápio com um card por prato, vindo do banco pela API.
- O formulário "Adicionar um prato": ao enviar, ele faz um POST na API e a lista se atualiza sozinha.
- Se a API estiver desligada, a tela mostra uma mensagem de erro, em vez de uma página em branco.
