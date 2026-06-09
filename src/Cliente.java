package cliente;
import java.io.*;
import java.net.*;


public class Cliente {
	private final String Host = "localhost";
	private final int puerto = 4321;
	private Socket socket;
	
	public Cliente() throws IOException {
		socket = new Socket(Host,puerto);
	}	
	
	public void iniciarCliente(){
		
		try (BufferedReader entradaServidor = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		         PrintWriter salidaServidor = new PrintWriter(socket.getOutputStream(), true);
		         BufferedReader entradaUsuario = new BufferedReader(new InputStreamReader(System.in))) {

			String mensajeServidor;
            while ((mensajeServidor = entradaServidor.readLine()) != null) {
                System.out.println("Servidor: " + mensajeServidor);

                if (mensajeServidor.contains("Introduce") || mensajeServidor.contains("¿Quieres generar")) {
                    // Leer entrada del usuario
                    String respuesta = entradaUsuario.readLine();
                    salidaServidor.println(respuesta);
                }

                if (mensajeServidor.contains("¡Adiós!")) {
                    break; // Salir del bucle cuando el servidor se despide
                }
            }

        } catch (IOException e) {
            System.err.println("Error en la comunicación con el servidor: " + e.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                System.err.println("Error al cerrar el socket: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) throws IOException {
        Cliente cliente = new Cliente();
        System.out.println("Iniciando cliente...");
        cliente.iniciarCliente();
    }
}