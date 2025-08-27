package interface1;

public class ObjetoCalculo {

	public static void main(String[] args) {
		
		Calculando objetoCalcular = new Calculando();
		
		System.out.println("O resultado da soma é: ");
		System.out.println(objetoCalcular.somar());
		
		System.out.println("    ");
		
		System.out.println("O resultado da subtração é: ");
		System.out.println(objetoCalcular.sub());
		
		System.out.println("    ");
		
		System.out.println("O resultado da multiplicação é: ");
		System.out.println(objetoCalcular.mult());
		
		System.out.println("    ");
		
		System.out.println("O resultado da divisão é: ");
		System.out.println(objetoCalcular.dividir());
		
		System.out.println("    ");
		
		System.out.println("O resultado do expoente é: ");
		System.out.println(objetoCalcular.exp());
		
		System.out.println("    ");

	}

}
