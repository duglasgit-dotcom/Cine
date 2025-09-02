 import java.util.Scanner;

public class Votaciones {
    public static void main(String[] args) {
        Scanner petit = new Scanner(System.in);

        System.out.println("Votaciones de Cinemax");
        System.out.print("Cuantas peliculas van a votar(max 10): ");
        int NumPel = petit.nextInt();
        if (NumPel < 1) NumPel = 1;
        if (NumPel > 10) NumPel = 10;

        System.out.print("Cuantas personas van a votar (max 50): ");
        int NumPer = prtit.nextInt();
        if (NumPer < 1) NumPerPer = 1;
        if (NumPer > 50) NumPerPer = 50;
        prtit.nextLine();

        String[] peliculas = new String[NumPel];      
        int[] idPelicula = new int[NumPel];          
        int[] totalPuntos = new int[NumPel];         
        int[] conteoVotos = new int[NumPel];          

        int[] dpis = new int[NumPer];                 
        int[][] votos = new int[NumPer][NumPel];       

    
        System.out.println("\n-- Ingrese los titulos de las peliculas --");
        for (int j = 0; j < NumPel; j++) {
            System.out.print("Pelicula " + (j+1) + ": ");
            peliculas[j] = prtit.nextLine();
            if (peliculas[j].equals("")) peliculas[j] = "Pelicula_" + (j+1);
            idPelicula[j] = j + 1;
        }

   
        boolean salir = false;
        boolean votosRegistrados = false;

        while (!salir) {
            System.out.println("\n===== MENU =====");
            System.out.println("1) Registrar votos");
            System.out.println("2) Calcular totales de puntos por pelicula");
            System.out.println("3) Calcular promedios por pelicula");
            System.out.println("4) Ver puntuacion (total) de cada pelicula");
            System.out.println("5) Ver promedio de cada pelicula");
            System.out.println("6) Mostrar pelicula mas votada y menos votada");
            System.out.println("7) Ordenar peliculas (de menos a mas puntos) y mostrar");
            System.out.println("8) Reporte final por votante (tabla + mejor/peor para cada uno)");
            System.out.println("9) Grafica con asteriscos por pelicula");
            System.out.println("10) Salir");
            System.out.print("Opcion: ");
            int op = prtit.nextInt();
            petit.nextLine();

          
                    }
                    System.out.println("Votos del DPI " + dpis[i] + " guardados.\n");
                }
                votosRegistrados = true;

                for (int j = 0; j < NumPel; j++) {
                    totalPuntos[j] = 0;
                    conteoVotos[j] = 0;
                }

            } else if (op == 2) {

            } else if (op == 3) {

            } else if (op == 4) {

            } else if (op == 5) {
      

            } else if (op == 6) {
  
            } else if (op == 7) {
    

            } else if (op == 8) {
 
           
                }

            } else if (op == 9) {


            } else if (op == 10) {
                salir = true;
            } else {
                System.out.println("Ingrese una opcion valida");
            }
        }

        System.out.println("\nAdios");
    }
}
