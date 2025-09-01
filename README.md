# Desafio Itau API de Transação

Projeto para desafio do itau retirado no link: https://github.com/rafaellins-itau/desafio-itau-vaga-99-junior

---
# Transação API

Esta API foi desenvolvida como solução para um desafio técnico que consiste em criar um sistema de estatísticas de transações em tempo real. O sistema recebe transações financeiras e calcula estatísticas dos últimos 60 segundos de forma eficiente.
## Tecnologias Utilizadas
- **Java 21** - Linguagem de programação
- **Spring Boot 3.x** - Framework principal
- **Spring Web** - API REST
- **Bean Validation** - Validação de dados
- **Lombok** - Redução de boilerplate
- **Swagger/OpenAPI** - Documentação interativa
- **SLF4J** - Sistema de logging
- **Maven** - Gerenciador de dependências

## 🚀 Instalação

### Pré-requisitos
- Java 21+
- Maven 3.*+

### Passos

1. **Clone o repositório**
```bash
git clone https://github.com/fkbinho/desafio-itau-transacao.git
cd desafio-itau-transacao
```

2. **Compile o projeto**
```bash
mvn clean compile
```

3. **Execute a aplicação**
```bash
mvn spring-boot:run
```

4. **Acesse a aplicação**
```
http://localhost:8080
```

## 📖 Uso da API

### 1. 📥 Registrar Transação

```http
POST /transacao
Content-Type: application/json

{
  "valor": 123.45,
  "dataHora": "2024-01-15T10:30:00.000-03:00"
}
```

**Respostas:**
- `201 Created` - Transação aceita
- `400 Bad Request` - JSON inválido ou campos obrigatórios ausentes
- `422 Unprocessable Entity` - Transação no futuro ou valor inválido

### 2. 📊 Consultar Estatísticas

```http
GET /estatistica
```

**Resposta:**
```json
{
  "count": 10,
  "sum": 1234.56,
  "avg": 123.456,
  "min": 12.34,
  "max": 200.00
}
```

### 3. 🗑️ Limpar Transações

```http
DELETE /transacao
```

**Resposta:** `200 OK`

## 📚 Documentação

### Swagger UI
Acesse a documentação interativa em:
```
http://localhost:8080/swagger-ui.html
```

### OpenAPI Specification
```
http://localhost:8080/v3/api-docs
```

## 🏗️ Arquitetura

```
📁 src/main/java/com/fkleber/desafio_transacao/
├──    controller/          # Camada de apresentação (REST Controllers)
│   ├── TransacaoController.java
│   └── EstatisticasController.java
├──    service/            # Camada de negócio
│   ├── TransacaoService.java
│   ├── EstatisticasService.java
│   └── exceptions/
|       ├── GlobalExceptionHandler.java
│       └── UnprocessableEntityException.java
├──    repository/        # Camada de dados
│   └── TransacaoRepository.java
├──  dto/               # Data Transfer Objects
│   ├── TransacaoRequestDTO.java
│   └── EstatisticasResponseDTO.java
└── 🏢 entity/            # Modelos de domínio
    ├── TransacaoEntity.java
    └── EstatisticaEntity.java
```

###  Padrões Implementados
- **MVC Pattern** - Separação de responsabilidades
- **DTO Pattern** - Transferência de dados entre camadas
- **Repository Pattern** - Abstração da camada de dados
- **Global Exception Handler** - Tratamento centralizado de erros

## 📊 Status do Projeto

- ✅ **Core Functionality** - Completa
- ✅ **API Endpoints** - Implementados
- ✅ **Validações** - Implementadas
- ✅ **Exception Handling** - Implementado
- ✅ **Documentação** - Completa
- 🔄 **Testes** - Em andamento
- 🔄 **Docker** - Planejado

## 👨‍💻 Autor

**Francikleber Ronsi de Queiroz**

- LinkedIn: [Francikleber Queiroz](https://www.linkedin.com/in/fkbinho)
- GitHub: [fkbinho](https://github.com/fkbinho)

<div align="center">

⭐ **Se este projeto foi útil para você, deixe uma estrela!** ⭐

</div>