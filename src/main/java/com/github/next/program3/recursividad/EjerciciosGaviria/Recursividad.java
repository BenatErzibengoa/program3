package com.github.next.program3.recursividad.EjerciciosGaviria;

public class Recursividad {

	
	
	public static int contarDigitos(int n) {
		if(n < 10) {
			return 1;
		}
		return 1+ contarDigitos(n/10);
	}
	
	public static int contarHastaN(int n) {
		if(n == 0) {
			return 0;
		}
		return contarHastaN(n-1) + n;
	}
	
	public static int longitud(String s) {
		if(s.isEmpty()) {
			return 0;
		}
		return longitud(s.substring(1)) + 1;
	}
	
	public static boolean contiene(int[] a, int x, int i) {
		if(i == a.length) {
			return false;
		}
		else if(a[i] == x) {
			return true;
		}
		else {
			return contiene(a,x,i+1);
		}
	}
	
	
	public static void inprimirHastaN(int n) {
		if(n == 1) {
			System.out.println(1);
			return;
		}
		inprimirHastaN(n-1);
		System.out.println(n);
		
	}
	
	public static int contarVocales(String s) {
		if(s.isEmpty()) {
			return 0;
		}
		if(s.charAt(0) == 'a' || s.charAt(0) == 'e' || s.charAt(0) == 'i' || s.charAt(0) == 'o' || s.charAt(0) == 'u') {
			return 1 + contarVocales(s.substring(1));
		}
		else {
			return contarVocales(s.substring(1));
		}
	}
	
	public static int pasosCollatz(int n) {
		if(n == 1) {
			return 0;
		}
		else if (n % 2 == 0){
			return 1 + pasosCollatz(n/2);
		}
		else {
			return 1 + pasosCollatz(3*n + 1);
		}
	}
	
	public static void imprimirArrayAlreves(int[] arr, int i) {
		if(i == -1) {
			return;
		}
		System.out.println(arr[i]);
		imprimirArrayAlreves(arr, i-1);
	}
	
	public static int productoEscalar(int[] v1, int[] v2, int i) {
		if(i == v1.length) {
			return 0;
		}
		return v1[i] * v2[i] + productoEscalar(v1,v2,i+1);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("##################");
		System.out.println("Contar hasta 5: " + contarHastaN(5));
		System.out.println("##################\n");

		System.out.println("##################");
		System.out.println("Longitud");
		System.out.println("hola --> " +longitud("hola"));
		System.out.println("12345678 --> "+longitud("12345678"));
		System.out.println("##################\n");

		
		System.out.println("##################");
		System.out.println("Contiene [0,1,2,3,4,5] 0,1,2,3,4,5?");
		int[] arr = {0,1,2,3,4,5};
		for(int i = 0; i < arr.length; i++) {
			System.out.println(contiene(arr, i, 0));
		}
		System.out.println("Contiene [0,1,2,3,4,5] 6?");
		System.out.println(contiene(arr, 6, 0));
		System.out.println("##################\n");
		
		System.out.println("##################");
		System.out.println("Imprimir hasta 10");
		inprimirHastaN(10);
		System.out.println("##################\n");

		System.out.println("##################");
		System.out.println("Contar vocales:");
		System.out.println("(aeioutttttpppppqqqqqxxxxyyyyzzzz) --> " + contarVocales("aeiouppñpplpñpplppllñpñp"));
		System.out.println("##################\n");

		System.out.println("##################");
		System.out.println("Pasos Collatz:");		
		System.out.println("Pasos para n = 6: " + pasosCollatz(6));
		System.out.println("Pasos para n = 7: " + pasosCollatz(7));
		System.out.println("Pasos para n = 8: " + pasosCollatz(8));
		System.out.println("Pasos para n = 11: " + pasosCollatz(11));
		System.out.println("##################\n");

		System.out.println(pasosCollatz(27));	
		
		
		System.out.println("##################");
		System.out.println("Imprimir array alreves:");	
		int[] arr2 = {1,2,3,4,5,6};
		System.out.println("{1,2,3,4,5,6}:");
		imprimirArrayAlreves(arr2, arr2.length-1);
		System.out.println("##################\n");
		
		System.out.println("##################");
		System.out.println("Producto Escalar:");	
		int[] v1 = {1,2,3};
		int[] v2 = {4,5,6};
		System.out.println("{1,2,3} y {4,5,6} --> "+productoEscalar(v1,v2,0));
		System.out.println("##################\n");

		
	}
}
