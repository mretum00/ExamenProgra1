package es.unileon.prg1;

public class Runner {
    
    private String name;
    private Tiempo time;

    public Runner(String name, Tiempo time){
        this.name = name;
        this.time = time;
    }

    public String getName(){
        return this.name;
    }

    public Tiempo getTime(){
        return this.time;
    }

    public boolean hasBetterTime(Runner otro){
        return this.time.compareTo(otro.getTime()) < 0;
    }

    @Override
    public String toString(){
        return this.name + "-" + this.time;
    }
}

