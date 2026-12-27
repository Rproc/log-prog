# Lógica de Programação (Python)

Repositório com exercícios, exemplos de aula, revisões e anotações da unidade curricular de **Lógica de Programação** em **Python** (com breves comparações de sintaxe em JavaScript e Java).

## Tópicos abordados

| Módulo | Arquivos principais | Conteúdo |
|---|---|---|
| Fundamentos e boas práticas | `primeiro.py`, `boas_praticas.md`, `desconto.py`, `impaPa.py`, `menor.py` | Variáveis, tipos, operadores e convenções de código |
| Estruturas condicionais | `ex1-IF.py`, `ex2-maior-IF.py`, `ex3-jokenpo*-IF.py` | `if`/`elif`/`else`, validação de entradas e jogo Pedra-Papel-Tesoura |
| Laços de repetição | `loop.py`, `06.Ex1.py`–`08.Ex4.py` | `for`, `while`, contadores e acumuladores |
| Funções e recursão | `09.func.py`–`09.Ex6.py`, `utils.py`, `18.recursao.py` | Modularização, retorno de valores, Fibonacci e recursividade |
| Listas, matrizes e desafios | `10.lista.py`–`17.quadrado_com_loop.py`, `19.Ex1.py`–`20.Ex8.py`, `matriz_para_array.py` | Listas, matrizes, jogo da adivinhação, validação de senha e quadrado mágico |
| Coleções em Python | `27.lista.py`, `27.tupla.py`, `27.set.py`, `28.dict.py`, `28.Ex5.py`–`28.Ex6.py` | Listas, tuplas, conjuntos (`set`) e dicionários (`dict`) |
| Algoritmos de ordenação | `29.bubble_sort.py`, `29.insertion_sort.py`, `30.quicksort.py`, `acb.py`, `30.rodadas_quicksort.md` | Bubble Sort, Insertion Sort e Quicksort (com rastreamento passo a passo) |
| Manipulação de arquivos | `31.arquivo_txt.py`–`33.Ex4-arquivo.py`, `*.csv`, `*.txt`, `*.log` | Leitura e escrita de arquivos TXT, CSV e logs |
| Programação Orientada a Objetos | `36.conta.py`, `37.conta.py`, `38.Conta_nova.py`, `banco.py`, `41.Exercicio_OO_1.py`–`42.ExercicioOO_3.py` | Classes, atributos, encapsulamento, getters/setters e modelagem de conta bancária |
| Revisões e questões | `39.revisao1.py`–`40.revisao4.py`, `q1.py`–`q5.py` | Exercícios integradores de revisão da disciplina |
| Comparativos em outras linguagens | `primeiro.js`, `a.js`, `a.html`, `teste.js`, `Conta.java` | Demonstrações rápidas de tipagem, arrays e classes em JS e Java |

## Como executar

Requer **Python 3** (sem dependências externas):

```bash
python <nome_do_arquivo>.py
```

Execute sempre a partir da raiz do repositório para que os imports locais (`utils.py`, `banco.py`, `acb.py`) e os arquivos de entrada (`.csv`, `.txt`, `.log`) sejam encontrados corretamente.