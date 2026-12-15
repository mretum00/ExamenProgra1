package es.unileon.prg1;

public class Ranking {
    
    private Runner[] runners;
    private int next;

    public Ranking(int capacity){
        this.runners = new Runner[capacity];
        this.next = 0;
    }


    //Metodo para añadir sin ordenar
    /* 
    public void add(Runner runner){
        this.runners[this.next] = runner;
        this.next++;
    }
    */
    public void showRanking(){
        for(int i = 0; i < this.next; i++){
            System.out.println(this.runners[i]);
        }
    }

    // Metodo para añadir corredores de forma ordenada
    public boolean add(Runner runner) throws RaceException {

        if (this.exist(runner)) {
            throw new RaceException("El corredor ya existe");
        }

        if (this.next == this.runners.length) {
            throw new RaceException("El ranking ya esta lleno");
        }

        int i = 0;
        boolean isFaster = true;

        // Buscar la posicion correcta
        while (i < this.next && isFaster) {

            isFaster = this.runners[i].hasBetterTime(runner);

            if (isFaster) {
                i++;
            }
    }

    // Desplazar los corredores
    for (int j = this.next; j > i; j--) {
        this.runners[j] = this.runners[j - 1];
    }

    // Insertar el nuevo corredor
    this.runners[i] = runner;
    this.next++;

    return true;
}

    public boolean exist(Runner runner){
       int i = 0;
       boolean found = false;

       while (i < this.next && !found) {
            if(this.runners[i].getName().equals(runner.getName())){
                found = true;
            } else {
                i++;
            }
       }
    return found;
    }
}
