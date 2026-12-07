# Laboratório de memória

## 1. Passagem por valor

```text
Antes da remarcação: Agendamento{transportadora='Transportadora X', doca=5, horario=2026-12-07T10:00}
Dentro de remarcar: Agendamento{transportadora='Transportadora X', doca=5, horario=2026-12-07T11:00}
Depois da remarcação: Agendamento{transportadora='Transportadora X', doca=5, horario=2026-12-07T11:00}
Antes da troca: Agendamento{transportadora='Transportadora X', doca=5, horario=2026-12-07T11:00}
Dentro de trocar: Agendamento{transportadora='Transportadora Y', doca=2, horario=2026-12-07T14:00}
Depois da troca: Agendamento{transportadora='Transportadora X', doca=5, horario=2026-12-07T11:00}
Antes do incremento: 1
Dentro de incrementar: 2
Depois do incremento: 1
```

Cada chamada recebe uma cópia do argumento no seu frame. `remarcar` usa a referência copiada para alterar o mesmo objeto no heap, e o `main` vê o novo horário.
`trocar` substitui só a referência local. `incrementar` altera só a cópia local do `int`.

## 2. StackOverflowError

```powershell
java -Xss256k -cp target/classes lab.memoria.StackOverflowLab
java -Xss4m -cp target/classes lab.memoria.StackOverflowLab
```

No IntelliJ, configure `-Xss256k` em **Run Configuration → VM options**, faça três execuções e repita com `-Xss4m`.

`-Xss` define o tamanho da pilha de cada thread. O método `posicaoNaFila(int n)` segue sem condição de parada, passa `n + 1` a cada chamada e registra a profundidade em um campo estático. Quando a pilha se esgota, os frames recursivos são desempilhados até o `catch (StackOverflowError erro)` no `main`, onde há espaço para imprimir. Como `StackOverflowError` deriva de `Error`, um `catch (Exception e)` não o captura.

Resultados de três processos por configuração no Windows com Eclipse Temurin 25.0.5 e HotSpot.

| Tamanho da pilha | Execução 1 | Execução 2 | Execução 3 |
| --- | ---: | ---: | ---: |
| `-Xss256k` | 3.383 | 2.934 | 2.675 |
| `-Xss4m` | 101.704 | 209.839 | 101.750 |

A pilha maior permitiu atingir profundidades maiores em todas as execuções. A profundidade também variou com a mesma flag. O momento em que o JIT compila o método pode contribuir para essa variação, pois frames interpretados e compilados podem ocupar espaços diferentes.

## 3. OutOfMemoryError

```powershell
java -Xmx16m -cp target/classes lab.memoria.OutOfMemoryLab
java -Xmx16m -cp target/classes lab.memoria.OutOfMemoryLab compartilhado
java -Xmx16m -cp target/classes lab.memoria.OutOfMemoryLab componentes
java -Xmx32m -cp target/classes lab.memoria.OutOfMemoryLab
java -Xmx32m -cp target/classes lab.memoria.OutOfMemoryLab compartilhado
java -Xmx32m -cp target/classes lab.memoria.OutOfMemoryLab componentes
```

No IntelliJ, coloque `-Xmx16m` em **VM options**. Rode primeiro com **Program arguments** vazio, depois com `compartilhado` e por fim com `componentes`.

`-Xmx` define o tamanho máximo do heap. Enquanto a lista cresce, ela mantém os agendamentos alcançáveis e o coletor de lixo não pode recuperá-los. O contador fica fora do `try` e só avança depois que a adição é concluída. No `catch`, a referência à lista é solta antes da impressão, permitindo que o coletor recupere a memória ocupada pela lista e pelos agendamentos.

Resultados de um processo por combinação no mesmo ambiente.

| Limite do heap | Sem argumento | `compartilhado` | `componentes` |
| --- | ---: | ---: | ---: |
| `-Xmx16m` | 261.310 | 479.363 | 199.666 |
| `-Xmx32m` | 540.217 | 1.099.639 | 402.298 |

Sem argumento, cada agendamento recebe um novo `LocalDateTime` que referencia o mesmo `LocalDate` e o mesmo `LocalTime`. O modo `compartilhado` reaproveita também o próprio `LocalDateTime`, então essa comparação isola a alocação do invólucro. A contagem mede a capacidade do heap para o conjunto de objetos, incluindo os agendamentos e o array interno da lista.

O modo `componentes` chama `LocalDateTime.of(2026, 12, 7, 10, 0)` no loop. No Temurin 25.0.5, essa chamada cria um `LocalDate` e um `LocalDateTime` por iteração. O bytecode de `LocalTime.of(int, int)`, inspecionado com `javap -c java.time.LocalTime`, mostra que, com minuto zero, o método devolve a instância da hora armazenada no cache.

Nos três modos, todos os agendamentos apontam para a mesma String do pool, pois o nome da transportadora é o literal `"Transportadora X"`.

## 4. String Pool

Previsões antes de rodar

| Comparação | Previsão |
| --- | --- |
| Literal `==` outro literal com o mesmo texto | `true` |
| Literal `==` objeto criado com `new String(...)` | `false` |
| Literal `.equals(...)` objeto criado com `new String(...)` | `true` |
| Literal `==` resultado de `.intern()` na nova String | `true` |

Saída de `java -cp target/classes lab.memoria.StringPoolLab`

```text
literal == outro literal: true
literal == nova String: false
literal.equals(nova String): true
literal == nova String.intern(): true
```

As variáveis locais do `main` guardam referências no seu frame. `==` compara se elas apontam ao mesmo objeto no heap, e `equals` compara o conteúdo.
Os literais iguais compartilham a referência do pool. `new String(...)` cria outro objeto, e `.intern()` devolve a referência canônica já usada pelo literal.
