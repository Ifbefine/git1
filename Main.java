import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Привет");
        int sum=0;
for(int i=1; i<=10;i++) {
    sum += i;
    //System.out.println("сумма: "+ sum);
}
    System.out.println("сумма: "+ sum);
int sum1=0;
for(int i=2;i<=20;i+=2){
    sum1+=i;
}
        System.out.println("aboba "+sum1);
int sum2=0;
for(int i = 1;i<=5; i++){
    sum2=i*i*i;
    System.out.println("Возводим число в куб: "+ i +" " + sum2);
}
        ArrayList<Integer> Squares = new ArrayList<>();

        for(int i = 1;i<=5; i++){
            int Square= i*i;
            Squares.add(Square);

            //System.out.println("Возводим число в квадрат: "+ i +" " + Squares);
        }
        System.out.println("вот наш список " + Squares);
        System.out.println("Aboba " +Squares.get(1));


        ArrayList<Integer>EvenNumbers= new ArrayList<>();
        for(int i=2; i<=10; i+=2){

            int evenNumbers=i*i;
            EvenNumbers.add(evenNumbers);
            System.out.println(evenNumbers);
        }
        System.out.println("Список наших четных чисел: " + EvenNumbers);

        /*Scanner scanner=new Scanner(System.in);
        System.out.println("Введите число от одного до 5");
        int n= scanner.nextInt();
        if (n >= 1 && n <= 5) {
            System.out.println(EvenNumbers.get(n));
            // работаем с n
        } else {
            System.out.println("Неверный номер!");
            scanner.close();
        }
/*

         */
        int sum4=0;
        for(int i=0;i<=20; i++){
            if(i%3==0){
               sum4+=i;
                System.out.println(i+" вот такие пироги");
            }
        }
        System.out.println("итоговая сумма = "+sum4);
        ArrayList<String> animals= new ArrayList<>();
        animals.add("кот");
        animals.add("собака");
        animals.add("конь");
        animals.add("пес");
        animals.add("кит");
        animals.add("грот");

        System.out.println("список слов: "+ animals);
for (String animal:animals){
    if(  animal.length()<=3){

        System.out.println("слова меньше чем 3 буквы "+ animal);
    }
  //  System.out.println("слова меньше чем 3 буквы "+ animal);
}




    }
}