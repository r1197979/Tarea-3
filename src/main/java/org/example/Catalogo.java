package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Catalogo {

    private ArrayList<Melodia> misMelodias;

    public Catalogo(){
        misMelodias= new ArrayList<>();
    }



    public void agregarMelodia(Melodia m){
        boolean existe= false;

        for(Melodia melodia: misMelodias){
            if(melodia.getCantante().equals(m.getCantante())){
                if(melodia.getAnioGrabacion()==m.getAnioGrabacion()){
                    System.out.println("Ya has registrado esa melodia");
                    existe= true;
                }
            }
        }

        if(!existe){
            misMelodias.add(m);
        }
    }



    public void eliminarMelodia(String n, int anio){

        boolean encontrada= false;
        for(int i=0;i<misMelodias.size();i++){
            if(misMelodias.get(i).getNombre().equals(n) && misMelodias.get(i).getAnioGrabacion()==anio){
                misMelodias.remove(i);
                encontrada= true;
            }
        }
        if(!encontrada){
            System.out.println("No se ha podido encontrar la cancion");
        }
    }



    public String getListaMelodias(){
        String melodias = "";
        for(Melodia melodia: misMelodias){
            melodias+= melodia+"\n";
        }
        return melodias;
    }



    public double getPrecioMelodias(){
        double precio=0;
        for(Melodia melodia: misMelodias){
            precio+=melodia.getPrecio();
        }
        return precio;
    }
    public double precioMelodias(){
        double precio= misMelodias.stream().mapToDouble(Melodia::getPrecio).sum();
        //double precio= misMelodias.stream().mapToDouble(m->m.getPrecio())
        //        .reduce(0, Double::sum);
        return precio;
    }



    public HashMap melodiasArtista(){
        HashMap<String,Integer> artistas = new HashMap<>();
        for(Melodia m: misMelodias){
            if(artistas.containsKey(m.getCantante())){
                int apariciones= artistas.get(m.getCantante());
                artistas.put(m.getCantante(),apariciones+1 );
            }else{
                artistas.put(m.getCantante(),1);
            }
        }
        return artistas;
    }



    public ArrayList<Melodia> getMisMelodias(){
        return misMelodias;
    }



    public Melodia buscarMelodia(String n, int anio){
        for(Melodia m: misMelodias){
            if(m.getNombre().equalsIgnoreCase(n)){
                if(m.getAnioGrabacion() ==anio){
                    return m;
                }
            }
        }
        System.out.println("No se ha encontrado la melodia buscada");
        return null;
    }



    public ArrayList getGenerosMelodias(){
        ArrayList<String> generos= new ArrayList<>();
        for(Melodia m: misMelodias){
            if(!generos.contains(m.getGenero())){
                generos.add(m.getGenero());
            }
        }
        return generos;
    }


}
