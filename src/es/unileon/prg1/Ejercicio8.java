package es.unileon.prg1;

public class Ejercicio8 {

    public static void main(String[] arg){

        Runner liebre = new Runner("liebre", new Tiempo(9, 30));
        Runner tortuga = new Runner("tortuga", new Tiempo(11, 40));
        
        System.out.println(liebre.hasBetterTime(tortuga));
        System.out.println(tortuga.hasBetterTime(liebre));
        

    }
    
}
