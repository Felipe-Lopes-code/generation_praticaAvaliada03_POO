package modelSistemaDeUsuarios;

import java.util.regex.Pattern;

public final class Validacao {

	private static final Pattern EMAIL_PATTERN =
		Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

	private Validacao() {
		throw new UnsupportedOperationException("Classe utilitaria");
	}

	public static void validarNome(String nome) {
		validarTextoObrigatorio(nome, "Nome");
	}

	public static void validarEmail(String email) {
		validarTextoObrigatorio(email, "Email");
		if (!EMAIL_PATTERN.matcher(email).matches()) {
			throw new IllegalArgumentException("Email invalido: " + email);
		}
	}

	public static void validarTextoObrigatorio(String valor, String campo) {
		if (valor == null || valor.trim().isEmpty()) {
			throw new IllegalArgumentException(campo + " nao pode ser nulo ou vazio.");
		}
	}
}