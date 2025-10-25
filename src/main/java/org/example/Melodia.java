package org.example;

public class Melodia {

    private String nombre;
    private String compositor;
    private String genero;
    private String cantante;
    private int anioGrabacion;
    private float precio;
    private String formato;

    public Melodia(String n,String com,int anio,String g,String can,float p,String f){
        this.nombre= n;
        this.compositor=com;
        this.anioGrabacion= anio;
        this.genero=g;
        this.cantante=can;
        this.precio=p;
        this.formato=f;
    }

    public String toString(){
        return "Melodia: "+nombre+"\n"+"Compositor: "+compositor+"\n"+"Anio de grabacion: "+anioGrabacion+"\n"+"Genero: "+genero+"\n"+
                "Cantante: "+cantante+"\n"+"Precio: "+precio+"\n"+"Formato: "+formato+"\n";
    }

    public void setNombre(String n){this.nombre=n;}
    public void setCompositor(String c){this.compositor=c;}
    public void setAnio(int anio){this.anioGrabacion=anio;}
    public void setGenero(String g){this.genero=g;}
    public void setCantante(String c){this.cantante=c;}
    public void setPrecio(float p){this.precio=p;}
    public void setFormato(String f){this.formato=f;}

    public String getNombre(){return nombre;}
    public String getCompositor(){return compositor;}
    public int getAnioGrabacion(){return anioGrabacion;}
    public String getGenero(){return genero;}
    public String getCantante(){return cantante;}
    public float getPrecio(){return precio;}
    public String getFormato(){return formato;}

}
