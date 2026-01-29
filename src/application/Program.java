package application;

import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            String[] vect = sc.nextLine().split(" ");
            int position = Integer.parseInt(sc.nextLine());
            System.out.println(vect[position]);
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Posicao invalida!");
        } catch (NumberFormatException e){
            System.out.println("Formato invalido!");
        }

        System.out.println("Fim do programa!");
        sc.close();
    }
}