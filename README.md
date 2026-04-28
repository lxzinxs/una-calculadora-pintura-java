# 🎨 PaintMaster v1.0: Calculadora de Reforma

Este repositório contém o código-fonte da **CalculadoraPintura**, uma ferramenta de console desenvolvida em **Java** para auxiliar no planejamento de reformas, calculando com precisão a quantidade de tinta necessária para pintar um cômodo[cite: 12].

---

## 🔍 Visão Geral do Projeto

O objetivo deste exercício foi aplicar conceitos de geometria básica e lógica de programação para resolver um problema cotidiano: o desperdício de material em obras[cite: 12]. O sistema automatiza o cálculo de área e aplica margens de desconto para aberturas (portas e janelas) de forma padronizada[cite: 12].

---

## ⚙️ Regras de Negócio e Constantes

O programa utiliza valores fixos baseados em padrões de construção civil para garantir a consistência dos cálculos[cite: 12]:
*   **Altura da Parede**: Fixada em **2.7 metros**[cite: 12].
*   **Rendimento da Tinta**: Baseado em **10 m² por litro**[cite: 12].
*   **Desconto de Aberturas**: Aplicação automática de **10%** de desconto sobre a área bruta para compensar espaços de portas e janelas[cite: 12].

---

## 📊 Fluxo de Processamento

1.  **Entrada**: O usuário informa o comprimento de um dos lados do cômodo (assumindo-se um formato quadrado)[cite: 12].
2.  **Cálculo de Área Bruta**: Multiplicação do lado pela altura e, posteriormente, pelas 4 paredes[cite: 12].
3.  **Cálculo de Área Líquida**: Aplicação do desconto de 10%[cite: 12].
4.  **Resultado**: Conversão da área líquida em litros de tinta necessários utilizando o rendimento padrão[cite: 12].

---

## 🛠️ Tecnologias Utilizadas

*   **Linguagem**: Java[cite: 12].
*   **Interação**: Classe `Scanner` para entrada de dados via terminal[cite: 12].
*   **Formatação**: Uso de `printf` para exibição de valores numéricos com duas casas decimais, garantindo um resumo de orçamento profissional[cite: 12].

---

## 🚀 Como Executar

1.  Compile o arquivo:
    ```bash
    javac CalculadoraPintura.java
    ```
2.  Execute a aplicação:
    ```bash
    java CalculadoraPintura
    ```

---

**Desenvolvido por Lucas Nery Miranda**
*Estudante de Ciência da Computação - UNA*
