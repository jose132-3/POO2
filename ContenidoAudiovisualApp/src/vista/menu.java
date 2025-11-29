package vista;

import java.util.*;
import controlador.controladorcontenido;
import modelo.contenidoaudiovisual;

public class menu {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        controladorcontenido c = new controladorcontenido();

        while(true){

            System.out.println("\n1 agregar pelicula");
            System.out.println("2 agregar serie");
            System.out.println("3 agregar documental");
            System.out.println("4 guardar archivo");
            System.out.println("5 cargar archivo");
            System.out.println("6 mostrar contenido");
            System.out.println("7 salir");
            System.out.print("opcion: ");

            int op = sc.nextInt(); sc.nextLine();

            if(op==1){
                System.out.print("titulo: ");
                String t=sc.nextLine();
                System.out.print("año: ");
                int a=sc.nextInt(); sc.nextLine();
                System.out.print("director: ");
                String d=sc.nextLine();
                c.agregarpelicula(t,a,d);
            }
            if(op==2){
                System.out.print("titulo: ");
                String t=sc.nextLine();
                System.out.print("año: ");
                int a=sc.nextInt(); sc.nextLine();
                System.out.print("temporadas: ");
                int temp=sc.nextInt(); sc.nextLine();
                c.agregarserie(t,a,temp);
            }
            if(op==3){
                System.out.print("titulo: ");
                String t=sc.nextLine();
                System.out.print("año: ");
                int a=sc.nextInt(); sc.nextLine();
                System.out.print("tema: ");
                String te=sc.nextLine();
                c.agregardocumental(t,a,te);
            }
            if(op==4){
                try{
                    c.guardar("contenido.csv");
                    System.out.println("archivo guardado");
                }catch(Exception e){ System.out.println("error"); }
            }
            if(op==5){
                try{
                    c.cargar("contenido.csv");
                    System.out.println("archivo cargado");
                }catch(Exception e){ System.out.println("error"); }
            }
            if(op==6){
                for(contenidoaudiovisual x:c.getlista()){
                    System.out.println(x.tostring());
                }
            }
            if(op==7) break;
        }
    }
}
