package cliente;
import java.io.IOException;

public class MainCliente {
	public static void main(String[] args) throws IOException {
	
	try{
		Cliente cliente = new Cliente();
		System.out.println("Iniciando cliente ..");
		cliente.iniciarCliente();
	}catch (IOException e) {
		System.err.println("Error al iniciar el cliente: "+ e.getMessage()); 
	}
	
	}
}
