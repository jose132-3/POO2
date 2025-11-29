package modelo;

public class temporada {

    private int numero;

    public temporada(int numero){
        this.numero = numero;
    }

    public int getnumero(){ return numero; }

    @Override
    public String tostring(){
        return "temporada," + numero;
    }
}
