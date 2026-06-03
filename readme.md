# Simulador de Carro

Projeto de estudo em Java que simula o comportamento de um carro com controle de liga/desliga, marchas, aceleração, desaceleração, velocidade e curvas.

## Visão Geral

O projeto contém duas classes principais:

- `Carro.java`: lógica do carro e regras de funcionamento.
- `Main.java`: interface de console para o usuário interagir com o simulador.

## Funcionalidades

- Ligar e desligar o carro.
- Acelerar e desacelerar em incrementos de 1 km/h.
- Trocar marchas entre 0 e 6.
- Consultar a velocidade atual.
- Virar para a esquerda ou direita.

## Regras implementadas

- Ao iniciar, o carro começa desligado, em ponto morto (`marcha 0`) e com velocidade `0 km/h`.
- O carro desligado não pode realizar funções de aceleração, troca de marchas ou curvas.
- Acelerar aumenta a velocidade em `1 km/h` até o limite da marcha atual.
- Desacelerar reduz a velocidade em `1 km/h`.
- É necessário estar em marcha diferente de `0` para acelerar.
- O carro só pode desligar quando estiver em ponto morto e velocidade `0 km/h`.
- A direção só é registrada quando o carro está ligado.

## Limites de velocidade por marcha

- Marcha 0: não pode acelerar.
- 1ª marcha: 0 a 20 km/h.
- 2ª marcha: 21 a 40 km/h.
- 3ª marcha: 41 a 60 km/h.
- 4ª marcha: 61 a 80 km/h.
- 5ª marcha: 81 a 100 km/h.
- 6ª marcha: 101 a 120 km/h.

## Como executar

1. Navegue até a pasta do projeto:

```bash
cd /home/jadson/Documents/Java_Projects/carro
```

2. Compile os arquivos Java:

```bash
javac src/Carro.java src/Main.java
```

3. Execute o simulador:

```bash
java -cp src Main
```

## Uso

O programa exibe um menu interativo com as opções:

1. Ligar/Desligar o carro
2. Consultar velocidade
3. Trocar marcha
4. Acelerar
5. Desacelerar
6. Virar
7. Sair

Basta digitar o número da opção desejada e seguir as instruções na tela.

## Observações

Este projeto é um estudo para praticar lógica de programação orientada a objetos e condições de controle em Java.
