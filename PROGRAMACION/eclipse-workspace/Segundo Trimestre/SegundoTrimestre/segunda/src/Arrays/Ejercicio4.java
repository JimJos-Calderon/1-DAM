package Arrays;

import java.util.Random;

public class Ejercicio4 {
    // Define 3 arrays de 20 numeros enteros cada una, con nombres "numero,cuadrado
    // y cubo". Carga el array "numero" con valores aleatorios entre 0 y 100. En el
    // array "cuadrado" se deben almacenar los cuadrados de los valores que hay en
    // el array "numero". En el array "cubo" se deben almacenar los cubos de los
    // valores que hay en "numero". A continuacion, muestra el contenido de los tres
    // arrays dispuesto en tres columnas
    public static void main(String[] args) {
        //crear un vector de 100 posiciones
        int[] vector=new int[20];
        int[]cuadrado =new int[20];
        int[] cubo=new int[20];
        Random random =new Random();

        //llenar el vector con numeros aleatorios entre 10 y 80
        for(int i = 0; i< vector.length;i++){
            vector[i] =0 +random.nextInt(101);
            cuadrado[i]=(int) Math.pow(vector[i],2);
            cubo[i]= (int) Math.pow(vector[i],3);
        }

        //recorrer el vector y los cuadrados y cubos para mostrar
        for(int j=0;j<vector.length;j++)
        System.out.println(vector[j]+"\t"+cuadrado[j]+"\t"+cubo[j]);



    }//main

}//class
