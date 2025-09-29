
public class Main {
    public static void main(String[] args) {

        System.out.println(" Задача 1 ");

        for ( int i = 1; i<=10; i++) {
            System.out.println(i);
        }


        System.out.println(" Задача 2 ");

        for (int t = 10 ; t >= 1; t--) {
            System.out.println(t);
        }


        System.out.println(" Задача 3 ");

        for (int r = 0; r <= 17; r = r + 2) {
            System.out.println(r);
        }


        System.out.println(" Задача 4 ");

        for (int u = 10; u >= -10; u--) {
            System.out.println(u);
        }


        System.out.println(" Задача 5 ");

        for (int year = 1904; year <= 2096; year = year + 4) {
            System.out.println(year + " год является високосным");
        }


        System.out.println(" Задача 6 ");

        for (int s = 7; s <= 98; s = s + 7) {
            System.out.println(s);
        }


        System.out.println(" Задача 7 ");

        for (int d = 1; d <= 512; d = d * 2) {
            System.out.println(d);
        }


        System.out.println(" Задача 8 ");

        int money = 29000;
        int total = 0;
        int m = 1;

        for ( ; m <= 12 ; m++) {
            total = total + money;
            System.out.println("Месяц " + m + " сумма накоплений равна " + total + " рублей");
        }


        System.out.println(" Задача 9 ");

        total = 0;

        for (m = 1 ; m <= 12 ; m++) {
            total = total + total/100;
            total = total + money;
            System.out.println("Месяц " + m + " сумма накоплений равна " + total + " рублей");

        }

        System.out.println(" Задача 10 ");

        int two = 0;
        for (int l = 1; l <= 10 ; l++) {
            two = two + 2;
            System.out.println("2*" + l + "=" + two);
        }

    }
}