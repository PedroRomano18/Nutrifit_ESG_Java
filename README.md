# 🌱 NutriFit ESG — Testes Automatizados (BDD)



## 📋 Requisitos

| Ferramenta | Versão mínima |
|------------|--------------|
| Java (JDK) | 21           |
| Maven      | 3.9+         |
| Docker     | 24+          |

---

## 🗂️ Estrutura do Projeto

```
untitled/
├── src/
│   └── test/
│       ├── java/
│       │   ├── model/
│       │   │   └── EntregaModel.java       # POJO da entrega (Lombok + Gson)
│       │   ├── services/
│       │   │   └── CadastroEntregasService.java  # Chamadas Rest Assured
│       │   ├── steps/
│       │   │   └── CadastroEntregasSteps.java    # Definições dos passos Gherkin
│       │   └── runner/
│       │       └── RunnerTest.java         # Entrada JUnit + Cucumber
│       └── resources/
│           ├── features/
│           │   └── CadastroEntregas.feature  # Cenários BDD em Gherkin (PT)
│           └── schemas/
│               ├── entrega-schema.json       # JSON Schema (objeto único)
│               └── entrega-lista-schema.json # JSON Schema (lista)
├── .github/workflows/
│   └── testes-automatizados.yml  # Pipeline CI/CD (GitHub Actions)
├── Dockerfile
└── pom.xml
```

---




| # | Cenário | Tipo |
|---|---------|------|
| 1 | Cadastro bem-sucedido de entrega sustentável | ✅ Caminho Feliz |
| 2 | Listagem de todas as entregas cadastradas | ✅ Caminho Feliz |
| 3 | Tentativa de cadastro com dados obrigatórios ausentes | ❌ Caminho Negativo |
| 4 | Exclusão de entrega com ID inexistente | ❌ Caminho Negativo |
| 5 | Atualização de entrega com sucesso | ✅ Caminho Feliz |

Cada cenário valida:
- **Status code** da resposta HTTP
- **Corpo JSON** da resposta (campos e valores)
- **Contrato da API** via JSON Schema

---

## 🚀 Como Executar Localmente

### 1. Certifique-se de que a API NutriFit está rodando

A API deve estar acessível em `http://localhost:8080`.

### 2. Execute os testes com Maven

```bash
mvn test
```

Os relatórios serão gerados em:

```
target/cucumber-reports/cucumber.html   ← Relatório visual (HTML)
target/cucumber-reports/cucumber.json   ← Relatório JSON (para CI)
```

---

## 🐳 Executar com Docker

```bash
# Build da imagem
docker build -t nutrifit-esg-testes .

# Executar os testes passando a URL da API como variável de ambiente
# Dica: adicione --add-host para garantir que o container consiga achar a sua máquina
docker run --rm --add-host=host.docker.internal:host-gateway -e API_URL=http://host.docker.internal:8080 nutrifit-esg-testes
```

---

## ⚙️ Pipeline CI/CD (GitHub Actions)

O arquivo `.github/workflows/testes-automatizados.yml` executa automaticamente os testes a cada push ou pull request para `main` ou `develop`.

Os relatórios HTML e JSON são publicados como **artefatos de build** e ficam disponíveis por 30 dias na aba **Actions** do GitHub.

---

## 📦 Dependências Principais

| Dependência | Versão | Finalidade |
|------------|--------|-----------|
| `cucumber-java` | 7.18.1 | BDD com Gherkin em Java |
| `cucumber-junit` | 7.18.1 | Integração com JUnit 4 |
| `junit` | 4.13.2 | Runner de testes |
| `rest-assured` | 5.5.0 | Testes de API REST |
| `json-schema-validator` | 5.5.0 | Testes de contrato JSON Schema |
| `lombok` | 1.18.34 | Redução de boilerplate no modelo |
| `gson` | 2.11.0 | Serialização JSON |

---

## 🌍 Conexão com ESG

| Pilar | Como é aplicado neste projeto |
|-------|-------------------------------|
| **E — Ambiental** | Testes de rastreabilidade de entregas sustentáveis; validação de status (`EM_SEPARACAO`, `EM_TRANSITO`, `ENTREGUE`) |
| **S — Social** | Cenários que garantem inclusão (campos obrigatórios, dados consistentes para todos os perfis de entregadores) |
| **G — Governança** | JSON Schema garante conformidade regulatória do contrato da API; pipeline CI/CD assegura qualidade contínua |
