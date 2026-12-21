package Noro;

import java.lang.Enum;
import java.lang.String;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Класс Снаряд
 * Используется классом Арбалеты
 * Содержит собственные поля и методы
 */
public class Projectile {
    //константы
    public static double PI = 3.1415926535; //число ПИ
    //поля класса
    private double weight; //масса снаряда в килограммах
    private double lenght; //длина снаряда в метрах
    private double diameter; //диаметр снаряда в метрах
    // методы класса
    /*---------------------------------------*/
    /**
     * Задаёт снаряду минимально возможные параметры (масса, длина, диаметр)
     */
    public Projectile() {
        weight = Math.pow(10, -10);
        lenght = Math.pow(10, -10);
        diameter = Math.pow(10, -10);
    }
    /*---------------------------------------*/
    /**
     * Задаёт снаряду новые (переданные) параметры (масса, длина, диаметр)
     * @param nweight новое значение массы
     * @param nlenght новое значение длины
     * @param ndiameter новое значение диаметра
     */
    public Projectile(double nweight, double nlenght, double ndiameter) {
        set_weight(nweight);
        set_lenght(nlenght);
        set_diameter(ndiameter);
    }
    /*---------------------------------------*/
    /**
     * Задаёт новое (переданное) значение полю weight (масса)
     * @param nweight новое значение массы снаряда
     * @return "1" - если удалось задать новое значение, "0" - если не удалось
     */
    public boolean set_weight(double nweight) {
        if (nweight < 0.0) {
            //throw new IllegalArgumentException("Масса не может быть отрицательной!");
            return false;
        }
        else if (nweight == 0.0) {
            //throw new IllegalArgumentException("Масса не может быть равной нулю!");
            return false;
        }
        weight = nweight;
        return true;
    }
    /*---------------------------------------*/
    /**
     * Задаёт новое (переданное) значение полю lenght (длина)
     * @param nlenght новое значение длины снаряда
     * @return "1" - если удалось задать новое значение, "0" - если не удалось
     */
    public boolean set_lenght(double nlenght) {
        if (nlenght < 0.0) {
            //throw new IllegalArgumentException("Длина не может быть отрицательной!");
            return false;
        }
        else if (nlenght == 0.0) {
            //throw new IllegalArgumentException("Длина не может быть равной нулю!");
            return false;
        }
        lenght = nlenght;
        return true;
    }
    /*---------------------------------------*/
    /**
     * Задаёт новое (переданное) значение полю diameter (диаметр
     * @param ndiameter новое значение диаметра снаряда
     * @return "1" - если удалось задать новое значение, "0" - если не удалось
     */
    public boolean set_diameter(double ndiameter) {
        if (ndiameter < 0.0) {
            //throw new IllegalArgumentException("Диаметр не может быть отрицательной!");
            return false;
        }
        else if (ndiameter == 0.0) {
            //throw new IllegalArgumentException("Диаметр не может быть равной нулю!");
            return false;
        }
        diameter = ndiameter;
        return true;
    }
    /*---------------------------------------*/
    /**
     * Возвращает значение поля weight класса
     * @return масса снаряда
     */
    public double get_weight() {
        return weight;
    }
    /*---------------------------------------*/
    /**
     * Возвращает значение поля lenght класса
     * @return длина снаряда
     */
    public double get_lenght() {
        return lenght;
    }
    /*---------------------------------------*/
    /**
     * Возвращает значение поля diameter класса
     * @return диаметр снаряда
     */
    public double get_diameter() {
        return diameter;
    }
    /*---------------------------------------*/
    /**
     * Возвращает данные о содержимом полей и некоторых методов класса
     * @return строку, содержащую данные из класса
     */
    @Override
    public String toString() {
        String inf = "";

        inf = String.format("Масса снаряда: %.4f кг\n" +
                "Длина снаряда: %.4f м\n" +
                "Диаметр снаряда: %.4f м\n" +
                "Площадь поперечного сечения: %.4f м^2\n" +
                "Момент инерции снаряда: %.4f кг*м^2\n",
                weight, lenght, diameter,
                cross_section_area(),
                moment_of_inertia());

        return inf;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет момент инерции снаряда при выстреле
     * @return значение момента инерции
     */
    public double moment_of_inertia() {
        double i = 0.0;

        i = (weight * Math.pow(lenght, 2.0)) / 12.0;

        return i;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет площадь поперечного сечения снаряда
     * @return значение площади поперечного сечения
     */
    public double cross_section_area() {
        double s = 0.0;

        s = (PI * Math.pow(diameter, 2.0)) / 4.0;

        return s;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет кинетическую энергию снаряда при выстреле
     * @param velocity скорость полёта снаряда
     * @return значение кинетической энергии
     */
    public double kinetic_energy(double velocity) {
        double v = 0.0;

        v = 0.5 * weight * Math.pow(velocity, 2.0);

        return v;
    }
    /*---------------------------------------*/
}