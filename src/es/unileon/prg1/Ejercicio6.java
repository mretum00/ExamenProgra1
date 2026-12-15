package es.unileon.prg1;

public class Ejercicio6 {
    
    public static void main(String[] arg){

        Tiempo[] tiempo = new Tiempo[4];

        tiempo[0] = new Tiempo(12, 30);
        tiempo[1] = new Tiempo(19, 20);
        tiempo[2] = new Tiempo(2, 45);
        tiempo[3] = new Tiempo(23, 10);

        
        Tiempo buscado = new Tiempo(22, 45);
        Tiempo encontrado = buscarTiempo(tiempo, buscado);


        if(encontrado != null){
            System.out.println("Encontrado: " + encontrado.enMinutos());
        } else {
            System.out.println("No encontrado");
        }
    }

    //Busqueda Secuencial
        public static Tiempo buscarTiempo(Tiempo[] tiempo, Tiempo buscado) {

            int i = 0;
            while (i < tiempo.length) {
                if (tiempo[i] != null && tiempo[i].enMinutos() == buscado.enMinutos()) {
                    return tiempo[i];
                }
                i++;
            }
            return null;
        }
}
