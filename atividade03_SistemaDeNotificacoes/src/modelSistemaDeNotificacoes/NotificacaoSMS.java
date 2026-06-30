package modelSistemaDeNotificacoes;

public class NotificacaoSMS extends Notificacao {

	public NotificacaoSMS(String telefone) {
		super(telefone);
	}

	@Override
	public void enviar(String mensagem) {
		Validacao.validarMensagem(mensagem);
		System.out.println(
			"Enviando SMS para " + formatarTelefone(getDestinatario()) + " - Mensagem: " + mensagem
		);
	}

	private String formatarTelefone(String telefone) {
		String digits = telefone.replaceAll("\\D", "");
		if (digits.length() == 11) {
			return "(" + digits.substring(0, 2) + ") " + digits.substring(2, 7) + "-" + digits.substring(7);
		}
		if (digits.length() == 10) {
			return "(" + digits.substring(0, 2) + ") " + digits.substring(2, 6) + "-" + digits.substring(6);
		}
		return telefone;
	}
}