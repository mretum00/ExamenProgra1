package es.unileon.prg1;

public class Ejercicio1{
    
    public static void main(String[] arg){

        if(arg.length != 2){
            System.out.println("Debes introducir dos numeros");
            return;
        }

        try {

            int a = Integer.parseInt(arg[0]);
            int b = Integer.parseInt(arg[1]);

            int resultado = a + b;
            System.out.println(resultado);

        } catch (NumberFormatException e) {
            // TODO: handle exception
            System.out.println("Debes introducir dos numero enteros");
        }

        System.out.println("Fin del programa");
    }
}