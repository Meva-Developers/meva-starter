package br.com.meva.starter.controller;

import br.com.meva.starter.service.CalculadoraService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculadoraController {

    private final CalculadoraService calculadoraService;

    // Injeção de dependência do seu serviço
    public CalculadoraController(CalculadoraService calculadoraService) {
        this.calculadoraService = calculadoraService;
    }

    @GetMapping("/")
    public String mostrarPaginaInicial() {
        return "index";
    }

    @PostMapping("/calcular")
    public String calcularSalario(@RequestParam("salarioReal") double salarioReal, Model model) {

        // Chama a lógica que o aluno editou no Service!
        double salarioDolar = calculadoraService.calcularSalarioEmDolar(salarioReal);
        double cotacaoUsada = calculadoraService.obterCotacaoUsada();

        // Manda para a tela
        model.addAttribute("salarioReal", salarioReal);
        model.addAttribute("salarioDolar", salarioDolar);
        model.addAttribute("cotacaoUsada", cotacaoUsada);
        model.addAttribute("calculado", true);

        return "index";
    }
}