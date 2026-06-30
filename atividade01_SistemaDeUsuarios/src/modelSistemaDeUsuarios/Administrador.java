package modelSistemaDeUsuarios;

public class Administrador extends Usuario{
	
	private String nivelDeAcesso;
	
	public Administrador(String nome, String email, String nivelDeAcesso) {
		super(nome, email);
		setNivelDeAcesso(nivelDeAcesso);
	}

	public String getNivelDeAcesso() {
		return nivelDeAcesso;
	}

	public void setNivelDeAcesso(String nivelDeAcesso) {
		Validacao.validarTextoObrigatorio(nivelDeAcesso, "Nivel de acesso");
		this.nivelDeAcesso = nivelDeAcesso;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("Nivel de acesso: " + nivelDeAcesso);
	}
	
	
}
