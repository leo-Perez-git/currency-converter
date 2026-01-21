package util;

public class CurrencyConverter {

    public static double IOF = 0.08;

    public static double conversao(double cotacao, double quantidadeAcomprar) {
        return (quantidadeAcomprar * cotacao) * (1.0 + IOF);
    }
}