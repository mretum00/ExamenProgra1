package es.unileon.prg1;

public class Ejercicio5 {
    
    public static void main(String[] arg){

        Tiempo[] tiempos = new Tiempo[3];

        tiempos[0] = new Tiempo(10, 30);
        tiempos[1] = new Tiempo(11, 15);
        tiempos[2] = new Tiempo(12, 00);

        //Bucle For
        for(int i = 0; i < tiempos.length; i++){
            if(tiempos[i] != null){
                System.out.println(tiempos[i].enMinutos());
            }
        }
    
        System.out.println("-----------------------------");

        //Bucle For-each
        for (Tiempo tiempo : tiempos) {
            System.out.println(tiempo.enMinutos());
        }

        System.out.println("-----------------------------");

        //Ejercicio Examen
        Tiempo[] tiempos2 = new Tiempo[4];

        tiempos2[0] = new Tiempo(9, 30);
        tiempos2[1] = new Tiempo(10, 45);
        tiempos2[2] = new Tiempo(11, 30);
        tiempos2[3] = new Tiempo(12, 15);


        for(int i = 0; i < tiempos2.length; i++){
            if(tiempos2[i].enMinutos() > 660){
                System.out.println(tiempos2[i]);
            }
        }
    }
}