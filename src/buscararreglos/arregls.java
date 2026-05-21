
		package arreglos;
import java.util.Scanner;
public class buscar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numeros= new int[3];
		int[] numeros2= new int[2];
		int[] numeros3= new int[4];
		int contador=0;
		int i=0;
		Scanner sc = new Scanner(System.in);
//ingresar los datos del arreglo
		while(i<numeros.length) {
			System.out.println("Ingrese el numero "+(i+1)+"del primer arreglo");
			numeros[i]=sc.nextInt();
			i++;
			
			
		}
		//ingresar los datos del arreglo segundo
		i=0;
		while(i<numeros2.length) {
			System.out.println("Ingrese el numero "+(i+1)+"del segundo arreglo");
			numeros2[i]=sc.nextInt();
			i++;
		}
		//encontrar los numeros iguales en ambos arreglos
		i=0;
		while(i<numeros.length) {
			for(int j=0;j<numeros2.length;j++) {
				if(numeros[i]==numeros2[j]) {
					numeros3[contador]=numeros[i];
					contador++;
				}
			}
			i++;
			
		}
		//imprimir los numeros iguales
		System.out.println("Los numeros iguales en ambos arreglos son: ");
		for(i=0;i<numeros3.length;i++) {
			System.out.print(numeros3[i]);
		}
	}

}
			
		