# Average Grade

Aplicativo Android que calcula a média de quatro bimestres e informa se o aluno foi aprovado, considerando a nota e a frequência.

## Funcionalidades

- Entrada das notas dos 4 bimestres (aceita decimais)
- Entrada do número de faltas
- Cálculo da média e da presença
- Resultado exibido na tela

## Regras de aprovação

O aluno é aprovado quando cumpre as **duas** condições:

| Critério | Mínimo para aprovar |
|---|---|
| Média das 4 notas | 7,0 |
| Presença | 75% |

O cálculo considera um total de **100 aulas**.

```
média    = (nota1 + nota2 + nota3 + nota4) / 4
presença = (total de aulas - faltas) * 100 / total de aulas
```

## Tecnologias

- Java
- XML (ConstraintLayout)
- Android Studio

## Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/andynnnfw/average-grade.git
   ```
2. Abra a pasta no Android Studio.
3. Aguarde a sincronização do Gradle.
4. Execute em um emulador ou em um celular Android.


## Autor

**Anderson Melo do Nascimento**

- GitHub: [@andynnnfw](https://github.com/andynnnfw)
- LinkedIn: [andynnnfw](https://linkedin.com/in/andynnnfw)
