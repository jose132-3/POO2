package archivos;

import java.io.*;
import java.util.*;
import modelo.*;

public class manejocsv {

    public static void guardar(List<contenidoaudiovisual> lista,String archivo) throws Exception{
        BufferedWriter bw = new BufferedWriter(new FileWriter(archivo));
        for(contenidoaudiovisual c:lista){
            bw.write(c.tostring());
            bw.newLine();
        }
        bw.close();
    }

    public static List<contenidoaudiovisual> leer(String archivo) throws Exception{
        List<contenidoaudiovisual> lista = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(archivo));
        String linea;
        while((linea = br.readLine())!=null){
            String[] d = linea.split(",");
            switch(d[0]){
                case "pelicula": lista.add(new pelicula(d[1],Integer.parseInt(d[2]),d[3])); break;
                case "serie": lista.add(new serie(d[1],Integer.parseInt(d[2]),Integer.parseInt(d[3]))); break;
                case "documental": lista.add(new documental(d[1],Integer.parseInt(d[2]),d[3])); break;
            }
        }
        br.close();
        return lista;
    }
}
