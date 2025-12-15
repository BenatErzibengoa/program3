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
		if(s.length() == 0) {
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
		if(s.length() == 0) {
			return 0;
		}
		if(s.charAt(0) == 'a' || s.charAt(0) == 'e' || s.charAt(0) == 'i' || s.charAt(0) == 'o' || s.charAt(0) == 'u') {
			return 1 + contarVocales(s.substring(1));
		}
		else {
			return contarVocales(s.substring(1));
		}
	}
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Contar hasta 5: " + contarHastaN(5));
		
		System.out.println("Longitud");
		System.out.println("hola --> " +longitud("hola"));
		System.out.println("12345678 --> "+longitud("12345678"));
		
		System.out.println("Contiene [0,1,2,3,4,5] 0,1,2,3,4,5?");
		int[] arr = {0,1,2,3,4,5};
		for(int i = 0; i < arr.length; i++) {
			System.out.println(contiene(arr, i, 0));
		}
		System.out.println("Contiene [0,1,2,3,4,5] 6?");
		System.out.println(contiene(arr, 6, 0));
		
		System.out.println("Imprimir hasta 10");
		inprimirHastaN(10);

		System.out.println("Contar vocales (aeioutttttpppppqqqqqxxxxyyyyzzzz) --> 5 vocales:");
		System.out.println(contarVocales("aeiouppñpplpñpplppllñpñp"));
		

		

	}

}
