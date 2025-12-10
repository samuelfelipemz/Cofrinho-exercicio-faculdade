package model.entities;

public class Euro extends Moeda{

    public Euro(double valor) {
        super(valor);
    }
    /**
     * Exibe informações da moeda Euro.
     * Sobrescreve o método abstrato da classe Moeda.
     */
    @Override
    public void info() {
        System.out.println("Euro - Valor armazenado: " + getValor());
    }
    /**
     * Converte o valor de Euro para Real.
     * Utiliza a cotação: 1 EUR = 6.31 BRL .
     * @return valor convertido em reais
     */
    @Override
    public double converter() {

        return getValor() * 6.31;
    }
}
