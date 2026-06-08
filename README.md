# Abstract Factory - Botões e Formulários

Implementação do padrão de projeto Abstract Factory em Java para criação de componentes gráficos compatíveis com diferentes sistemas operacionais.

## Objetivo

Permitir que a aplicação crie famílias de objetos relacionados sem depender de classes concretas.

Neste exemplo são criados:

* Botões
* Formulários

para diferentes sistemas operacionais:

* Windows
* MacOS

## Estrutura do Projeto

### Abstract Factory

* GUIAbstractFactory

### Concrete Factories

* WindowsFactory
* MacOSFactory

### Produtos Abstratos

* Button
* Form

### Produtos Concretos

#### Windows

* WindowsButton
* WindowsOSForm

#### MacOS

* MacOSButton
* MacOSForm

### Cliente

* Cliente

### Aplicação

* Aplicacao

## Funcionamento

A aplicação identifica automaticamente o sistema operacional através de:

System.getProperty("os.name")

e seleciona a fábrica adequada.

## Exemplo de Saída

Windows:

Renderizando um botao no estilo Windows.
Renderizando um formulario no estilo Windows.

MacOS:

Renderizando um botao no estilo Mac.
Renderizando um formulario no estilo Mac.

## Conceitos Demonstrados

* Abstract Factory Pattern
* Inversão de Dependência
* Polimorfismo
* Programação Orientada a Objetos
* Famílias de Objetos Relacionados
