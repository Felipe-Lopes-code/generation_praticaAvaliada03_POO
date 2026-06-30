package modelSistemaDeVeiculos;

public final class Validacao {

	private Validacao() {
		throw new UnsupportedOperationException("Classe utilitaria");
	}

	public static void validarAceleracao(int aceleracao) {
		if (aceleracao <= 0) {
			throw new IllegalArgumentException("A aceleracao deve ser maior que zero.");
		}
	}

	public static void validarNivelBateria(int nivelBateria) {
		if (nivelBateria < 0 || nivelBateria > 100) {
			throw new IllegalArgumentException("Nivel de bateria deve estar entre 0 e 100.");
		}
	}

	public static void validarBateriaSuficiente(int consumo, int nivelBateria) {
		if (consumo > nivelBateria) {
			throw new IllegalStateException("Bateria insuficiente para a aceleracao informada.");
		}
	}

	public static void validarModelo(String modelo) {
		if (modelo == null || modelo.trim().isEmpty()) {
			throw new IllegalArgumentException("Modelo nao pode ser nulo ou vazio.");
		}
	}

	public static void validarVelocidadeInicial(int velocidade) {
		if (velocidade < 0) {
			throw new IllegalArgumentException("Velocidade nao pode ser negativa.");
		}
	}
}