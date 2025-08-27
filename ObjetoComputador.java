package interface1;

public class ObjetoComputador {

	public static void main(String[] args) {
		ComputadorGamer objetoComputadorGamer1 = new ComputadorGamer();
		ComputadorGamer objetoComputadorGamer2 = new ComputadorGamer();
		ComputadorGamer objetoComputadorGamer3 = new ComputadorGamer();
		ComputadorHome objetoComputadorHome1 = new ComputadorHome();
		ComputadorHome objetoComputadorHome2 = new ComputadorHome();
		ComputadorHome objetoComputadorHome3 = new ComputadorHome();

		System.out.println("Computador Gamer:");
		objetoComputadorGamer1.desligar();
		objetoComputadorGamer2.carregandoSistema();
		objetoComputadorGamer3.ligar();
		System.out.println("Computador Home: ");
		objetoComputadorHome1.reiniciar();
		objetoComputadorHome2.carregandoSistema();
		objetoComputadorHome3.ligar();

	}

}
