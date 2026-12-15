package es.unileon.prg1;

public class Ejercicio3 {
    
    public static void main(String[] arg){
        
        int resultadoSum = sumar(8,12);
        System.out.println(resultadoSum);

        int resultadoMul = multiplicar(7, 4);
        System.out.println(resultadoMul);

        boolean espar = esPar(9);
        System.out.println(espar);
    }

    public static int sumar(int a, int b){
        int resultadoSum = a + b;
        return resultadoSum;
    }

    public  static int multiplicar(int a, int b){
        int resultadoMul = a * b;    
        return resultadoMul;
    }

    public static boolean esPar(int numero){
        
        boolean par = true;
        boolean impar = false;
        if(numero % 2 == 0){
            return par;
        }else{
            return impar;
        }
    }

    public static boolean esParSimplificado(int numero){ 
        return numero % 2 == 0; 
    }
}
