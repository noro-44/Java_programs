package Noro;

import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.lang.String;
import java.io.*;

public class minimize {

    /*-------------------------------------------------*/
    public static ArrayList<String> neopredelyonnye_koeffitsienty(int n, ArrayList<ArrayList<Integer>> f) {

        ArrayList<String> sf = minimize.sdnf(n, f);
        ArrayList<String> mindnf = new ArrayList<>();

        //

        return mindnf;
    }

    /*-------------------------------------------------*/
    public static ArrayList<String> Kvayn(int n, ArrayList<ArrayList<Integer>> f) {

        ArrayList<String> sf = minimize.sdnf(n, f);
        ArrayList<String> mindnf = new ArrayList<>();

        ArrayList<String> minterms = minimize.f_to_string(n, f);
        if (minterms.isEmpty()) {
            mindnf.add("0");
            return mindnf;
        }

        ArrayList<String> implikants = implikants_quine(n, minterms);
        ArrayList<String> cover = min_cover(implikants, minterms);
        mindnf = terms_to_strings(cover);
        return mindnf;
    }
    /*-------------------------------------------------*/
    public static ArrayList<String> Mak_Klasska(int n, ArrayList<ArrayList<Integer>> f) {

        ArrayList<String> sf = minimize.sdnf(n, f);
        ArrayList<String> mindnf = new ArrayList<>();

        ArrayList<String> minterms = minimize.f_to_string(n, f);
        if (minterms.isEmpty()) {
            mindnf.add("0");
            return mindnf;
        }

        ArrayList<String> implikants = implikants_mccluskey(n, minterms);
        ArrayList<String> cover = min_cover(implikants, minterms);
        mindnf = terms_to_strings(cover);
        return mindnf;
    }
    /*-------------------------------------------------*/
    public static ArrayList<String> Kvayn_Mak_Klasska(int n, ArrayList<ArrayList<Integer>> f) {

        ArrayList<String> sf = minimize.sdnf(n, f);
        ArrayList<String> mindnf = new ArrayList<>();

        //

        return mindnf;
    }
    /*-------------------------------------------------*/
    // от каждого минтерма пытаться освобождать переменные, пока подкуб остаётся допустимым
    // каждый подкуб обрабатывается только один раз
    public static ArrayList<String> karty_Karno(int n, ArrayList<ArrayList<Integer>> f) {

        ArrayList<String> sf = minimize.sdnf(n, f);
        ArrayList<String> mindnf = new ArrayList<>();

        // единицы функции
        ArrayList<String> ones = minimize.f_to_string(n, f);
        if (ones.isEmpty()) { // тождественный 0
            mindnf.add("0");
            return mindnf;
        }

        // нули функции
        ArrayList<String> zeros = zeros_list(n, ones);

        // для каждого минтерма запуск расширение
        ArrayList<String> maximal = new ArrayList<>(); // максимальные подкубы
        ArrayList<String> visited = new ArrayList<>(); // уже обработанные (мемоизация)

        for (int i = 0; i < ones.size(); i += 1) { // по всем минтермам
            expand_from_minterm(ones.get(i), n, ones, zeros, maximal, visited);
        }

        // минимальное покрытие
        ArrayList<String> cover = min_cover(maximal, ones);

        mindnf = terms_to_strings(cover);
        return mindnf;
    }
    /*-------------------------------------------------*/
    public static ArrayList<String> algebraicheskie_preobrazovaniya(int n, ArrayList<ArrayList<Integer>> f) {

        ArrayList<String> sf = minimize.sdnf(n, f);
        ArrayList<String> mindnf = new ArrayList<>();

        //

        return mindnf;
    }
    /*-------------------------------------------------*/
    //переводит функцию в строку
    public static ArrayList<String> f_to_string(int n, ArrayList<ArrayList<Integer>> f) {
        ArrayList<String> fs = new ArrayList<>();
        for (int i = 0; i < f.size(); i += 1) { // проход по всем строкам таблицы
            ArrayList<Integer> vns = f.get(i); // текущая строка
            if (vns.get(n) == 1) { //поиск минтернов
                ArrayList<String> part = new ArrayList<>();
                for (int j = 0; j < n; j += 1) { // только n столбцов переменных
                    part.add(String.valueOf(vns.get(j))); // '0' или '1'
                }
                fs.add(String.join("", part)); // разделитель — пустая строка
            }
        }
        return fs;
    }
    /*-------------------------------------------------*/
    //находит СДНФ в виде строки
    public static ArrayList<String> sdnf(int n, ArrayList<ArrayList<Integer>> f) {

        ArrayList<String> implicants = minimize.f_to_string(n, f); // импликанты в виде строк
        ArrayList<String> terms = new ArrayList<>(); // минтермы

        for (int k = 0; k < implicants.size(); k += 1) {

            String imp = implicants.get(k);
            String term = "";

            for (int j = 0; j < n; j += 1) {
                if (j > 0) {
                    term = term + " & "; // разделитель внутри минтерма
                }
                if (imp.charAt(j) == '0') {
                    term = term + "!x" + (j + 1); // переменная с отрицанием
                } else {
                    term = term +  "x" + (j + 1); // переменная без отрицания
                }
            }
            terms.add(term); // добавление минтерма в список
        }

        return terms;
    }
    /*-------------------------------------------------*/
    //проверяет, отличается ли термы ровно в одной и той же позиции (можно ли склеить)
    private static boolean can_merge(String a, String b) { // термы вида '0010'
        int diff = 0; // количество равных позиций в термах
        for (int i = 0; i < a.length(); i += 1) {
            char ca = a.charAt(i);
            char cb = b.charAt(i);
            if ((ca == '*') || (cb == '*')) {
                if (ca != cb) { // нельзя склеить
                    return false;
                }
                continue;
            }
            if (ca != cb) {
                diff += 1;
                if (diff > 1) { // если разных термов больше 1
                    return false;
                }
            }
        }
        return (diff == 1); // если ровно одно отличие - можно склеить
    }
    /*-------------------------------------------------*/
    // склеивает два терма
    private static String merge_term(String a, String b) { // термы вида '0110'
        StringBuilder sb = new StringBuilder();
        String merge = "";
        for (int i = 0; i < a.length(); i += 1) {
            if (a.charAt(i) == b.charAt(i)) {
                sb.append(a.charAt(i));
            }
            else {
                sb.append('*'); // бит, по которому была склейка
            }
        }
        merge = sb.toString();
        return merge;
    }
    /*-------------------------------------------------*/
    // проверяет, покрывает ли импликанта (с '*') минтерм (без '*')
    private static boolean covers(String implicant, String minterm) {
        for (int i = 0; i < implicant.length(); i += 1) {
            char p = implicant.charAt(i);
            if ((p != '*') && (p != minterm.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    /*-------------------------------------------------*/
    // считает количество '1' в терме
    private static int count_ones(String s) {
        int c = 0;
        for (int i = 0; i < s.length(); i += 1) {
            if (s.charAt(i) == '1') {
                c += 1;
            }
        }
        return c;
    }
    /*-------------------------------------------------*/
    // минимальное покрытие
    private static ArrayList<String> min_cover(ArrayList<String> implicant, ArrayList<String> minterms) {

        int k = minterms.size(); // число минтермов
        if (k == 0) {
            return new ArrayList<>();
        }

        // полезные импликанты (покрывают хоть один минтерм)
        ArrayList<String> useful = new ArrayList<>();
        for (int pi = 0; pi < implicant.size(); pi += 1) {
            String p = implicant.get(pi);
            for (int mi = 0; mi < minterms.size(); mi += 1) {
                if (covers(p, minterms.get(mi))) { // покрывает хотя бы один минтерм
                    useful.add(p);
                    break;
                }
            }
        }

        // для каждой импликанты — список индексов покрытых ею минтермов (таблица покрытия)
        ArrayList<ArrayList<Integer>> covers_idx = new ArrayList<>(); //индексы минтермов, покрытых i-той импликантой
        for (int ui = 0; ui < useful.size(); ui += 1) { // перебор полезных импликант
            String p = useful.get(ui); // текущая полезная импликанта
            ArrayList<Integer> idx = new ArrayList<>(); // список индексов минтермов, покрытых текущей полезной импликантой
            for (int j = 0; j < k; j += 1) {
                if (covers(p, minterms.get(j))) idx.add(j); // если покрывает минтерм - запомнить индекс
            }
            covers_idx.add(idx); // список индексов текущей импликанты
        }

        boolean[] covered = new boolean[k]; // все false — ничего не покрыто
        ArrayList<Integer> best = new ArrayList<>(); // лучший набор (минимальный по числу) индексов импликант

        search_cover(covered, k, covers_idx, new ArrayList<>(), best); // поиск минимальных индексов

        ArrayList<String> result = new ArrayList<>();
        for (int bi = 0; bi < best.size(); bi += 1) {
            result.add(useful.get(best.get(bi))); // добавить импликанту в минимальное покрытие
        }
        return result;
    }
    /*-------------------------------------------------*/
    // перебор вариантов покрытия (рекурсивный с отсечениями)
    public static void search_cover(boolean[] covered, int k, ArrayList<ArrayList<Integer>> covers_idx, ArrayList<Integer> cur, ArrayList<Integer> best) {

        // все ли минтермы покрыты
        boolean all_covered = true;
        for (int ci = 0; ci < covered.length; ci += 1) {
            if (!covered[ci]) { // если найден непокрытый минтерм
                all_covered = false;
                break;
            }
        }

        if (all_covered) { // если все покрыты
            if ((best.isEmpty()) || (cur.size() < best.size())) { // если текущий набор меньше лучшего
                best.clear(); // удалить старый лучший набор
                best.addAll(cur); // добавить текущий лучший как лучший
            }
            return;
        }
        if ((!best.isEmpty()) && (cur.size() >= best.size())) { // если текущий набор не меньше лучшего
            return;
        }

        // Находим первый непокрытый минтерм
        int bit = -1;
        for (int i = 0; i < k; i += 1) {
            if (!covered[i]) { // если найден непокрытый минтерм
                bit = i;
                break;
            }
        }
        if (bit == -1) { // если нет непокрытых наборов
            return;
        }

        // перебираем импликанты, покрывающие этот минтерм
        for (int i = 0; i < covers_idx.size(); i += 1) {
            ArrayList<Integer> list = covers_idx.get(i); // список минтермов, покрытых текущей импликантой

            boolean covers_bit = false; // покрывает ли текущая импликанта выбранный минтерм
            for (int li = 0; li < list.size(); li += 1) {
                if (list.get(li) == bit) { // если найден выбранный минтерм - значит покрывает
                    covers_bit = true;
                    break;
                }
            }
            if (!covers_bit) { // если не покрывает - переход к следующему
                continue;
            }

            // помечаем покрытые импликантой минтермы
            ArrayList<Integer> changed = new ArrayList<>();
            for (int li = 0; li < list.size(); li += 1) { // индексы покрытых минтермов
                int idx = list.get(li);
                if (!covered[idx]) { // если минтерм не покрыт
                    covered[idx] = true; // пометить как покрытый
                    changed.add(idx); // запомнить, что флаг был изменён
                }
            }

            cur.add(i); // дописать импликанту в текущий набор
            search_cover(covered, k, covers_idx, cur, best); // рекурсия с новым покрытием
            cur.remove(cur.size() - 1); // удалить текущую импликанту из текущего набора

            // откат
            for (int chi = 0; chi < changed.size(); chi += 1) { // перебор изменённых индексов
                covered[changed.get(chi)] = false; // сброс флага
            }
        }
    }
    /*-------------------------------------------------*/
    // простые импликанты методом Квайна (попарное склеивание всех термов)
    private static ArrayList<String> implikants_quine(int n, ArrayList<String> minterms) {
        ArrayList<String> current = new ArrayList<>();
        for (int i = 0; i < minterms.size(); i += 1) {
            if (!current.contains(minterms.get(i))) { // если терм ещё не добавлен (чтобы не было дубликатов)
                current.add(minterms.get(i)); // добавить терм в текущий уровень
            }
        }

        ArrayList<String> implikants = new ArrayList<>();

        while (!current.isEmpty()) { // пока склеивается
            boolean[] used = new boolean[current.size()]; // использовался ли текущий минтерм в склейке на данном уровне
            ArrayList<String> next = new ArrayList<>(); // следующий уровень

            for (int i = 0; i < current.size(); i += 1) {
                for (int j = i + 1; j < current.size(); j += 1) {
                    if (can_merge(current.get(i), current.get(j))) { // если термы можно склеить
                        String m = merge_term(current.get(i), current.get(j)); // склеить термы
                        if (!next.contains(m)) { // если полученного склейкой терма ещё нет
                            next.add(m); // то - добавить
                        }
                        used[i] = true; // пометить первый как склееный
                        used[j] = true; // пометить второй как склееный
                    }
                }
            }

            for (int i = 0; i < current.size(); i += 1) {
                if ((!used[i]) && (!implikants.contains(current.get(i)))) { // если терм ни с чем не склеился и не был добавлен
                    implikants.add(current.get(i)); // добавить его в простые импликанты
                }
            }

            current = next; //переход на следующий уровень
        }

        return implikants;
    }
    /*-------------------------------------------------*/
    // простые импликанты методом Мак-Класки (группировка по числу единиц)
    private static ArrayList<String> implikants_mccluskey(int n, ArrayList<String> minterms) {
        ArrayList<ArrayList<String>> groups = new ArrayList<>();
        for (int i = 0; i <= n; i += 1) {
            groups.add(new ArrayList<>());
        }

        for (int i = 0; i < minterms.size(); i += 1) { // разбиение на группы по количеству единиц
            String m = minterms.get(i);
            int cnt = count_ones(m); // количество единиц в текущем минтерме
            if (!groups.get(cnt).contains(m)) { // если ещё не в группе (чтобы не было дубликатов)
                groups.get(cnt).add(m); // то - добавить
            }
        }

        ArrayList<String> implikants = new ArrayList<>();

        while (true) {
            ArrayList<ArrayList<String>> next = new ArrayList<>(); // склейки
            for (int i = 0; i <= n; i += 1) {
                next.add(new ArrayList<>());
            }

            ArrayList<String> used = new ArrayList<>();
            boolean any = false; // была ли хотя бы одна склейка

            for (int w = 0; w < n; w += 1) { // соседние пары
                for (int i = 0; i < groups.get(w).size(); i += 1) {
                    for (int j = 0; j < groups.get(w + 1).size(); j += 1) {
                        String a = groups.get(w).get(i);
                        String b = groups.get(w + 1).get(j);
                        if (can_merge(a, b)) { // если можно склеить
                            any = true;
                            if (!used.contains(a)) {
                                used.add(a);
                            }
                            if (!used.contains(b)) {
                                used.add(b);
                            }
                            String merged = merge_term(a, b); // склееный терм
                            int ww = count_ones(merged); // единицы в терме
                            if (!next.get(ww).contains(merged)) {
                                next.get(ww).add(merged);
                            }
                        }
                    }
                }
            }

            for (int w = 0; w <= n; w += 1) {
                for (int i = 0; i < groups.get(w).size(); i += 1) {
                    String t = groups.get(w).get(i);
                    if ((!used.contains(t)) && (!implikants.contains(t))) { // если терм не склеился
                        implikants.add(t); //значит - простой терм
                    }
                }
            }

            if (!any) {
                break;
            }
            groups = next;
        }

        return implikants;
    }
    /*-------------------------------------------------*/
    // рекурсивно расширяет подкуб; visited — для уже обработанных.
    private static void expand_from_minterm(String subcube, int n, ArrayList<String> ones, ArrayList<String> zeros, ArrayList<String> maximal, ArrayList<String> visited) {

        if (visited.contains(subcube)) { // если уже обработан
            return;
        }
        visited.add(subcube);  // пометить как обработанный

        boolean expanded = false; // было ли хоть одно расширение

        for (int i = 0; i < n; i += 1) {
            if (subcube.charAt(i) != '*') { // переменная ещё фиксирована
                char[] arr = subcube.toCharArray(); // строка -> массив символов
                arr[i] = '*'; // освобождение i-ю переменной
                String bigger = new String(arr); // массив -> строка (подкуб больше)

                if (is_valid(bigger, ones, zeros)) {  // больший подкуб допустим?
                    expand_from_minterm(bigger, n, ones, zeros, maximal, visited);
                    expanded = true;  // значит, текущий не максимальный
                }
            }
        }

        if (!expanded && !maximal.contains(subcube)) { // ни одну переменную освободить нельзя
            maximal.add(subcube); // подкуб максимальный — добавляем
        }
    }
    /*-------------------------------------------------*/
    // допустимый подкуб: покрывает хотя бы одну единицу и ни одного нуля.
    private static boolean is_valid(String subcube, ArrayList<String> ones, ArrayList<String> zeros) {
        boolean covers_one = false; // покрывает ли хоть одну единицу
        for (int i = 0; i < ones.size(); i += 1) {
            if (covers(subcube, ones.get(i))) { // покрывает ли подкуб текущую единицу
                covers_one = true; // если да
                break; // хватит одной
            }
        }
        if (!covers_one) {
            return false; // ни одной единицы -> не группа
        }

        for (int i = 0; i < zeros.size(); i += 1) {
            if (covers(subcube, zeros.get(i))) { // покрывает ли подкуб текущий ноль
                return false;  // если да, то не группа
            }
        }
        return true;  // единицу покрывает, нулей нет, значит допустим
    }
    /*-------------------------------------------------*/
    // general строго общее specific: general содержит specific и не равен ему.
    private static boolean absorbs_strict(String general, String specific) {
        if (general.equals(specific)) {
            return false; // равные — не строгое поглощение
        }
        boolean more_general = false; // есть ли позиция, где general свободнее

        for (int i = 0; i < general.length(); i += 1) {
            char g = general.charAt(i);
            char s = specific.charAt(i);
            if (g != '*' && g != s) {
                return false; // фиксированный символ не совпал
            }
            if (g == '*' && s != '*') {
                more_general = true; // general свободнее в этой позиции
            }
        }

        return more_general; // строго общее, если есть хотя бы одна '*'
    }
    /*-------------------------------------------------*/
    // список нулей функции: все наборы, не вошедшие в ones
    // перебор — рекурсивный, по строкам '0'/'1'
    private static ArrayList<String> zeros_list(int n, ArrayList<String> ones) {

        ArrayList<String> zeros = new ArrayList<>(); // нули

        char[] arr = new char[n];  // буфер для текущего набора
        enumerate_binary_strings(0, arr, n, ones, zeros);  // рекурсивный перебор всех 2^n строк

        return zeros; // список нулевых наборов
    }
    /*-------------------------------------------------*/
    // рекурсивно перебирает все строки длины n из '0'/'1'.
    // на листе (pos == n) проверяет: если строки нет в ones — это ноль, добавить
    private static void enumerate_binary_strings(int pos, char[] arr, int n,
                                                 ArrayList<String> ones,
                                                 ArrayList<String> zeros) {

        if (pos == n) { // все позиции заполнены — строка готова
            String s = new String(arr); // массив символов -> строка
            if (!ones.contains(s)) { // если строки нет в единицах
                zeros.add(s); // значит, это ноль функции
            }
            return; // выход из рекурсии
        }

        arr[pos] = '0'; // вариант 1: в позицию pos ставится '0'
        enumerate_binary_strings(pos + 1, arr, n, ones, zeros); // рекурсия

        arr[pos] = '1'; // вариант 2: в позицию pos ставится '1'
        enumerate_binary_strings(pos + 1, arr, n, ones, zeros); // рекурсия
    }
    /*-------------------------------------------------*/
    // переводит список импликант (шаблоны с '0','1','*') в читаемые термы
    // пример: "*10*" -> "!x2 & x3"
    public static ArrayList<String> terms_to_strings(ArrayList<String> terms) {
        ArrayList<String> result = new ArrayList<>();
        for (int k = 0; k < terms.size(); k += 1) {
            String term = terms.get(k);
            StringBuilder sb = new StringBuilder();
            boolean first = true;

            for (int i = 0; i < term.length(); i += 1) {
                char c = term.charAt(i);
                if (c == '*') {
                    continue; // переменная не входит в терм
                }
                if (!first) {
                    sb.append(" & "); // разделитель литералов внутри терма
                }
                if (c == '0') {
                    sb.append("!x").append(i + 1); // отрицание
                } else {
                    sb.append("x").append(i + 1); // без отрицания
                }
                first = false;
            }

            if (sb.length() == 0) {
                sb.append("1"); // терм из всех '*' => константа 1
            }
            result.add(sb.toString());
        }
        return result;
    }
    /*-------------------------------------------------*/
    // собирает полную ДНФ-строку из списка термов через " + "
    // пример: ["x1", "!x3", "x4"] -> "x1 + !x3 + x4"
    public static String dnf_to_string(ArrayList<String> terms) {
        String dnfs = "";
        if ((terms == null) || (terms.isEmpty())) {
            return "0"; // тождественный ноль
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < terms.size(); i += 1) {
            if (i > 0) {
                sb.append(" + "); // разделитель термов
            }
            String t = terms.get(i);
            if (t.equals("0") || t.equals("1")) { // константы — без скобок
                sb.append(t);
            } else {
                sb.append("(").append(t).append(")"); // каждый терм в скобках
            }
        }
        dnfs = sb.toString();
        return dnfs;
    }
    /*-------------------------------------------------*/
}