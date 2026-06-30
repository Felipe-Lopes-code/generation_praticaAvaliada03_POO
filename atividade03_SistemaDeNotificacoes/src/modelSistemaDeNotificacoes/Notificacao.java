package modelSistemaDeNotificacoes;

public class Notificacao {

	private String destinatario;

	public Notificacao(String destinatario) {
		setDestinatario(destinatario);
	}

	public String getDestinatario() {
		return destinatario;
	}

	public void setDestinatario(String destinatario) {
		Validacao.validarDestinatario(destinatario);
		this.destinatario = destinatario;
	}

	public void enviar(String mensagem) {
		Validacao.validarMensagem(mensagem);
		System.out.println("Enviando notificacao para " + destinatario + " - Mensagem: " + mensagem);
	}
}