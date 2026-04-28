import java.util.Scanner;

public class CalculadoraPintura {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        final double ALTURA_PAREDE = 2.7;
        final double RENDIMENTO_LITRO = 10.0;
        final double DESCONTO_ABERTURAS = 0.10;

        System.out.println(("--- PaintMaster v1.0: Calculadora de Reforma ---"));

        System.out.print("Digite o comprimento de um dos lados do quatro: ");
        double lado = teclado.nextDouble();

        double areaUmaParede = lado * ALTURA_PAREDE;
        double areaTotalParedes = areaUmaParede * 4;

        double areaLiquida = areaTotalParedes * (1 - DESCONTO_ABERTURAS);

        double litrosNecessarios = areaLiquida / RENDIMENTO_LITRO;

        System.out.println("\n--- Resumo do Orçamento ---");
        System.out.printf("Area bruta das paredes: %.2f m\n", areaTotalParedes);
        System.out.printf("Area a ser pintada (com desconto): %.2f m\n ", areaLiquida);
        System.out.printf("Total de tinta necessaria: %.2f Litros\n", litrosNecessarios);
        System.out.println("-------------------------------");

    teclado.close();   
    }
}
