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

        //

        return mindnf;
    }
    /*-------------------------------------------------*/
    public static ArrayList<String> Mak_Klasska(int n, ArrayList<ArrayList<Integer>> f) {

        ArrayList<String> sf = minimize.sdnf(n, f);
        ArrayList<String> mindnf = new ArrayList<>();

        //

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
    public static ArrayList<String> karty_Karno(int n, ArrayList<ArrayList<Integer>> f) {

        ArrayList<String> sf = minimize.sdnf(n, f);
        ArrayList<String> mindnf = new ArrayList<>();

        //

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
    //perevodit funktsiyu v stroku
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
    //nahodit sdnf v vide stroki
    public static ArrayList<String> sdnf(int n, ArrayList<ArrayList<Integer>> f) {

        ArrayList<String> implicants = minimize.f_to_string(n, f); // импликанты в виде строк
        ArrayList<String> terms = new ArrayList<>(); //минтерны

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
    //proveryaet, otlichayutsya li termy rovno v odnoy i toy zhe pozitsii (mozhno li skleit)
    private static boolean can_merge(String a, String b) { //termy vida '0010'
        int diff = 0; //kolichestvo raznyh pozitsiy v termah
        for (int i = 0; i < a.length(); i += 1) {
            char ca = a.charAt(i);
            char cb = b.charAt(i);
            if ((ca == '*') || (cb == '*')) {
                if (ca != cb) {
                    return false;
                }
                continue;
            }
            if (ca != cb) {
                diff += 1;
                if (diff > 1) { //esli razhyh bolshe 1
                    return false;
                }
            }
        }
        return true;
    }
    /*-------------------------------------------------*/
    //skleivaet dva terma
    private static String merge_term(String a, String b) { //termy vida '0110'
        StringBuilder sb = new StringBuilder();
        String merge = "";
        for (int i = 0; i < a.length(); i += 1) {
            if (a.charAt(i) == b.charAt(i)) {
                sb.append(a.charAt(i));
            }
            else {
                sb.append('*');
            }
        }
        merge = sb.toString();
        return merge;
    }
    /*-------------------------------------------------*/
    //proveryaet, pokryvaet li implikanta (s '*') minterm (bez '*')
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
    //schitaet kolichestvo '1' v terme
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
    //minimalnoe pokrytie
    private static ArrayList<String> min_cover(ArrayList<String> implicant, ArrayList<String> minterms) {

        int k = minterms.size(); //chislo mintermov
        if (k == 0) {
            return new ArrayList<>();
        }

        // Полезные импликанты (покрывают хоть один минтерм)
        ArrayList<String> useful = new ArrayList<>();
        for (int pi = 0; pi < implicant.size(); pi += 1) {
            String p = implicant.get(pi);
            for (int mi = 0; mi < minterms.size(); mi += 1) {
                if (covers(p, minterms.get(mi))) { //pokryvaet hotya by odin minterm
                    useful.add(p); //znachit - poleznyy
                    break;
                }
            }
        }

        // Для каждой импликанты — список индексов покрытых ею минтермов (tablitsa pokrytiya)
        ArrayList<ArrayList<Integer>> covers_idx = new ArrayList<>(); //indeksy mintermov, pokrytyh i-toy implikantoy
        for (int ui = 0; ui < useful.size(); ui += 1) { //perebor poleznyh implikant
            String p = useful.get(ui); //tekushchaya poleznaya implikanta
            ArrayList<Integer> idx = new ArrayList<>(); //spisok indeksov mintermov, pokrytyh tekushchey poleznoy implikantoy
            for (int j = 0; j < k; j += 1) {
                if (covers(p, minterms.get(j))) idx.add(j); //esli pokryvaet minterm - zapomnit indeks
            }
            covers_idx.add(idx); //spisok indeksov tekushchey implikanty
        }

        boolean[] covered = new boolean[k];          // все false — ничего не покрыто
        ArrayList<Integer> best = new ArrayList<>(); // лучший набор (minimalnyy po chislu) индексов импликант

        search_cover(covered, k, covers_idx, new ArrayList<>(), best); //poisk minimalnyh indeksov

        ArrayList<String> result = new ArrayList<>();
        for (int bi = 0; bi < best.size(); bi += 1) {
            result.add(useful.get(best.get(bi))); //dobavit implikantu v minimalnoe pokrytie
        }
        return result;
    }
    /*-------------------------------------------------*/
    //perebor variantov pokrytiya (rekursivnyy)
    public static void search_cover(boolean[] covered, int k, ArrayList<ArrayList<Integer>> covers_idx, ArrayList<Integer> cur, ArrayList<Integer> best) {

        // Все ли минтермы покрыты?
        boolean all_covered = true;
        for (int ci = 0; ci < covered.length; ci += 1) {
            if (!covered[ci]) { //esli nayden nepokrytyy minterm
                all_covered = false;
                break;
            }
        }

        if (all_covered) { //esli vse pokryty
            if ((best.isEmpty()) || (cur.size() < best.size())) { //esli tekushchiy nabor menshe luchshego
                best.clear(); //udalit staryy luchshyy nabor
                best.addAll(cur); //dobavit tekushchiy luchshyy kak luchshyy
            }
            return;
        }
        if ((!best.isEmpty()) && (cur.size() >= best.size())) { //esli tekushchiy nabor ne menshe luchshego
            return;
        }

        // Находим первый непокрытый минтерм
        int bit = -1;
        for (int i = 0; i < k; i += 1) {
            if (!covered[i]) { //esli nayden nepokrytyy minterm
                bit = i;
                break;
            }
        }
        if (bit == -1) { //esli net nepokrytyh naborov
            return;
        }

        // Перебираем импликанты, покрывающие этот минтерм
        for (int i = 0; i < covers_idx.size(); i += 1) {
            ArrayList<Integer> list = covers_idx.get(i); //spisok mintermov, pokrytyh tekushchey implikantoy

            boolean covers_bit = false; //pokryvaet li tekushchaya implikanta vybrannyy minterm
            for (int li = 0; li < list.size(); li += 1) {
                if (list.get(li) == bit) { //esli nayden vybrannyy minterm - znachit pokryvaet
                    covers_bit = true;
                    break;
                }
            }
            if (!covers_bit) { //esli ne pokryvaet - perehod k sledushchemu
                continue;
            }

            // Помечаем покрытые импликантой минтермы
            ArrayList<Integer> changed = new ArrayList<>();
            for (int li = 0; li < list.size(); li += 1) { //indeksy pokrytyh mintermov
                int idx = list.get(li);
                if (!covered[idx]) { //esli minterm ne pokryt
                    covered[idx] = true; //pometit kak pokrytyy
                    changed.add(idx); //zapomnit, chto flag byl izmenyon
                }
            }

            cur.add(i); //dobavit implikantu v tekushchiy nabor
            search_cover(covered, k, covers_idx, cur, best); //rekursiya s novym pokrytyem
            cur.remove(cur.size() - 1); //udalit tekushchuyu implikantu iz tekushchego nabora

            // Откат
            for (int chi = 0; chi < changed.size(); chi += 1) { //perebor izmenyonnyh indeksov
                covered[changed.get(chi)] = false; //sbros flaga
            }
        }
    }
    /*-------------------------------------------------*/
}