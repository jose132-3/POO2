
package modelo;

public abstract class contenidoaudiovisual {
    protected String titulo;
    protected int año;

    public contenidoaudiovisual(String titulo, int año) {
        this.titulo = titulo;
        this.año = año;
    }

    public String gettitulo(){ return titulo; }
    public int getaño(){ return año; }

    public abstract String tostring();
}
