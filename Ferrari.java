package interface1;

public class Ferrari implements Veiculo {
	@Override
	public void ligar() {
		System.out.println("O veiculo está ligado");
	}

	@Override
	public void desligar() {
		System.out.println("O veiculo está desligado");
	}

	@Override
	public void manobrar() {
		System.out.println("O veiculo está manobrando");
	}

	@Override
	public void engatar() {
		System.out.println("O veiculo está engatado");
	}

	@Override
	public void acelerar() {
		System.out.println("O veiculo está acelerando");
	}

	@Override
	public void frear() {
		System.out.println("O veiculo está freiando");
	}

}
