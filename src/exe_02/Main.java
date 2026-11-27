package exe_02;

public class Main {

	public static void main(String[] args) {

		// Criando o objeto da classe Moto
		Moto minhaMoto = new Moto("Yamaha", "YBR 125", 2022, "Preta", 125);

		// Definindo alguns valores
		minhaMoto.quilometragem = 15000;
		minhaMoto.tipoCombustivel = "Gasolina";

		// Utilizando os métodos
		minhaMoto.ligar();

		minhaMoto.acelerar(60);

		minhaMoto.abastecer(10);

		minhaMoto.exibirInformacoes();

		minhaMoto.desligar();
	}
}