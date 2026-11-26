# PES - Depuração (exercício de treino)

Ramo: `fc12345`

## Especificação

A classe `Ball` simula uma bola de raio `r` dentro de uma caixa que vai de
`(0, 0)` a `(width, height)`. O eixo `y` cresce para baixo, por isso a parede
de baixo está em `y = height`.

Em cada chamada a `step()`:

1. O centro da bola avança `(vx, vy)`.
2. Se a bola tiver ultrapassado uma parede, ressalta: a componente da
   velocidade perpendicular a essa parede troca de sinal e a posição é
   **refletida** em relação à posição-limite do centro. Por exemplo, para a
   parede da esquerda a posição-limite é `x = r`; se depois do movimento
   `x = r - d`, então a nova posição é `x = r + d`.
3. **Invariante:** depois de cada `step()`, a bola está sempre inteiramente
   dentro da caixa, isto é, `r <= x <= width - r` e `r <= y <= height - r`.

O construtor lança `IllegalArgumentException` se a bola não começar
inteiramente dentro da caixa.

## Relatório de erro

> **Título:** A bola atravessa o chão
>
> Ao correr `mvn compile exec:java`, de vez em quando a bola aparece com parte
> do corpo abaixo do fundo da caixa, logo a seguir a bater no chão. Nas
> paredes laterais e no teto isto nunca acontece.
>
> Esperado: a bola nunca sai da caixa.
> Observado: em alguns passos `y + r > height`.

## Como correr

```
mvn test               # corre os testes
mvn compile exec:java  # corre a simulação
```
