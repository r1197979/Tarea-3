package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Comprobacion comp= new Comprobacion();
        int op=0;
        Scanner sc = new Scanner(System.in);
        Catalogo catalogo = new Catalogo();

        do {
            System.out.println("[1] Capturar melodia");
            System.out.println("[2] Mostrar todas las melodias");
            System.out.println("[3] Eliminar melodia");
            System.out.println("[4] Buscar melodia");
            System.out.println("[5] Melodias por genero");
            System.out.println("[6] Precio total de las melodias");
            System.out.println("[7] Los generos que abarcan las melodias");
            System.out.println("[8] Artistas y sus melodias");
            System.out.println("[9] Salir");
            op = sc.nextInt();

            switch (op) {
                case 1: comp.capturarMelodias(); break;
                case 2: comp.mostrarMelodias(); break;
                case 3: comp.eliminarUnaMelodia(); break;
                case 4: comp.mostrarDatosMelodia(); break;
                case 5: comp.melodiasPorGeneros(); break;
                case 6: comp.mostrarPrecio(); break;
                case 7: comp.mostrarGenerosMelodias(); break;
                case 8: comp.mostrarMelodiasArtista(); break;
            }
        }while(op!=9);

        if(op==8){
            System.out.println("Cerrando programa...");
        }
    }


}