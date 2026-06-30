package modelSistemaDeVeiculos;

public class Carro {

	private String modelo;
	private int velocidade;

	public Carro(String modelo, int velocidade) {
		setModelo(modelo);
		setVelocidade(velocidade);
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		Validacao.validarModelo(modelo);
		this.modelo = modelo;
	}

	public int getVelocidade() {
		return velocidade;
	}

	public void setVelocidade(int velocidade) {
		Validacao.validarVelocidadeInicial(velocidade);
		this.velocidade = velocidade;
	}

	public void acelerar(int valor) {
		Validacao.validarAceleracao(valor);
		velocidade += valor;
	}

	public void visualizar() {
		System.out.println("Modelo: " + modelo);
		System.out.println("Velocidade atual: " + velocidade + " km/h");
	}
}