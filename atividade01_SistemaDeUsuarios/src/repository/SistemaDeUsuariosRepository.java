package repository;

import java.util.List;
import java.util.Optional;

import modelSistemaDeUsuarios.Administrador;
import modelSistemaDeUsuarios.Usuario;

public interface SistemaDeUsuariosRepository {

	void adicionar(Usuario usuario);

	List<Usuario> listarTodos();

	Optional<Usuario> buscarPorEmail(String email);

	List<Administrador> listarAdministradores();
}