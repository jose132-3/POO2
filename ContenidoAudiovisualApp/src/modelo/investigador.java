package modelo;

public class investigador {

    private String nombre;

    public investigador(String nombre){
        this.nombre = nombre;
    }

    public String getnombre(){ return nombre; }

    @Override
    public String tostring(){
        return "investigador," + nombre;
    }
}
