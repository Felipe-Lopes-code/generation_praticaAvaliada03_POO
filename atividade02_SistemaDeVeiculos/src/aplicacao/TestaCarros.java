package aplicacao;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import modelSistemaDeVeiculos.CarroEletrico;

public class TestaCarros {

	public static void main(String[] args) {
		TestaCarros app = new TestaCarros();
		app.executar();
	}

	private void executar() {
		executarCenario("Criacao de carro eletrico", this::testarCriacaoCarroEletrico);
		executarCenario("Aceleracao valida", this::testarAceleracaoValida);
		executarCenario("Aceleracao invalida", this::testarAceleracaoInvalida);
		executarCenario("Bateria insuficiente", this::testarBateriaInsuficiente);
		executarCenario("Bateria negativa", this::testarBateriaNegativa);
		executarCenario("Bateria acima de 100", this::testarBateriaAcimaLimite);
		executarCenario("Stream e Optional", this::testarStreamEOptional);
	}

	public Optional<CarroEletrico> criarCarroEletrico(String modelo, int velocidade, int bateria, int aceleracao) {
		CarroEletrico carro = new CarroEletrico(modelo, velocidade, bateria);
		carro.acelerar(aceleracao);
		return Optional.of(carro);
	}

	private void testarCriacaoCarroEletrico() {
		CarroEletrico carro = criarCarroEletrico("Tesla Model 3", 0, 20, 30)
			.orElseThrow(() -> new IllegalStateException("Carro nao criado"));
		carro.visualizar();
	}

	private void testarAceleracaoValida() {
		CarroEletrico carro = criarCarroEletrico("BYD Dolphin", 10, 40, 10)
			.orElseThrow(() -> new IllegalStateException("Carro nao criado"));
		carro.visualizar();
	}

	private void testarAceleracaoInvalida() {
		criarCarroEletrico("Volvo EX30", 0, 50, 0);
	}

	private void testarBateriaInsuficiente() {
		criarCarroEletrico("Nissan Leaf", 0, 2, 10);
	}

	private void testarBateriaNegativa() {
		criarCarroEletrico("Renault Zoe", 0, -1, 5);
	}

	private void testarBateriaAcimaLimite() {
		criarCarroEletrico("Kia EV6", 0, 110, 5);
	}

	private void testarStreamEOptional() {
		List<String> modelos = Arrays.asList("Tesla Model 3", "BYD Dolphin", "");

		modelos.stream()
			.filter(modelo -> !modelo.trim().isEmpty())
			.map(modelo -> criarCarroEletrico(modelo, 0, 30, 10))
			.forEach(optionalCarro -> optionalCarro.ifPresent(CarroEletrico::visualizar));
	}

	private void executarCenario(String nome, Runnable cenario) {
		System.out.println("\n--- " + nome + " ---");
		try {
			cenario.run();
		} catch (IllegalArgumentException | IllegalStateException e) {
			System.out.println("Erro de validacao: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro inesperado: " + e.getMessage());
		}
	}
}