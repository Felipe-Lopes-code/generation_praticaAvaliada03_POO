package modelSistemaDeNotificacoes;

import java.util.regex.Pattern;

public final class Validacao {

	private static final Pattern EMAIL_PATTERN =
		Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
	private static final Pattern CELULAR_PATTERN = Pattern.compile("^\\d{10,11}$");

	private Validacao() {
		throw new UnsupportedOperationException("Classe utilitaria");
	}

	public static void validarMensagem(String mensagem) {
		if (mensagem == null || mensagem.trim().isEmpty()) {
			throw new IllegalArgumentException("Mensagem nao pode ser nula ou vazia.");
		}
	}

	public static void validarDestinatario(String destinatario) {
		if (destinatario == null || destinatario.trim().isEmpty()) {
			throw new IllegalArgumentException("Destinatario nao pode ser nulo ou vazio.");
		}

		String valor = destinatario.trim();
		if (!EMAIL_PATTERN.matcher(valor).matches() && !CELULAR_PATTERN.matcher(valor).matches()) {
			throw new IllegalArgumentException(
				"Destinatario invalido. Informe email valido ou telefone com DDD (10 ou 11 digitos)."
			);
		}
	}
}