package interface1;

public class ObjetoVeiculo {

	public static void main(String[] args) {
		Ferrari objetoFerrari1 = new Ferrari();
		Ferrari objetoFerrari2 = new Ferrari();

		objetoFerrari1.ligar();
		objetoFerrari1.engatar();
		objetoFerrari1.acelerar();

		objetoFerrari2.manobrar();
		objetoFerrari2.frear();
		objetoFerrari2.desligar();

	}

}
