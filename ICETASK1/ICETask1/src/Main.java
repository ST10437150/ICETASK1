import java.util.Scanner;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // declare and initialize a matriz 4x3
        int[][] array= {
                {20,50,10},
                {80,25,15},
                {60,100,35},
                {40,75,45},


        };



        // print array values
        System.out.println("values of array");
        for(int i =0;i< array.length; i++){
            for (int j=0;j < array[i].length;j++){
                System.out.print(array[i][j]+ "\t");
            }
            System.out.println();
        }
        Scanner sc=new Scanner(System.in);
        ArrayList<String>names= new ArrayList<>();

        names.add("Lux");
        names.add("Anex");
        names.add("Sma");
        names.add("Nanka");
        names.add("Anitha");
        names.add("Ruth");
        names.add("Matt");

        // replacing names
        names.set(2,"hope");
        names.set(4,"mirad");

        // remove
        names.remove("Lux");
        names.remove("Anitha");


        }
    }
