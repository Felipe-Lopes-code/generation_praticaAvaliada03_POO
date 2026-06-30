package modelSistemaDeUsuarios;

public class Usuario {
	
	private String nome;
	private String email;
	
	public Usuario(String nome, String email) {
		setNome(nome);
		setEmail(email);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		Validacao.validarNome(nome);
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		Validacao.validarEmail(email);
		this.email = email;
	}
	
	public void visualizar() {
		System.out.println("Nome: " + nome);
		System.out.println("Email: " + email);
	}
}
