
package com.mycompany.arreglo3dluciauea;

public class Arreglo3DLuciaUEA {

    public static void main(String[] args) {
          System.out.println("LUCIA QUIMBIAMBA");
            System.out.println( );
        String [] ciudades ={"Cayambe", "Ibarra", "Otavalo"};
        String [] dias ={"Lunes", "Martes", "Miercoles", "Jueves", "Viernes"};
        String [] semanas ={"Semana1", "Semana2"};
        double[][][] temperaturas={
            
            {
                //Cuidad de Cayambe temperatura
                {18.5, 14.4, 17.5, 15.3, 16.6, 20.2, 19.5}, //Semana1
                {15.5, 16.4, 13.5, 17.3, 19.6, 16.2, 18.5}  //Semana2
            },
            {
            //Cuidad de Ibarra temperatura
                {20.5, 19.4, 17.5, 22.3, 21.6, 20.2, 19.5}, //Semana1
                {24.5, 23.4, 22.5, 19.3, 20.6, 21.2, 20.5}  //Semana2
            },
            {
                //Cuidad de Otavalo temperatura
                {17.5, 19.4, 16.5, 20.3, 21.6, 18.2, 19.5}, //Semana1
                {18.5, 17.4, 20.5, 19.3, 17.6, 16.2, 18.5}  //Semana2
            }
        };
        System.out.println("Matriz 3 Dimenciones");
        for(int c = 0; c < ciudades.length; c++){
            System.out.println("Ciudad:"+ciudades[c]);
            for(int s = 0; s < temperaturas[c].length; s++){
            //System.out.println(" "+semanas[s]+": ");
            double suma = 0;
                for(int d = 0;d < temperaturas[c][s].length; d++){
              
                 suma += temperaturas [c][s][d];
                }
                double promedio= suma / temperaturas[c][s].length;
                  System.out.printf("Semana%d: Promedio = %2f ",s + 1, promedio);
            }    
            System.out.println();
        }  
        
    }
    
    }      



