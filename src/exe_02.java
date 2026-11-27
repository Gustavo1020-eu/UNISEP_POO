package exe_02;

public class Moto {

	// 10 atributos
	private String marca;
	private String modelo;
	private int ano;
	private String cor;
	private int cilindradas;
	double velocidadeMaxima;
	double quilometragem;
	double capacidadeTanque;
	String tipoCombustivel;
	boolean ligada;

	// Construtor com 5 atributos obrigatórios
	public Moto(String marca, String modelo, int ano, String cor, int cilindradas) {

		this.marca = marca;
		this.modelo = modelo;
		this.ano = ano;
		this.cor = cor;
		this.cilindradas = cilindradas;

		// Valores iniciais dos demais atributos
		this.velocidadeMaxima = 0.0;
		this.quilometragem = 0.0;
		this.capacidadeTanque = 0.0;
		this.tipoCombustivel = "Gasolina";
		this.ligada = false;
	}

	// Getter e Setter da marca
	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	// Getter e Setter do modelo
	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	// Getter e Setter do ano
	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	// Getter e Setter da cor
	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	// Getter e Setter das cilindradas
	public int getCilindradas() {
		return cilindradas;
	}

	public void setCilindradas(int cilindradas) {
		this.cilindradas = cilindradas;
	}

	// Método 1: Ligar a moto
	public void ligar() {
		ligada = true;
		System.out.println("A moto está ligada.");
	}

	// Método 2: Desligar a moto
	public void desligar() {
		ligada = false;
		System.out.println("A moto está desligada.");
	}

	// Método 3: Acelerar a moto
	public void acelerar(double velocidade) {
		if (ligada) {
			velocidadeMaxima += velocidade;
			System.out.println("A moto acelerou.");
		} else {
			System.out.println("Ligue a moto primeiro.");
		}
	}

	// Método 4: Exibir informações da moto
	public void exibirInformacoes() {
		System.out.println("Marca: " + marca);
		System.out.println("Modelo: " + modelo);
		System.out.println("Ano: " + ano);
		System.out.println("Cor: " + cor);
		System.out.println("Cilindradas: " + cilindradas + " cc");
		System.out.println("Velocidade: " + velocidadeMaxima + " km/h");
		System.out.println("Quilometragem: " + quilometragem + " km");
		System.out.println("Combustível: " + tipoCombustivel);
		System.out.println("Está ligada? " + ligada);
	}

	// Método 5: Abastecer a moto
	public void abastecer(double litros) {
		capacidadeTanque += litros;
		System.out.println("Moto abastecida com " + litros + " litros.");
	}
}