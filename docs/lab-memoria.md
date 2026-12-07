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
