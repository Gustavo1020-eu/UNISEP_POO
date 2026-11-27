package exe_01;

public class Contador {

	int contador = 0;

	public void Zerar() {
		this.contador = 0;
	}

	public void incrementar() {
		this.contador = this.contador + 1;
		this.contador++;
		
	}
	
	public int RetornarValorContador() {
		return this.contador;
	}

}
