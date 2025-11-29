package modelo;

public class actor {

    private String nombre;

    public actor(String nombre){
        this.nombre = nombre;
    }

    public String getnombre(){ return nombre; }

    @Override
    public String tostring(){
        return "actor," + nombre;
    }
}
