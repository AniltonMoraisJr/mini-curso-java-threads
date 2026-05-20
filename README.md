# Mini-Curso: Threads e Concorrência em Java

![Java](https://img.shields.io/badge/Java-25-blue?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-brightgreen?logo=springboot)
![Maven](https://img.shields.io/badge/Maven-3.8%2B-orange?logo=apachemaven)

Aplicações modernas precisam lidar com múltiplas tarefas ao mesmo tempo: processar milhares de requisições, consumir APIs externas, ler arquivos grandes, executar operações em paralelo. Sem entender concorrência, seu código será lento, frágil e difícil de escalar.

Este mini-curso percorre a evolução do modelo de threads em Java — do jeito errado de criar threads ao jeito certo, passando pelos recursos mais modernos da plataforma.

---

## O que você vai aprender

Os tópicos são apresentados em progressão: cada conceito prepara o terreno para o próximo.

### 1. Threads Manuais — e por que evitá-las

Entenda como uma `Thread` funciona internamente, quais problemas surgem ao criá-las manualmente (vazamento de recursos, falta de controle, dificuldade de monitoramento) e por que a recomendação é nunca fazer isso em produção.

### 2. Thread Pools com `ExecutorService`

Aprenda a gerenciar threads com pools reutilizáveis. O curso cobre os quatro tipos principais:

| Pool | Quando usar |
|---|---|
| `FixedThreadPool` | Tarefas intensivas de CPU (número fixo de workers) |
| `CachedThreadPool` | Tarefas curtas e muitas requisições simultâneas |
| `SingleThreadExecutor` | Garantia de execução sequencial |
| `CustomThreadPoolExecutor` | Controle fino: tamanho do pool, fila, política de rejeição |

### 3. Tarefas Agendadas com `ScheduledExecutorService`

Execute tarefas no futuro ou de forma periódica. Entenda a diferença entre:
- `scheduleAtFixedRate` — dispara em intervalos fixos, independente do tempo de execução
- `scheduleWithFixedDelay` — aguarda a tarefa terminar antes de contar o próximo intervalo

### 4. Virtual Threads (Java 21+)

O maior avanço do modelo de concorrência Java em décadas. Veja na prática como Virtual Threads permitem executar **200.000 tarefas simultâneas** com consumo mínimo de memória — ideal para workloads I/O-bound como chamadas a banco de dados e APIs externas.

### 5. Programação Assíncrona com `CompletableFuture`

Escreva código assíncrono de forma legível e funcional. O curso cobre dois padrões fundamentais:

- **`thenCompose`** — encadeamento de operações dependentes (buscar usuário → buscar perfil)
- **`thenCombine`** — combinação de operações independentes em paralelo (histórico de pedidos + preferências de envio)

### 6. Leitura de Arquivos: I/O vs NIO vs NIO.2

Benchmark prático comparando três estratégias de leitura de arquivos com 1.000.000 de linhas:

| Estratégia | API | Característica |
|---|---|---|
| I/O Tradicional | `BufferedReader` | Simples, bloqueante |
| NIO | `FileChannel` + `ByteBuffer` | Eficiente com buffers de memória |
| NIO.2 | `Files.lines()` + Streams | Moderno, funcional, conciso |

Cada estratégia processa um CSV de transações financeiras e retorna métricas de performance (tempo de execução, throughput, contagem de fraudes).

---

## Pré-requisitos

- Java 21 ou superior (o projeto usa Java 25)
- Maven 3.8+
- IDE de sua preferência (IntelliJ IDEA recomendada)

---

## Como executar

```bash
# 1. Clone o repositório
git clone https://github.com/AniltonFMoraisJr/mini-curso-java-threads.git
cd mini-curso-java-threads
```

**2. Baixe o dataset de transações financeiras**

Os exemplos de leitura de arquivo utilizam um dataset real de detecção de fraudes. Faça o download em:

> [https://www.kaggle.com/datasets/ealaxi/paysim1](https://www.kaggle.com/datasets/ealaxi/paysim1)

Após baixar, salve o arquivo como `transactions.csv` em:

```
src/main/resources/transactions.csv
```

```bash
# 3. Execute a aplicação
./mvnw spring-boot:run
```

A aplicação sobe na porta `8080`. Acesse a documentação interativa dos endpoints em:

```
http://localhost:8080/swagger-ui.html
```

---

## Explorando os exemplos

Use o Swagger UI (ou qualquer cliente REST como Postman ou `curl`) para acionar cada exemplo:

### Threads

| Método | Endpoint | Exemplo |
|---|---|---|
| `POST` | `/threads/manual` | Thread criada manualmente |
| `POST` | `/threads/fixed` | Fixed Thread Pool (CPU-bound) |
| `POST` | `/threads/schedule` | Tarefas agendadas |
| `POST` | `/threads/virtual` | 200.000 Virtual Threads |

### CompletableFuture

| Método | Endpoint | Exemplo |
|---|---|---|
| `POST` | `/completable-future/example1` | Encadeamento com `thenCompose` |
| `POST` | `/completable-future/example2` | Combinação com `thenCombine` |

### Leitura de Arquivo

| Método | Endpoint | Estratégia |
|---|---|---|
| `POST` | `/transactions/io` | I/O Tradicional |
| `POST` | `/transactions/nio` | NIO com FileChannel |
| `POST` | `/transactions/nio2` | NIO.2 com Streams |

---

## Estrutura do projeto

```
src/main/java/br/com/aniltonjunior/minicursojavathreads/
├── threads/              # Exemplos de Thread Pools e Virtual Threads
├── completableFuture/    # Exemplos de programação assíncrona
├── service/              # Estratégias de leitura de arquivo (I/O, NIO, NIO.2)
├── controller/           # Endpoints REST que expõem os exemplos
└── model/                # DTOs e Records (Transaction, BenchmarkResultDTO)
```
