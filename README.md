# DaHorta: Comanda Digital — Versão Final (Caps. 05 e 20–38)

Repositório consolidado contendo:
- **Front-end do Capítulo 05 (`frontend-cap05/`)**: interface web (`index.html`, `estilo.css`, `app.js`) com busca de itens, montagem de comanda e fallback automático para modo local caso a API em `:8080` não esteja rodando.
- **Padrões Comportamentais e Estruturais (`src/main/java/com/dahorta/cap20_*` até `cap31_*`)**: implementações completas e executáveis.
- **Arquitetura, DDD e Persistência (`docs/nota-arquitetura-cap32.md` e `src/main/java/com/dahorta/cap33_*` até `cap38_*`)**: DDD tático, DDD estratégico com camada anticorrupção (`ACL`), arquitetura em camadas + MVC, monólito modular, arquitetura hexagonal (portas e adaptadores) e persistência via mapeador + adaptador simulado / JDBC.

## Como compilar e executar tudo

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")
java -cp out com.dahorta.MainDemo
```

### Resumo das alterações
- **Front-end (Cap. 05):** interface web de vitrine e montagem de comanda (`frontend-cap05`), servida localmente via HTTP (`python -m http.server 5173`).
- **Padrões, arquitetura e persistência (Caps. 20–38):** evolução da base em Java (`src/main/java/com/dahorta`, `base/`, `docs/`, `web/`) e execução validada via `MainDemo`.
- **Ambiente e execução rápida:** adição de `.gitignore` (evitando versionar `out/` e novos `*.class`), script `run.ps1` para compilação/execução (`.\run.ps1` e `.\run.ps1 -Front`) e marcação da tag `v1.0.0`.