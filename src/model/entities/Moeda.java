package model.entities;

public  abstract class Moeda {

    private double valor;

    public Moeda(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
    /**
     * Método abstrato que exibe informações da moeda.
     * Cada classe filha implementa de acordo com seu tipo.
     */
    public abstract void info();
    /**
     * Método abstrato que converte o valor da moeda para Real.
     * Cada moeda tem sua própria taxa de conversão.
     * @return valor convertido para Real
     */
    public abstract double converter();

    /**
     * Compara duas moedas verificando se são do mesmo tipo e possuem o mesmo valor.
     * Necessário para que o método remover() do Cofrinho funcione corretamente.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Moeda moeda = (Moeda) obj;
        return Double.compare(moeda.valor, valor) == 0;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(valor);
    }


}
