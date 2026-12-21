package Noro;

import java.lang.Enum;
import java.lang.String;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Абстрактный базовый класс для всех оружий
 * Содержит общие поля и абстрактные методы, которые переопределят наследники
 * Создать объект напрямую нельзя, т.к. часть методов неопределена (создавать можно только наследников)
 */
public abstract class Weapon {
    //константы
    public static double ACCELERATION_OF_GRAVITY = 9.80665; //ускорение свободного падения
    public static double PI = 3.1415926535; //число ПИ
    public static double ARM_LENGTH = 0.7275; //средняя длина руки человека от плеча до пальцев (в метрах)
    public static double ARM_WEIGTH = 4.0; //средняя масса руки человека от плеча до пальцев (в килограммах)
    public static double MOMENT_OF_INERTIA_OF_THE_ARM = ((1.0 / 3.0) * ARM_WEIGTH * Math.pow(ARM_LENGTH, 2.0)); //момент инерции руки
    //поля класса
    private double weight; //масса в кг
    public ArrayList<String> material; //список материалов
                                       // (public - т. к. сложно обработать допустимые значения)
    //методы класса
    /*---------------------------------------*/
    /**
     * Задаёт оружию минимально возможные параметры (масса)
     */
    public Weapon() {
        weight = Math.pow(10, -10);
    }
    /*---------------------------------------*/
    /**
     * Задаёт оружию новые (переданные) параметры (масса)
     * @param nweight новое значение массы
     */
    public Weapon(double nweight) {
        set_weight(nweight);
    }
    /*---------------------------------------*/
    /**
     * Задаёт новое (переданное) значение полю weight (масса)
     * @param nweight новое значение массы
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
    /*-------------------------------------------------------*/
    /**
     * Возвращает значение поля weight класса
     * @return массу оружия
     */
    public double get_weight() {
        return weight;
    }
    /*-------------------------------------------------------*/
    /**
     * Возвращает данные о содержимом полей и некоторых методов класса
     * @return строку, содержащую данные из класса
     */
    @Override
    public String toString() {
        String inf = "";

        inf = String.format("Масса оружия: %.4f кг\n" +
                "Материалы, из которых состоит оружие: %s\n",
                weight, material);

        return inf;
    }
    /*-------------------------------------------------------*/
    /**
     * Вычисляет кинетическую энергию оружия при атаке (ударе/выстреле)
     * @return значение кинетической энергии оружия
     */
    public abstract double kinetic_energy();
    /*-------------------------------------------------------*/
    /**
     * Вычисляет момент инерции оружия при атаке (ударе/выстреле)
     * @return значение момента инерции
     */
    public abstract double moment_of_inertia();
    /*-------------------------------------------------------*/
    /**
     * Вычисляет силу удара (замаха/полёта снаряда) оружия
     * @return значение силы удара
     */
    public abstract double force_of_impact();
    /*-------------------------------------------------------*/
}