package model.entities;

public class Dolar extends Moeda {

    public Dolar(double valor){
        super(valor);
    }

    /**
     * Exibe informações da moeda Dólar.
     * Sobrescreve o método abstrato da classe Moeda.
     */
    @Override
    public void info() {
        System.out.println("Dolar - Valor armazenado: " + getValor());
    }
    /**
     * Converte o valor de Dólar para Real.
     * Utiliza a cotação: 1 USD = 5.43 BRL (valor da data de 08/12/25).
     * @return valor convertido em reais
     */
    @Override
    public double converter() {
    return getValor() * 5.43;
    }
}
