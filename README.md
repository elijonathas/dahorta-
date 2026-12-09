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
