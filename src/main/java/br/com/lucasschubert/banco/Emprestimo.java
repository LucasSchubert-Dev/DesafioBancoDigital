package br.com.lucasschubert.banco;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Emprestimo {
    private Cliente cliente;
    private double valor;
    private double taxaJuros;
    private int parcelas;

    public double calcularTotal() {
        return valor * Math.pow(1 + taxaJuros, parcelas);
    }
}
