package interface1;

public class CadeiraAzul implements Cadeira {
	@Override
	public void arrastar() {
		System.out.println("A cadeira está sendo arrastada");
	}

	@Override
	public void levantar() {
		System.out.println("A cadeira está sendo levantada");
	}

	@Override
	public void encostar() {
		System.out.println("A cadeira está sendo encostada");
	}

}
