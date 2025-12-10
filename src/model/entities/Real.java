package model.entities;

public class Real extends Moeda{

    public Real(double valor) {
        super(valor);
    }
    /**
     * Exibe informações da moeda Real.
     * Sobrescreve o método abstrato da classe Moeda.
     */
    @Override
    public void info() {
        System.out.println("Real - Valor armazenado: " + getValor());
    }

    /**
     * Converte o valor de Real para Real.
     * Como já está em Real, retorna o próprio valor sem conversão.
     * @return valor em reais (sem conversão).
     */
    @Override
    public double converter() {

        return getValor();
    }
}
