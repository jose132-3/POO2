package modelo;

public class documental extends contenidoaudiovisual {

    private String tematica;

    public documental(String titulo,int año,String tematica){
        super(titulo,año);
        this.tematica = tematica;
    }

    public String gettematica(){ return tematica; }

    @Override
    public String tostring(){
        return "documental," + titulo + "," + año + "," + tematica;
    }
}
