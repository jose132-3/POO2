package modelo;

public class serie extends contenidoaudiovisual {

    private int temporadas;

    public serie(String titulo,int año,int temporadas){
        super(titulo,año);
        this.temporadas = temporadas;
    }

    public int gettemporadas(){ return temporadas; }

    @Override
    public String tostring(){
        return "serie," + titulo + "," + año + "," + temporadas;
    }
}
