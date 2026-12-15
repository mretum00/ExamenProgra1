package es.unileon.prg1;

public class Ejercicio7 {
    
    public static void main(String[] arg){
        
        Tiempo[] tiempos =  new Tiempo[8];

        tiempos[0] = new Tiempo(9, 00);
        tiempos[1] = new Tiempo(9, 30);
        tiempos[2] = new Tiempo(10, 00);
        tiempos[3] = new Tiempo(10, 30);
        tiempos[4] = new Tiempo(11, 00);
        tiempos[5] = new Tiempo(11, 30);
        tiempos[6] = new Tiempo(12, 00);
        tiempos[7] = new Tiempo(12, 30);

        Tiempo buscado =  new Tiempo(9, 30);
        Tiempo encontrado =  buscarBinario(tiempos, buscado);

        if(encontrado != null){
            System.out.println("Encontrado: " + encontrado.enMinutos());
        } else {
            System.out.println("No encontrado encontrado");
        }

    }

    public static Tiempo buscarBinario(Tiempo[] tiempos, Tiempo buscado){
        int limiteInferior = 0;
        int limiteSuperior = tiempos.length - 1;
        
        while(limiteInferior <= limiteSuperior){
            int mitad = (limiteInferior + limiteSuperior) / 2;
            int comparar = tiempos[mitad].enMinutos() - buscado.enMinutos();
            if(comparar < 0){
                limiteInferior = mitad + 1;
            } else if(comparar > 0){
                limiteSuperior = mitad - 1;
            } else {
                return tiempos[mitad];
            }
        }

        return null;
    }
}
