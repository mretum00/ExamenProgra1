package es.unileon.prg1;

public class Ejercicio4 {
    
    public static void main(String[] arg){

        Tiempo primero = new Tiempo(10,30);
        Tiempo segundo = new Tiempo(11,30);
        Tiempo tercero = new Tiempo(10, 30);

        //boolean resultado = esAntes(primero, segundo);
        //System.out.println(resultado);

        //boolean salida = esIgual(primero, segundo);
        //boolean salida2 = esIgual(primero, tercero);

       // System.out.println(salida);
       // System.out.println(salida2);

        System.out.println(primero.compareTo(segundo));
        System.out.println(segundo.compareTo(primero));
        System.out.println(primero.compareTo(tercero));


        //System.out.println(primero == segundo);
        //System.out.println(primero.enMinutos() == segundo.enMinutos());
    }

    public static boolean esAntes(Tiempo primero, Tiempo segundo){
        return primero.enMinutos() < segundo.enMinutos();
    }

    public static boolean esIgual(Tiempo primero, Tiempo segundo){
        return primero.enMinutos() == segundo.enMinutos();
    }
}
