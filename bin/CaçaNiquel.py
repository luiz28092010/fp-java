'''
Programa: Caça-Falencia e Lucro pro dono
Data: 2025.12.03
Estudante: Luiz Henrique Schactae Brandão
'''

#Ojetivo: Um simples jogo de aposta em Python onde o jogador começa com um 100 céditos e pode girar os rolos para tentar ganhar prêmios com base nas combinações de símbolos que aparecem.

# Local reservado para declaração de funções

import random # importa a biblioteca random para gerar números aleatórios
import time # importa a biblioteca time para adicionar pausas no jogo

sbls = ["♫", "♦", "☻", "★", "♣", "$"] # lista de símbolos dos rolos

def girar_rolo(): # função para girar um rolo
    return random.choice(sbls) # função para girar um rolo e retornar um símbolo aleatório

def exibir_rolos(r): # função para exibir os símbolos dos rolos
    print(f"| {r[0]} | {r[1]} | {r[2]} |") # função para exibir os símbolos dos rolos

def calcular_premio(r): # função para calcular o prêmio com base nos símbolos dos rolos
    
    if r[0] == r[1] == r[2]: # se a condição for verdadeira verifica se há 3 símbolos iguais
        return 50 # prêmio para 3 símbolos iguais
    elif r[0] == r[1] or r[1] == r[2] or r[0] == r[2]: # se a condição for verdadeira verifica se há 2 símbolos iguais
        return 10 # prêmio para 2 símbolos iguais
    else: # adiciona um senão 
        return 0 # sem prêmio para nenhum simbolo igual

Crédito = 100 # variavel que armazena saldo inicial do jogador

print(" Bem-vindo ao Caça-Falencia") # imprime uma mensagem de boas-vindas
print("Cada giro custa 5 créditos.\n") # imprime uma mensagem informando o custo de cada giro

while True: # laço de repetição inicial
    jogar = input("Pressione ENTER para girar (ou 'q' para sair): ") # solicita ao jogador que pressione ENTER para girar ou 'q' para sair
    if jogar.lower() == "q": # se o jogador digitar 'q', o jogo termina
        break # sai do laço de repetição
    
    if Crédito < 5: # verifica se o jogador tem créditos suficientes para girar
        print("Sem Saldo!") # informa que o jogador não tem créditos suficientes
        break # sai do laço de repetição
    
    Crédito -= 5 # deduz o custo do giro do saldo do jogador
    print("\nGirando...") # informa que os rolos estão girando
    time.sleep(1) # pausa por 1 segundo para simular o giro dos rolos

    rolos = [girar_rolo(), girar_rolo(), girar_rolo()] # gira os rolos
    exibir_rolos(rolos) # exibe os símbolos dos rolos

    premio = calcular_premio(rolos) # calcula o prêmio com base nos símbolos dos rolos
    Crédito += premio # adiciona o prêmio ao saldo do jogador

    print(f"Prêmio: {premio} créditos!") # exibe o prêmio ganho
    print(f"Saldo atual: {Crédito} créditos\n") # exibe o saldo atual do jogador

print("\nJogue Denovo vai que você ganha!!") # mensagem final de despedida
