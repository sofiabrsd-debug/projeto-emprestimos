# Sistema de Empréstimo de Equipamentos

API REST em Spring Boot que controla o empréstimo de equipamentos (notebooks, monitores, headsets) para pessoas colaboradoras.

API no Render: https://projeto2-emprestimos.onrender.com/equipamentos

## Como rodar

Pré-requisitos: Java 21 e Maven (ou só o IntelliJ, que já traz o Maven).

```bash
mvn spring-boot:run
```

Ou, no IntelliJ: abrir a pasta do projeto e rodar `EmprestimosApplication`.

A API sobe em `http://localhost:8080`. O console do H2 fica em `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:emprestimos`, usuário `sa`, sem senha).

Para rodar os testes: `mvn test`, ou botão direito em `src/test/java` → Run 'All Tests'.

## Rotas

### Equipamentos
| Método | Rota | O que faz | Status |
|---|---|---|---|
| GET | `/equipamentos` | Lista (filtros opcionais `?tipo=` e `?disponivel=`) | 200 |
| GET | `/equipamentos/{id}` | Busca um equipamento | 200 |
| POST | `/equipamentos` | Cadastra | 201 |
| PUT | `/equipamentos/{id}` | Atualiza nome e tipo | 200 |
| DELETE | `/equipamentos/{id}` | Remove | 204 |

### Colaboradores
| Método | Rota | O que faz | Status |
|---|---|---|---|
| POST | `/colaboradores` | Cadastra | 201 |
| GET | `/colaboradores` | Lista | 200 |
| GET | `/colaboradores/{id}` | Busca uma pessoa | 200 |
| GET | `/colaboradores/{id}/emprestimos` | Histórico de empréstimos da pessoa | 200 |

### Empréstimos
| Método | Rota | O que faz | Status |
|---|---|---|---|
| POST | `/emprestimos?equipamentoId=1&colaboradorId=1` | Empresta | 201 |
| GET | `/emprestimos` | Lista todos; com `?atrasados=true`, só os atrasados | 200 |
| GET | `/emprestimos/{id}` | Busca um empréstimo | 200 |
| PUT | `/emprestimos/{id}/devolucao` | Registra a devolução | 200 |

## Regras de negócio

- **R1** Não existem dois equipamentos com o mesmo patrimônio
- **R2** Todo equipamento novo nasce disponível
- **R3** Não existem duas pessoas com o mesmo e-mail
- **R4** Só se empresta equipamento disponível
- **R5** Ao emprestar, o equipamento fica indisponível e a devolução prevista é em 14 dias
- **R6** Um empréstimo já devolvido não pode ser devolvido de novo
- **R7** Ao devolver, a data de devolução é hoje e o equipamento volta a ficar disponível
- **R8** Atrasado = não devolvido e com a data prevista já passada (calculado na hora)
- **R9** Equipamento com histórico de empréstimo não pode ser removido
- **R10** Quem está com empréstimo atrasado não pode pegar outro

Quando uma regra é quebrada, a API responde 500 com a mensagem da regra.

## Bônus

Nenhum bônus feito.
