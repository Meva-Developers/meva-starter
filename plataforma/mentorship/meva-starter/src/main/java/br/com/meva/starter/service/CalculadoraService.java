package br.com.meva.starter.service;

import org.springframework.stereotype.Service;

@Service
public class CalculadoraService {

    // =======================================================
    // ÁREA DO ALUNO: A MÁGICA ACONTECE AQUI!
    // =======================================================

    // Aluno, altere o valor abaixo para a cotação do dólar de HOJE
    private final double COTACAO_DOLAR = 5.50;

    public double calcularSalarioEmDolar(double salarioReal) {
        // O cálculo: divide o real pelo dólar
        return salarioReal / COTACAO_DOLAR;
    }

    public double obterCotacaoUsada() {
        return COTACAO_DOLAR;
    }
}