package servidor;
import java.io.IOException ;

public class MainServidor {

	public static void main(String[] args) throws IOException{
		try {
			Servidor servidor = new Servidor();
			servidor.iniciarServer();
		}catch (IOException e) {
			System.err.println("Error al iniciar el servidor: "+ e.getMessage());
		}		
	}
}
