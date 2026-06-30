package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import modelSistemaDeUsuarios.Administrador;
import modelSistemaDeUsuarios.Usuario;

public class SistemaDeUsuariosRepositoryEmMemoria implements SistemaDeUsuariosRepository {

	private final List<Usuario> usuarios = new ArrayList<>();

	@Override
	public void adicionar(Usuario usuario) {
		if (usuario == null) {
			throw new IllegalArgumentException("Usuario nao pode ser nulo.");
		}
		usuarios.add(usuario);
	}

	@Override
	public List<Usuario> listarTodos() {
		return new ArrayList<>(usuarios);
	}

	@Override
	public Optional<Usuario> buscarPorEmail(String email) {
		return usuarios.stream()
			.filter(usuario -> usuario.getEmail().equalsIgnoreCase(email))
			.findFirst();
	}

	@Override
	public List<Administrador> listarAdministradores() {
		return usuarios.stream()
			.filter(Administrador.class::isInstance)
			.map(Administrador.class::cast)
			.collect(Collectors.toList());
	}
}