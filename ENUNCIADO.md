# Exercício de treino — PES Depuração

Neste repositório há um ramo `fc12345` (finge que é o teu número de aluno).
Nesse ramo está um pequeno programa Java que simula uma bola e tem **um** erro.

O teu trabalho:

1. Escrever um teste JUnit que reproduza o erro (tem de **falhar** antes da correção).
2. Encontrar o erro com o depurador e corrigi-lo (alteração mínima).
3. Fazer commit e *push* do teu ramo para o teu *fork*.
4. Abrir um *Pull Request* para o repositório original, com base no teu ramo.

Requisitos: JDK 17+, Maven 3.8+, git. Não faças *push* para o `main`
nem para outros ramos.

Lê com atenção o README do ramo `fc12345`: tem o relatório de erro e a especificação.

## Como treinar o fork e o PR

1. Cria um repositório vazio no GitHub/GitLab (ex.: `pes-bola-original`) e envia
   os dois ramos: `git remote add origin <url>` e depois `git push origin --all`.
2. Faz *fork* desse repositório **desmarcando "Copy the main branch only"**,
   para copiar também o `fc12345`.
3. Clona o *fork*, muda para o ramo com `git switch fc12345` e resolve o exercício.
4. `git push origin fc12345` e abre o PR do teu *fork* (`fc12345`) para o
   original (`fc12345`).

## Dicas para o depurador

- Mete um *breakpoint* no início de `step()` e corre o teu teste em modo *debug*.
- Antes de cada `if`, calcula à mão o que esperas que `y` fique e compara
  com o valor real na vista de variáveis.
- Compara o código das quatro paredes: o relatório diz que só uma delas falha.
