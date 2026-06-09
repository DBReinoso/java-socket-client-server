package servidor;

import java.io.*;
import java.net.*;


public class Servidor {
	
	private ServerSocket serverSocket;
	private final int puerto = 4321; // Elección del puerto segun PAC
	
	
	//Constructor
	public Servidor() throws IOException {
		serverSocket = new ServerSocket(puerto);
		}
	
	//Conexión
	public void iniciarServer(){
		
		System.out.println("Servidor iniciado.Esperando conexion ...");
		while(true) {
			try {
				Socket clienteSocket = serverSocket.accept();
				System.out.println("Cliente conectado: "+ clienteSocket.getInetAddress());
			
				//Manejo del cliente en un hilo por separado
				Thread h = new Thread(new ClienteHandler(clienteSocket)); 
				h.start();
			}catch (IOException e) {
				System.err.println("Error al aceptar conexión: "+ e.getMessage());
			}
		}
	}
	
	
	// Comunicación cliente-servidor
	
	public static class ClienteHandler implements Runnable{
		public final Socket clienteSocket;
		
		public ClienteHandler(Socket socket) {
			this.clienteSocket = socket;
		}
		
		@Override
		public void run() {
			try (BufferedReader entradaCliente = new BufferedReader(new InputStreamReader (clienteSocket.getInputStream()));
				PrintWriter salidaCliente = new PrintWriter (clienteSocket.getOutputStream(), true)){
				
				salidaCliente.println("Hola, soy un servidor generador de contraseñas, ¿Cómo te llamas?");
				String nombre = entradaCliente.readLine();
				
				if (nombre == null || nombre.isEmpty()) {
					salidaCliente.println("Error: No se recibió un nombre válido.");
		            return;
		        }
				
				salidaCliente.println("te doy la bienvenida, " + nombre);
				salidaCliente.println("Por favor completa segun las caracteristicas que necesita tu contraseña");
				
				// Preguntar y recibir número de mayúsculas
	            salidaCliente.println("Introduce el número de mayúsculas que necesitas en tu contraseña: ");
	            int numMayusculas = Integer.parseInt(entradaCliente.readLine());

	            // Preguntar y recibir número de minúsculas
	            salidaCliente.println("Introduce el número de minúsculas que necesitas en tu contraseña: ");
	            int numMinusculas = Integer.parseInt(entradaCliente.readLine());

	            // Preguntar y recibir número de dígitos
	            salidaCliente.println("Introduce el número de dígitos que necesitas en tu contraseña: ");
	            int numDigitos = Integer.parseInt(entradaCliente.readLine());

	            // Preguntar y recibir número de caracteres especiales
	            salidaCliente.println("Introduce el número de caracteres especiales que necesitas en tu contraseña: ");
	            int numEspeciales = Integer.parseInt(entradaCliente.readLine());

	            // Calcular y enviar longitud total de la contraseña
	            int longitud = numMayusculas + numMinusculas + numDigitos + numEspeciales;
	            salidaCliente.println("La longitud total de tu contraseña será de: " + longitud);

	            // Preguntar si quiere generar la contraseña
	            salidaCliente.println("¿Quieres generar una contraseña ahora? (sí/no)");
	            String respuesta = entradaCliente.readLine();

	            if ("sí".equalsIgnoreCase(respuesta)) {
	                
	            	// Generar la contraseña 
	                String passwordGenerada = generarContr(numMayusculas, numMinusculas, numDigitos, numEspeciales);
	                salidaCliente.println("Contraseña generada: " + passwordGenerada);
	                salidaCliente.println("Gracias por usar el servicio. ¡Adiós!");
	            } else {
	                salidaCliente.println("No se generará una contraseña. ¡Adiós!");
	            }

	        } catch (IOException | NumberFormatException e) {
	            System.err.println("Error en la comunicación con el cliente: " + e.getMessage());
	        }
	    }

	
	
	
	// Generar la contraseña
	
		private String generarContr(int mayusculas, int minusculas, int digitos, int especiales) {
	        String mayus = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	        String minus = "abcdefghijklmnopqrstuvwxyz";
	        String nums = "0123456789";
	        String special = "!@#$%^&*()_-+=.:?";

	        StringBuilder password = new StringBuilder();
	        password.append(obtenerCaracteresAleatorios(mayus, mayusculas));
	        password.append(obtenerCaracteresAleatorios(minus, minusculas));
	        password.append(obtenerCaracteresAleatorios(nums, digitos));
	        password.append(obtenerCaracteresAleatorios(special, especiales));

	        // Mezclar los caracteres de la contraseña
	        return mezclarCaracteres(password.toString());
	    }

	    private String obtenerCaracteresAleatorios(String fuente, int cantidad) {
	        StringBuilder resultado = new StringBuilder();
	        for (int i = 0; i < cantidad; i++) {
	            int index = (int) (Math.random() * fuente.length());
	            resultado.append(fuente.charAt(index));
	        }
	        return resultado.toString();
	    }

	    private String mezclarCaracteres(String input) {
	        StringBuilder sb = new StringBuilder(input);
	        for (int i = 0; i < sb.length(); i++) {
	            int j = (int) (Math.random() * sb.length());
	            char temp = sb.charAt(i);
	            sb.setCharAt(i, sb.charAt(j));
	            sb.setCharAt(j, temp);
	        }
	        return sb.toString();
	    }

	    

	    public static void main(String[] args) throws IOException {
	        Servidor servidor = new Servidor();
	        servidor.iniciarServer();
	    }
	}
}