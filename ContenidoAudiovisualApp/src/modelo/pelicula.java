package modelo;

public class pelicula extends contenidoaudiovisual {

    private String director;

    public pelicula(String titulo, int año, String director){
        super(titulo,año);
        this.director = director;
    }

    public String getdirector(){ return director; }

    @Override
    public String tostring(){
        return "pelicula," + titulo + "," + año + "," + director;
    }
}
