package es.unileon.prg1;

public class Ejercicio9 {

    public static void main(String[] arg){

        Ranking ranking = new Ranking(5);

        Runner Liebre = new Runner("Liebre", new Tiempo(9, 30));
        Runner Tortuga = new Runner("Tortuga", new Tiempo(11, 40));
        Runner Canguro = new Runner("Canguro", new Tiempo(10, 15));

       try {

            ranking.add(Liebre);
            ranking.add(Tortuga);
            ranking.add(Canguro);

            ranking.showRanking();

        } catch (RaceException e) {

            System.out.println(e.getMessage());

        }


    }

}
