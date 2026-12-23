package Noro;

import java.util.Scanner;
import java.util.Random;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.lang.String;
import java.io.*;

public class Main {

    public static void main(String[] args) {

        Locale lc = new Locale("ru", "RU");
        Scanner scan = new Scanner(System.in);
        int n = 0; //poryadok funktsii
        int w = 0;
        ArrayList<ArrayList<Integer>> f;
        ArrayList<ArrayList<Integer>> sf;
        ArrayList<String> sfs;
        ArrayList<ArrayList<Integer>> skf;
        ArrayList<String> skfs;
        ArrayList<ArrayList<Integer>> mf;
        ArrayList<String> mfs;

        System.out.print("Минимизация булевой функции любого порядка\n");

        System.out.print("Введите порядок булевой функции (количество переменных, задающих функцию): ");
        String ni = scan.next();
        try {
            n = Integer.parseInt(ni);
        } catch (NumberFormatException er) {
            throw new NumberFormatException("Некорректное значение: '" + ni + "'! " + "Введите число!");
        }

        int m = (int) Math.pow(2, n); //kolichestvo strok tablitsy istinnosti
        //f = new int[m][n+1];
        f = new ArrayList<>(m);
        for (int y = 0; y < m; y += 1) {

            System.out.printf(
                    "Введите функцию построчно (входной набор и значение функции на этом наборе) в формате: " +
                            "<переменная_1> <переменная_2> .. <переменная_n> <значение>\n" +
                            "(После ввода строки нажмите 'Enter')\n" +
                            "Набор %d: \n", y + 1);

            ArrayList<Integer> vns = new ArrayList<>(n + 1);

            for (int i = 0; i < n+1; i += 1) {
                String fi = scan.next();
                try {
                    vns.add(Integer.parseInt(fi)); //добавление в строку
                } catch (NumberFormatException er) {
                    throw new NumberFormatException("Некорректное значение: '" + fi + "'! Введите число!");
                }
            }

            f.add(vns); //добавление готовой строки в таблицу
        }

        System.out.print(
                "Чтобы минимизировать с помощью метода неопределённых коэффициентов, введите '1'\n" +
                "Чтобы минимизировать с помощью метода Квайна, введите '2'\n" +
                "Чтобы минимизировать с помощью метода Мак-Класски, введите '3'\n" +
                "Чтобы минимизировать с помощью метода Квайна-Мак-Класски, введите '4'\n" +
                "Чтобы минимизировать с помощью карт Карно, введите '5'\n" +
                "Чтобы минимизировать с помощью алгебраических преобразований, введите '6'\n" +
                "(После ввода числа нажмите 'Enter')\n");
        String wi = scan.next();
        try {
            w = Integer.parseInt(wi);
        } catch (NumberFormatException er) {
            throw new NumberFormatException("Некорректное значение: '" + wi + "'! " + "Введите число!");
        }

        //sfs = minimize.sdnf(n, f);
        
        switch (w) {
            case 1:
            {
                mfs = minimize.neopredelyonnye_koeffitsienty(n, f);
                System.out.printf("Минимальная функция, полученная методом неопределённых коэффициентов: " +
                        "%s\n", minimize.dnf_to_string(mfs));
                break;
            }
            case 2:
            {
                mfs = minimize.Kvayn(n, f);
                System.out.printf("Минимальная функция, полученная методом Квайна: " +
                        "%s\n", minimize.dnf_to_string(mfs));
                break;
            }
            case 3:
            {
                mfs = minimize.Mak_Klasska(n, f);
                System.out.printf("Минимальная функция, полученная методом Мак-Класски: " +
                        "%s\n", minimize.dnf_to_string(mfs));
                break;
            }
            case 4:
            {
                mfs = minimize.Kvayn_Mak_Klasska(n, f);
                System.out.printf("Минимальная функция, полученная методом Квайна-Мак-Класски: " +
                        "%s\n", minimize.dnf_to_string(mfs));
                break;
            }
            case 5:
            {
                mfs = minimize.karty_Karno(n, f);
                System.out.printf("Минимальная функция, полученная методом карт Карно: " +
                        "%s\n", minimize.dnf_to_string(mfs));
                break;
            }
            case 6:
            {
                mfs = minimize.algebraicheskie_preobrazovaniya(n, f);
                System.out.printf("Минимальная функция, полученная алгебраическими преобразованиями: " +
                        "%s\n", minimize.dnf_to_string(mfs));
                break;
            }
        }
    }
}
