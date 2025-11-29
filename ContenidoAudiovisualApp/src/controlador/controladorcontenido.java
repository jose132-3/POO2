package controlador;

import java.util.*;
import archivos.manejocsv;
import modelo.*;

public class controladorcontenido {

    private List<contenidoaudiovisual> lista = new ArrayList<>();

    public void agregarpelicula(String t,int a,String d){
        lista.add(new pelicula(t,a,d));
    }

    public void agregarserie(String t,int a,int temp){
        lista.add(new serie(t,a,temp));
    }

    public void agregardocumental(String t,int a,String tema){
        lista.add(new documental(t,a,tema));
    }

    public void guardar(String file) throws Exception{
        manejocsv.guardar(lista,file);
    }

    public void cargar(String file) throws Exception{
        lista = manejocsv.leer(file);
    }

    public List<contenidoaudiovisual> getlista(){
        return lista;
    }
}
