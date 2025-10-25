package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Comprobacion {

    //variable de clase
    public static String [] generos= {"romantica","infantil","ranchera","pop","disco","clasica","rock","cumbia","regional",
            "metal","reggaeton","rap","electronica","reggae"};
    Scanner leerCadenas= new Scanner(System.in);
    Scanner leerNumeros= new Scanner(System.in);
    Catalogo catalogo = new Catalogo();



    public void capturarMelodias(){
        Melodia melodia;
        System.out.println("Ingrese el nombre de la melodia: ");
        String nombre= leerCadenas.nextLine();

        System.out.println("Ingrese el compositor: ");
        String compositor= leerCadenas.nextLine();

        System.out.println("Seleccione el genero: ");
        for(int i=0; i<Comprobacion.generos.length; i++){
            System.out.println((i+1)+". "+generos[i]);
        }
        int indice= leerNumeros.nextInt();

        System.out.println("Ingrese el cantante: ");
        String cantante= leerCadenas.nextLine();

        System.out.println("Ingrese el anio de grabacion: ");
        int anioGrabacion= leerNumeros.nextInt();

        System.out.println("Ingrese el precio: ");
        float precio= leerNumeros.nextFloat();

        System.out.println("Ingrese el formato: mp3, oop, wav");
        String formato= leerCadenas.nextLine();

        catalogo.agregarMelodia(new Melodia(nombre,compositor,anioGrabacion,Comprobacion.generos[--indice],cantante,
                precio,formato));

    }



    public void mostrarMelodias(){
        System.out.println("Todo el catalogo de melodias");
        System.out.println(catalogo.getListaMelodias());
    }



    public void mostrarMelodiasArtista(){
        HashMap<String,Integer> listaArtistas = catalogo.melodiasArtista();

        for(String a: listaArtistas.keySet()){
            int canciones= listaArtistas.get(a);
            System.out.println(a+" tiene "+canciones+" canciones.");
        }
    }



    public void eliminarUnaMelodia(){
        System.out.println("Ingresa el nombre: ");
        String nombre= leerCadenas.nextLine();
        System.out.println("Ingresa el año de grabacion: ");
        int anioGrabacion= leerNumeros.nextInt();
        catalogo.eliminarMelodia(nombre, anioGrabacion);
    }



    public void melodiasPorGeneros(){
        ArrayList<Melodia> melodias= catalogo.getMisMelodias();

        for(String genero: Comprobacion.generos){
            boolean encontrado =false;

            for(Melodia melodia: melodias){
                if(melodia.getGenero().equalsIgnoreCase(genero)){
                    if(!encontrado){
                        System.out.println("*** Genero: "+genero);
                        encontrado =true;
                    }
                    System.out.println(melodia.getNombre());
                }
            }
        }
    }



    public void mostrarDatosMelodia(){
        System.out.println("Ingresa el nombre de la melodia: ");
        String nombre= leerCadenas.nextLine();
        System.out.println("Ingresa el año: ");
        int anioGrabacion= leerNumeros.nextInt();

        Melodia melodia= catalogo.buscarMelodia(nombre, anioGrabacion);

        if(melodia!=null){
            System.out.println(melodia.toString());
        }
    }



    //probar el metodo getGenerosMelodias
    public void mostrarGenerosMelodias(){
        System.out.println(catalogo.getGenerosMelodias());
    }



    public void mostrarPrecio(){
        System.out.println("Precio melodias con iterador: "+catalogo.getPrecioMelodias());
        System.out.println("Precio melodias con flujos: "+catalogo.precioMelodias());
    }

}
