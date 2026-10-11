# Projeto: TaskManager – Gerenciador de Tarefas (Versão Console) 📋📌

### Objetivo do Projeto: 
O objetivo deste projeto é desenvolver, passo a passo, um Sistema de Gerenciamento de Tarefas simples em Java, rodando no console (linha de comando). \
O sistema foi criado com Java puro, aplicando os conceitos fundamentais de Programação Orientada a Objetos (POO). \
Este projeto servirá como uma base sólida para evoluções futuras, como uma interface gráfica com JavaFX e, posteriormente, uma API web com Spring Boot.

### Descrição Geral: 
O sistema TaskManager permitirá ao usuário realizar operações básicas de controle de tarefas. Nesta versão inicial, ele poderá:
* Criar novas tarefas;
* Listar todas as tarefas;
* Marcar tarefas como concluídas;
* Remover tarefas existentes;

A interação será feita via terminal (console) e todas as informações estarão em memória.

### Fundamentos Utilizados:
* Scanner para entrada de dados;
* System.out.println para saída no console;
* Estruturas de decisão: if, else, switch;
* Laços de repetição: for, while, do-while;
* Manipulação de listas com ArrayList<Tarefa>;
* Manipulação básica de String (formatação, comparação, divisão com split, etc.);
* Classes e Objetos: criação da classe Tarefa com os atributos: \
  \- String titulo; \
  \- String descricao; \
  \- boolean concluida;

### Lógica do Sistema: 
* A classe TaskManager, encapsula a lógica e armazena as tarefas em um ArrayList<Tarefa>.
* Métodos principais do TaskManager: \
\- adicionarTarefa(); \
\- listarTarefa(); \
\- concluirTarefa(); \
\- removerTarefa();

### Conceitos de POO Aplicados: 
* Encapsulamento com private e uso de getters/setters;
* Herança: exemplo com uma classe TarefaPrioritaria que herda de Tarefa;
* Polimorfismo: tratamento genérico de tarefas e subtarefas;
* Tratamento básico de exceções com try/catch para entradas inválidas.

### Organização do Projeto em Pacotes:
```
├── app/           ⮕ classe principal com o menu interativo
├── controller/    ⮕ TaskManager (lógica de gerenciamento)
├── exceptions/    ⮕ customização de exceções
├── model/         ⮕ classes Tarefa, TarefaPrioritaria
```
Na etapa final, uma interface de texto (console) com um menu básico que permite a interação do usuário com o sistema: \
```
===== GERENCIADOR DE TAREFAS =====
1. Criar nova tarefa
2. Listar tarefas
3. Marcar tarefa como concluída
4. Remover tarefa
5. Sair
Escolha uma opção:
```
O menu funciona em loop, após executar uma ação, o menu aparece novamente até que o usuário selecione "Sair".
