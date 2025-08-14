package clases;

import java.util.Scanner;
/**
 * Esta clase permite convertir temperaturas 
 * de grados Celsius a grados Fahrenheit.
 * <p>
 * El programa solicita al usuario una temperatura en Celsius, 
 * la convierte a Fahrenheit y muestra el resultado en consola.
 * </p>
 * 
 * @author Laura Duhalde
 */
public class ConversorTemperatura {
	/**
     * Método principal que inicia la ejecución del programa.
     * Solicita una temperatura en Celsius, realiza la conversión 
     * y muestra el resultado.
     */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa temperatura en grados celsius: ");
        double temperaturaCelsius = sc.nextDouble();
        
        sc.close();
        
        double temperaturaFahrenheit = convertirTemperatura(temperaturaCelsius);
        System.out.println("La temperatura en grados fahrenheit es: "+temperaturaFahrenheit);

	}
	/**
     * Convierte una temperatura de grados Celsius a grados Fahrenheit.
     *
     * @param c Temperatura en grados Celsius
     * @return Temperatura convertida a grados Fahrenheit
     */
	public static double convertirTemperatura(double c) {
		return ((c*9/5)+32);
	}

}
