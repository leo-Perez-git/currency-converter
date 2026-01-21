package application;

import java.util.Locale;
import java.util.Scanner;
import util.CurrencyConverter;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double cotacao;
        double quantidadeAcomprar;


        System.out.print("What is the dollar price? ");
        cotacao = sc.nextDouble();
        System.out.print("How many dollars will be bought? ");
        quantidadeAcomprar = sc.nextDouble();

        double c = CurrencyConverter.conversao(cotacao, quantidadeAcomprar);

        System.out.printf("Amount to be paid in reais = %.2f", c);


        sc.close();
    }

}
