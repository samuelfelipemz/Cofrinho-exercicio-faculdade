package model;

import model.entities.Moeda;

import java.util.ArrayList;
import java.util.List;

public class Cofrinho {

    // Lista que armazena todas as moedas do cofrinho
    private ArrayList<Moeda> listaMoedas = new ArrayList<>();

    public void adicionar(Moeda m) {
        listaMoedas.add(m);
    }

    public void remover(Moeda m) {
        listaMoedas.remove(m);
    }
    /**
     * Lista todas as moedas presentes no cofrinho.
     * Chama o método info() de cada moeda (Polimorfismo).
     */
    public void listagemMoedas() {
        for (Moeda m : listaMoedas) {
            m.info();
        }

    }
    /**
     * Calcula o valor total de todas as moedas convertidas para Real.
     * Utiliza o método converter() de cada moeda.
     * @return soma total em reais
     */
    public double totalConvertido() {
        double total = 0;
        for (Moeda m : listaMoedas) {
            total += m.converter();
        }
        return total;

    }
}
