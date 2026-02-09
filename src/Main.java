//import Animals.Cat;
//
//
 //      for (int i = 0; i < args.length; i++) {
   //   System.out.println(args[i]);
   //    }
//public class Main {
//    public static void main(String[] args) {
//
//        Cat vasya = new Cat("British", "Vasiliy", "violet", 12);
//
//        Cat ivan = new Cat("Sibyrian", "Vanyusha", "multicolored", 4);
//
//        vasya.sayMeow();
//        ivan.sayMeow();
//
//        System.out.println(Cat.catCounter);
//    }
//}
import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("Задание 1\n");

        Scanner in = new Scanner(System.in);

        System.out.print("Как вас зовут? ");
        String name = in.nextLine();
        System.out.print("Сколько вам лет? ");
        int age = in.nextInt();

        System.out.println("\nПривет, " + name + "! Тебе уже " + age + " лет! Это здорово!" );


        System.out.println("\n\nЗадание 2\n");

        System.out.print("Введите первое число: ");
        double num_First = in.nextDouble();
        System.out.print("Введите второе число: ");
        double num_Second = in.nextDouble();
        System.out.print("Введите операцию (+, -, *, /): ");
        char op = in.next().charAt(0);

        if (op == '+')
            System.out.println(num_First + num_Second);
        else if (op == '-')
            System.out.println(num_First - num_Second);
        else if (op == '*')
            System.out.println(num_First * num_Second);
        else if (op == '/')
            if (num_Second == 0)
                System.out.println("Ошибка: деление на ноль невозможно!");
            else
            System.out.println(num_First / num_Second);


        System.out.println("\n\nЗадание 3\n");

        System.out.println("Введите текущий час (0-23): ");

        int hour = in.nextInt();

        if (hour >= 6 && hour <= 11 )
            System.out.println("Утро");
        else if (hour >= 12 && hour <= 17 )
            System.out.println("День");
        else if (hour >= 18 && hour <= 23 )
            System.out.println("Вечер");
        else if (hour >= 0 && hour <= 5 )
            System.out.println("Ночь");
        else
            System.out.println("Неверный формат времени");


        System.out.println("\n\nЗадание 4\n");

        int size = 0, sum = 0;
        size = in.nextInt();
        System.out.print("Введите размер массива: ");

        int[] number = new int[size];

        for (int i = 0; i < number.length; i++){
            System.out.print("Введите число " + (i+1) + ": ");
            number[i] = in.nextInt();
            System.out.print(number[i]);
            sum += number[i];
        }

        double result = sum / size;

        System.out.println("Сумма элементов: " + sum);
        System.out.println("Среднее арифметическое: " + result);



        System.out.println("\n\nЗадание 5\n");

        int max = 0, min, num, index_max = 1, index_min = 1;

        System.out.print("Введите число " + (1) + ": ");
        num = in.nextInt();
        min = num;
        max = num;

        for (int i = 1; i < 10; i++){
            System.out.print("Введите число " + (i+1) + ": ");
            num = in.nextInt();
            if (num > max) {
                max = num;
                index_max = (i + 1);
            }
            else if (num < min) {
                min = num;
                index_min = (i + 1);
            }
        }

        System.out.println("Макисмальное число: " + max + "(введено " + index_max + "-м по счету)");
        System.out.println("Минимальное число: " + min + "(введено " + index_min + "-м по счету)");



        System.out.println("\n\nЗадание 6\n");

        sum = 0;
        size = 0;
        System.out.print("Введите размер массива: ");
        size = in.nextInt();
        String rev ="";

        int[] reverse = new int[size];

        for (int i = 0; i < reverse.length; i++){
            System.out.print("Введите элемент " + (i+1) + ": ");
            reverse[i] = in.nextInt();
            if (i == (reverse.length - 1)) {
                for (int y = (reverse.length - 1); y > -1; y--) {
                    rev += reverse[y] + " ";
                }
            }
        }

        System.out.print("Массив в обратном порядке: " + rev);



        System.out.println("\n\nЗадание 7\n");

        Math.random();


        int numSearch = 0;
        int[] arr = new int[10];

        for (int i = 0; i < arr.length; i++){
            arr[i] = (int)(Math.random() * 50) + 1;
            System.out.println(arr[i]);
        }

        System.out.println("Введите число для поиска: ");
        numSearch = in.nextInt();
        boolean isNumber = true;

        for (int i = 0; i < arr.length; i++)
        {
            if (numSearch == arr[i])
            {
                isNumber = true;
            }
            else
            {
                isNumber = false;
            }
        }

        if (isNumber == true)
        {
            System.out.println("Число " + numSearch + " найдено");
        }
        else
        {
            System.out.println("Число " + numSearch + " не найдено");
        }


        System.out.println("\n\nЗадание 8\n");

        int N = 0, i = 0, countEven = 0, countOdd = 0;

        System.out.println("Введите положительное целое число ");

        N = in.nextInt();
        System.out.print("Четные числа от 0 до " + N + ": ");
        while (i < (N + 1))
        {
            if (i % 2 == 0)
            {
                System.out.print(i + " ");
                countEven += 1;
            }
            else
            {
                countOdd += 1;
            }
            i += 1;
        }
        System.out.println("\nКоличество четных чисел: "+ countEven);
        System.out.println("\nКоличество нечетных чисел: "+ countOdd);


        System.out.println("\n\nЗадание 9\n");

        Math.random();

        int ranNum = 0;
        int isRanNum = 0, counter = 0;

        ranNum = (int)(Math.random() * 100) + 1;

        System.out.println("Я загадал случайное число от 1 до 100. Попробуй угадать!");
        System.out.print("Ваша попытка: ");
        isRanNum = in.nextInt();

        while (isRanNum != ranNum)
        {
            if  (isRanNum > ranNum)
            {
                System.out.println("Загаданное число меньше");
                System.out.print("Ваша попытка: ");
                isRanNum = in.nextInt();
            }
            else if (isRanNum < ranNum)
            {
                System.out.println("Загаданное число больше");
                System.out.print("Ваша попытка: ");
                isRanNum = in.nextInt();
            }
            counter ++;
        }
        System.out.println("Поздравляем! Вы угадали число " + ranNum + " за " + counter + " попытки!");



    }
}