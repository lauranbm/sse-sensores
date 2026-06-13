# Projeto – Server-Sent Events (SSE)

## Aluna

* **Nome:** Laura Neves Bittencourt Moreira
* **RA:** 2025.1.0120.0139-9

---

## Repositório

O código-fonte completo deste projeto está disponível em:

https://github.com/lauranbm/sse-sensores


# Descrição do Projeto

Este projeto foi desenvolvido como atividade prática da disciplina de **Mensageria e Streams em Aplicações** com o objetivo de demonstrar o funcionamento do protocolo **Server-Sent Events (SSE)**.
A aplicação simula leituras de temperatura de três sensores fictícios: **Sala**, **Server** e **Externo**. Essas leituras são geradas automaticamente pelo servidor a cada dois segundos e enviadas em tempo real para uma página HTML, onde são exibidas ao usuário sem a necessidade de atualizar o navegador.
Com isso, foi possível compreender na prática como o SSE permite uma comunicação contínua e unidirecional, na qual o servidor envia informações para o cliente sempre que novos dados estão disponíveis.

---

# Tecnologias Utilizadas

Para o desenvolvimento da aplicação foram utilizadas as seguintes tecnologias:

* Java 21;
* Spring Boot 4.0.7;
* Maven;
* HTML;
* CSS;
* JavaScript puro;
* API EventSource para consumo dos eventos SSE.

---

# Funcionamento da Aplicação

Ao iniciar o projeto, o Spring Boot disponibiliza um endpoint responsável pela transmissão dos eventos SSE.
Um simulador executado periodicamente gera temperaturas aleatórias para os três sensores definidos na atividade. Cada leitura contém o nome do sensor, o valor da temperatura e o instante em que a informação foi produzida.
Esses dados são enviados pelo servidor para todos os clientes conectados. No navegador, uma página HTML estabelece a conexão utilizando a API `EventSource` e atualiza automaticamente os valores apresentados nos cards, sem que o usuário precise recarregar a página.
Além disso, a interface informa o estado atual da conexão, indicando se ela está conectada ou tentando se reconectar.

---

# Como Executar o Projeto

## 1. Clonar o repositório

Após obter o link do repositório no GitHub, execute o comando abaixo:

```bash
git clone <https://github.com/lauranbm/sse-sensores.git>
```

## 2. Acessar a pasta do projeto

```bash
cd sse-sensores
```

## 3. Executar a aplicação

No terminal, execute um dos comandos abaixo:

```bash
.\mvnw.cmd spring-boot:run
```

## 4. Acessar a aplicação

Após a inicialização do Spring Boot, abra o navegador e acesse:

```text
http://localhost:8080
```

A página exibirá os três sensores e suas respectivas temperaturas, atualizadas automaticamente em tempo real.

---

# Endpoint Disponível

A aplicação possui o seguinte endpoint:

## GET /sensores/stream

Este endpoint é responsável por estabelecer a conexão SSE entre o navegador e o servidor.
Por meio dele, os eventos são enviados continuamente para o cliente utilizando o tipo de conteúdo `text/event-stream`.

Exemplo de evento transmitido:

```text
id: 1749841234567
event: temperatura
data: {"sensor":"sala","valor":23.54,"timestamp":1749841234567}
```

Cada evento representa uma nova leitura realizada pelos sensores simulados.

---

# Evidências de Funcionamento

Para comprovar o funcionamento da aplicação, foram registradas capturas de tela demonstrando:

* O endpoint SSE transmitindo os eventos corretamente;
* A interface HTML contendo os três sensores;
* A atualização automática dos valores sem recarregamento da página;
* A inspeção da conexão SSE ativa no navegador.

---

# Considerações Finais

A realização desta atividade permitiu compreender, na prática, como funciona o protocolo Server-Sent Events e quais são suas vantagens em cenários de comunicação em tempo real com fluxo unidirecional.

Também foi possível aplicar conceitos de processamento assíncrono com Spring Boot, agendamento de tarefas e integração entre back-end e front-end utilizando recursos nativos da plataforma web.