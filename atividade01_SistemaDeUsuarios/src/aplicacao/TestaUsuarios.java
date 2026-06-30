package aplicacao;

import java.util.Arrays;
import java.util.List;

import modelSistemaDeUsuarios.Administrador;
import modelSistemaDeUsuarios.Usuario;
import repository.SistemaDeUsuariosRepositoryEmMemoria;

public class TestaUsuarios {

	private final SistemaDeUsuariosRepositoryEmMemoria repositorio =
		new SistemaDeUsuariosRepositoryEmMemoria();

	public static void main(String[] args) {
		TestaUsuarios app = new TestaUsuarios();
		app.executar();
	}

	private void executar() {
		executarCenario("Criacao de usuario valido", this::testarUsuarioValido);
		executarCenario("Criacao de administrador valido", this::testarAdministradorValido);
		executarCenario("Validacao de nome invalido", this::testarNomeInvalido);
		executarCenario("Validacao de email invalido", this::testarEmailInvalido);
		executarCenario("Streams e Optional no repositorio", this::testarStreamEOptional);
	}

	private void testarUsuarioValido() {
		Usuario usuario = new Usuario("Ana", "ana@email.com");
		repositorio.adicionar(usuario);
		usuario.visualizar();
	}

	private void testarAdministradorValido() {
		Administrador admin = new Administrador("Carlos", "carlos@email.com", "ALTO");
		repositorio.adicionar(admin);
		admin.visualizar();
	}

	private void testarNomeInvalido() {
		new Usuario("   ", "usuario@email.com");
	}

	private void testarEmailInvalido() {
		new Administrador("Beatriz", "email-invalido", "MEDIO");
	}

	private void testarStreamEOptional() {
		List<String> emailsParaBusca = Arrays.asList(
			"ana@email.com",
			"inexistente@email.com"
		);

		emailsParaBusca.stream()
			.map(repositorio::buscarPorEmail)
			.forEach(optionalUsuario ->
				System.out.println(
					optionalUsuario
						.map(usuario -> "Encontrado: " + usuario.getNome())
						.orElse("Nao encontrado")
				)
			);

		System.out.println("Administradores cadastrados: " + repositorio.listarAdministradores().size());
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
}
