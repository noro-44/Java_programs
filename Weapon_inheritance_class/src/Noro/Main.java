package Noro;

import java.lang.Enum;
import java.lang.String;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static Random rand = new Random();
    /*---------------------------------------*/
    public static void main(String[] args) {
        Locale lc = new Locale("ru", "RU");

        TwoHandedAxe thaxe = new TwoHandedAxe();
        TwoHandedAxe brodex = new TwoHandedAxe(1.4, 1.6, 0.55);
        Dagger dagger = new Dagger();
        Dagger pugio = new Dagger(0.465, 0.2);
        Crossbow crossbow = new Crossbow();
        Crossbow chzhuge = new Crossbow(3.4, 294.0, 0.2, 0.8, new Projectile(0.012, 0.18, 0.008));

        int n = 10;
        Dagger[] D1 = new Dagger[n];
        ArrayList<Dagger> D2 = new ArrayList<Dagger>(n);
        Crossbow[] C1 = new Crossbow[n];
        ArrayList<Crossbow> C2 = new ArrayList<Crossbow>(n);
        Weapon[] W1 = new Weapon[n];
        ArrayList<Weapon> W2 = new ArrayList<Weapon>(n);

        //массивы случайных кинжалов
        for (int i = 0; i < n; i += 1) {
            D1[i] = new Dagger(rand_double(0.1, 1.5), rand_double(0.1, 0.5));
        }

        for (int j = 0; j < n; j += 1) {
            D2.add(new Dagger(rand_double(0.1, 1.5), rand_double(0.1, 0.5)));
        }

        //массивы случайных арбалетов
        for (int i = 0; i < n; i += 1) {
            C1[i] = new Crossbow(rand_double(3.0, 7.0), rand_double(250.0, 4000.0), rand_double(0.15, 0.4), rand_double(0.7, 0.9), new Projectile(rand_double(0.025, 0.09), rand_double(0.15, 0.5), rand_double(0.008, 0.01)));
        }

        for (int j = 0; j < n; j += 1) {
            C2.add(new Crossbow(rand_double(3.0, 7.0), rand_double(250.0, 4000.0), rand_double(0.15, 0.4), rand_double(0.7, 0.9), new Projectile(rand_double(0.025, 0.09), rand_double(0.15, 0.5), rand_double(0.008, 0.01))));
        }

        //массивы случайных оружий
        for (int i = 0; i < n; i += 1) {
            W1[i] = rand_weapon();
        }

        for (int j = 0; j < n; j += 1) {
            W2.add(rand_weapon());
        }

        print_arr(n, W1, 1);
    }
    /*---------------------------------------*/

    /**
     * Возвращает случайное вещественное число в заданном диапазоне
     * @param op начало диапазона
     * @param en конец диапазона
     * @return случайное вещественное число
     */
    public static double rand_double(double op, double en) {
        double r = 0.0;

        //rand.nextDouble() возвращает случайное число в диапазоне [0.0; 1.0)
        //умножение на длину заданного диапазона (op - en) позволяет сдвинуть диапазон на значение длины
        //прибавление начала диапазона op позволяет сдвинуть диапазон на значение начала диапазона, тем самым образовывая необходимый диапазон
        r = (op + rand.nextDouble() * (en - op));

        return r;
    }
    /*---------------------------------------*/

    /**
     * Возвращает случайное оружие (объект): двуручный топор, кинжал или арбалет
     * @return случайное оружие
     */
    private static Weapon rand_weapon() {
        int ri = rand.nextInt(1, 4);
        if (ri == 1) {
            return new Dagger(rand_double(0.2, 0.8), rand_double(0.2, 0.45));
        }
        else if (ri == 2) {
            double w = rand_double(1.5, 4.0); //масса топора
            double f = rand_double(0.5, Math.min(1.4, w * 0.95)); //масса боевой головы
            return new TwoHandedAxe(w, rand_double(0.6, 1.5), f);
        }
        else {
            return new Crossbow(rand_double(3.5, 5.0), rand_double(250.0, 1500.0), rand_double(0.15, 0.35), rand_double(0.75, 0.9), new Projectile(rand_double(0.025, 0.09), rand_double(0.15, 0.5), rand_double(0.008, 0.01)));
        }
    }
    /*---------------------------------------*/

    /**
     * Выводит на экран массив типа Оружие по l элементов в строке
     * @param n размерность массива
     * @param a массив оружий
     * @param l количество элементов в строке
     */
    public static void print_arr(int n, Weapon[] a, int l) //
    {
        for (int j = 0; j < n; j += 1) {
            if (j % l == 0) {
                System.out.printf("\n");
            }
            System.out.print(a[j].toString());
        }
    }
    /*---------------------------------------*/
}
