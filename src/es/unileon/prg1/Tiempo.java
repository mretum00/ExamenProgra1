package es.unileon.prg1;

public class Tiempo {
    
    private int horas;
    private int minutos;

    public Tiempo(int horas, int minutos){
        this.horas = horas;
        this.minutos = minutos;
    }

    public int enMinutos(){
        return this.horas * 60 + this.minutos;
    }

    public int compareTo(Tiempo otro){
        return this.enMinutos() - otro.enMinutos();
    }

    @Override
    public String toString(){
        return this.horas + ":" + this.minutos;
    }
}
