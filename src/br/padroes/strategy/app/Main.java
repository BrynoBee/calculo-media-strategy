package br.padroes.strategy.app;

import br.padroes.strategy.model.Disciplina;
import br.padroes.strategy.strategy.Aritmetica;
import br.padroes.strategy.strategy.Geometrica;
import br.padroes.strategy.strategy.MediaStrategy;

public class Main {
    public static void main(String[] args) {
        
        // --- Testando com Média Aritmética ---
        System.out.println("=== MÉDIA ARITMÉTICA ===");
        MediaStrategy estrategiaAritmetica = new Aritmetica();
        Disciplina d1 = new Disciplina(estrategiaAritmetica);
        
        d1.setNome("Padrões de Desenvolvimento");
        d1.setP1(10);
        d1.setP2(5);
        d1.calcularMedia();
        
        System.out.printf("P1: %.2f  P2: %.2f  Média: %.2f  Situação: %s%n",
                d1.getP1(), d1.getP2(), d1.getMedia(), d1.getSituacao());
        
        // --- Testando com Média Geométrica ---
        System.out.println("\n=== MÉDIA GEOMÉTRICA ===");
        MediaStrategy estrategiaGeometrica = new Geometrica();
        Disciplina d2 = new Disciplina(estrategiaGeometrica);

        d2.setNome("Padrões de Desenvolvimento");
        d2.setP1(10);
        d2.setP2(5);
        d2.calcularMedia();

        System.out.printf("P1: %.2f  P2: %.2f  Média: %.2f  Situação: %s%n",
                d2.getP1(), d2.getP2(), d2.getMedia(), d2.getSituacao());
    }
}
