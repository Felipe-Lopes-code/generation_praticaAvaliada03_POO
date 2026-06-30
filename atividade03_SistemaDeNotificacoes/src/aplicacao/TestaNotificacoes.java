package aplicacao;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import modelSistemaDeNotificacoes.Notificacao;
import modelSistemaDeNotificacoes.NotificacaoEmail;
import modelSistemaDeNotificacoes.NotificacaoSMS;

public class TestaNotificacoes {

	public static void main(String[] args) {
		TestaNotificacoes app = new TestaNotificacoes();
		app.executar();
	}

	private void executar() {
		executarCenario("Email valido", () -> criarNotificacao("Email", "ana@email.com", "Bem-vindo ao sistema"));
		executarCenario("SMS valido", () -> criarNotificacao("SMS", "11988887777", "Seu codigo e 1234"));
		executarCenario("Mensagem vazia", () -> criarNotificacao("Email", "ana@email.com", "   "));
		executarCenario("Destinatario vazio", () -> criarNotificacao("SMS", "", "Teste"));
		executarCenario("Tipo inexistente", () -> criarNotificacao("PUSH", "ana@email.com", "Teste"));
		executarCenario("Stream e Optional", this::testarStreamEOptional);
	}

	public void criarNotificacao(String tipo, String destinatario, String mensagem) {
		Notificacao notificacao = construirNotificacao(tipo, destinatario)
			.orElseThrow(() -> new IllegalArgumentException("Tipo de notificacao inexistente: " + tipo));

		notificacao.enviar(mensagem);
	}

	private Optional<Notificacao> construirNotificacao(String tipo, String destinatario) {
		String tipoNormalizado = Optional.ofNullable(tipo)
			.map(String::trim)
			.filter(valor -> !valor.isEmpty())
			.orElseThrow(() -> new IllegalArgumentException("Tipo nao pode ser nulo ou vazio."));

		switch (tipoNormalizado.toUpperCase()) {
			case "EMAIL":
				return Optional.of(new NotificacaoEmail(destinatario));
			case "SMS":
				return Optional.of(new NotificacaoSMS(destinatario));
			default:
				return Optional.empty();
		}
	}

	private void testarStreamEOptional() {
		List<DadosNotificacao> lote = Arrays.asList(
			new DadosNotificacao("Email", "time@email.com", "Reuniao as 10h"),
			new DadosNotificacao("SMS", "11999990000", "Codigo 4321")
		);

		lote.stream().forEach(item -> criarNotificacao(item.tipo, item.destinatario, item.mensagem));
	}

	private void executarCenario(String nome, Runnable cenario) {
		System.out.println("\n--- " + nome + " ---");
		try {
			cenario.run();
		} catch (IllegalArgumentException e) {
			System.out.println("Erro de validacao: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Erro inesperado: " + e.getMessage());
		}
	}

	private static class DadosNotificacao {
		private final String tipo;
		private final String destinatario;
		private final String mensagem;

		private DadosNotificacao(String tipo, String destinatario, String mensagem) {
			this.tipo = tipo;
			this.destinatario = destinatario;
			this.mensagem = mensagem;
		}
	}
}