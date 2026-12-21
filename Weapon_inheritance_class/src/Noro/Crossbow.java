package Noro;

import java.lang.Enum;
import java.lang.String;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Конкретное оружие - Абралеты
 * Наследуется от класса Оружие, использует в качестве поля объекты класса Снаряд
 * Содержит новые поля, реализует абстрактные методы
 */
public class Crossbow extends Weapon {
    //константы
    public static double EFFICIENCY = 0.7; //средний КПД арбалета (доля энергии, ушедшая болту)
    public static double PENETRATION_DEPTH = 0.1; //средняя глубина проникания болта в цель (в метрах)
    public static double IMPACT_TIME = 0.005; //среднее время торможения болта в цели (в секундах)
    //поля класса
    private double draw_force; //сила натяжения тетивы в ньютонах
    private double draw_lenght; //длина тетивы в метрах
    private double stock_lenght; //длина ложа в метрах
    private Projectile bolt; //снаряд (болт)
    // методы класса
    /*---------------------------------------*/
    /**
     * Задаёт арбалету минимально возможные параметры (масса, сила натяжения тетивы, длина тетивы, длина ложа, снаряд)
     */
    public Crossbow() {
        super();
        draw_force = Math.pow(10, -10);
        draw_lenght = Math.pow(10, -10);
        stock_lenght = Math.pow(10, -10);
        bolt = new Projectile();
    }
    /*---------------------------------------*/
    /**
     * Задаёт арбалету новые (переданные) параметры (масса, сила натяжения тетивы, длина тетивы, длина ложа)
     * @param nweight новое значение массы
     * @param ndraw_force новое значение силы натяжения тетивы
     * @param ndraw_lenght новое значение длины тетивы
     * @param stock_lenght новое значение длины ложа
     * @param nbolt новое значение снаряда
     */
    public Crossbow(double nweight, double ndraw_force, double ndraw_lenght, double stock_lenght, Projectile nbolt) {
        super(nweight);
        set_draw_force(ndraw_force);
        set_draw_lenght(ndraw_lenght);
        set_stock_lenght(stock_lenght);
        set_bolt(nbolt);
    }
    /*---------------------------------------*/
    /**
     * Задаёт новое (переданное) значение полю draw_force (сила натяжения тетивы)
     * @param ndraw_force новое значение силы натяжения тетивы арбалета
     * @return "1" - если удалось задать новое значение, "0" - если не удалось
     */
    public boolean set_draw_force(double ndraw_force) {
        if (ndraw_force < 0.0) {
            //throw new IllegalArgumentException("Сила натяжения sне может быть отрицательной!");
            return false;
        }
        else if (ndraw_force == 0.0) {
            //throw new IllegalArgumentException("Сила натяжения не может быть равной нулю!");
            return false;
        }
        draw_force = ndraw_force;
        return true;
    }
    /*---------------------------------------*/
    /**
     * Задаёт новое (переданное) значение полю draw_lenght (длина тетивы)
     * @param ndraw_lenght новое значение длины тетивы арбалета
     * @return "1" - если удалось задать новое значение, "0" - если не удалось
     */
    public boolean set_draw_lenght(double ndraw_lenght) {
        if (ndraw_lenght < 0.0) {
            //throw new IllegalArgumentException("Длина не может быть отрицательной!");
            return false;
        }
        else if (ndraw_lenght == 0.0) {
            //throw new IllegalArgumentException("Длина не может быть равной нулю!");
            return false;
        }
        draw_lenght = ndraw_lenght;
        return true;
    }
    /*---------------------------------------*/
    /**
     * Задаёт новое (переданное) значение полю stock_lenght (длина ложа)
     * @param nstock_lenght новое значение длины ложа арбалета
     * @return "1" - если удалось задать новое значение, "0" - если не удалось
     */
    public boolean set_stock_lenght(double nstock_lenght) {
        if (nstock_lenght < 0.0) {
            //throw new IllegalArgumentException("Длина не может быть отрицательной!");
            return false;
        }
        else if (nstock_lenght == 0.0) {
            //throw new IllegalArgumentException("Длина не может быть равной нулю!");
            return false;
        }
        stock_lenght = nstock_lenght;
        return true;
    }
    /*---------------------------------------*/
    /**
     * Задаёт новое (переданное) значение полю bolt (снаряд)
     * @param nbolt новое значение снаряда арбалета
     * @return "1" - если удалось задать новое значение, "0" - если не удалось
     */
    public boolean set_bolt(Projectile nbolt) {
        if (nbolt == null) {
            //throw new IllegalArgumentException("Ссылка на объект не может быть пустой!");
            return false;
        }
        bolt = nbolt;
        return true;
    }
    /*---------------------------------------*/
    /**
     * Возвращает значение поля draw_force класса
     * @return силу натяжения тетивы арбалета
     */
    public double get_draw_force() {
        return draw_force;
    }
    /*---------------------------------------*/
    /**
     * Возвращает значение поля draw_lenght класса
     * @return длину тетивы арбалета
     */
    public double get_draw_lenght() {
        return draw_lenght;
    }
    /*---------------------------------------*/
    /**
     * Возвращает значение поля stock_lenght класса
     * @return длину ложа арбалета
     */
    public double get_stock_lenght() {
        return stock_lenght;
    }
    /*---------------------------------------*/
    /**
     * Возвращает значение поля bolt класса
     * @return снаряд арбалета
     */
    public Projectile get_bolt() {
        return bolt;
    }
    /*---------------------------------------*/
    /**
     * Возвращает данные о содержимом полей и некоторых методов класса
     * @return строку, содержащую данные из класса
     */
    @Override
    public String toString() {
        String inf = "";

        inf = super.toString() +
                String.format("Сила натяжения тетивы арбалета: %.4f Н\n" +
                                "Длина тетивы арбалета: %.4f м\n" +
                                "Длина ложа арбалета: %.4f м\n" +
                                "Снаряд: болт\n",
                        draw_force, draw_lenght, stock_lenght) +
                bolt.toString() +
                String.format("Скорость снаряда: %.4f м/с\n" +
                                "Кинетическая энергия снаряда: %.4f Дж\n" +
                                "Энергия натяжения тетивы: %.4f Дж\n" +
                                "Кинетическая энергия арбалета: %.4f Дж\n" +
                                "Момент инерции арбалета: %.4f кг*м^2\n" +
                                "Сила удара (сила полёта снаряда): %.4f Н\n",
                        bolt_velocity(),
                        bolt.kinetic_energy(bolt_velocity()),
                        stored_energy(),
                        kinetic_energy(),
                        moment_of_inertia(),
                        force_of_impact());

        return inf;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет энергию натяжения тетивы арбалета
     * @return значение энергии натяжения
     */
    public double stored_energy() {
        double e = 0.0;

        e = 0.5 * draw_lenght * draw_force;

        return e;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет скорость снаряда при выстреле из арбалета
     * @return значение скорости снаряда
     */
    public double bolt_velocity() {
        double v = 0.0;

        v = Math.pow((2.0 * stored_energy() * EFFICIENCY) / bolt.get_weight(), 0.5);

        return v;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет кинетическую энергию арбалета при выстреле
     * @return значение кинетической энергии
     */
    @Override
    public double kinetic_energy() {
        double ek = 0.0;
        double v = bolt_velocity();

        ek = bolt.kinetic_energy(v);

        return ek;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет момент инерции арбалета при выстреле
     * @return значение момента инерции
     */
    @Override
    public double moment_of_inertia() {
        double i = 0.0;
        double i_stock = (get_weight() * Math.pow(stock_lenght, 2.0)) / 12.0;
        double d = (ARM_LENGTH + stock_lenght) / 2.0;

        i = i_stock + (get_weight() * Math.pow(d, 2.0));

        return i;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет силу удара (выстрела) арбалета
     * @return значение силы удара
     */
    @Override
    public double force_of_impact() {
        double f = 0.0;
        double v = bolt_velocity();

        f = (bolt.get_weight() * v) / IMPACT_TIME;

        return f;
    }
    /*---------------------------------------*/
}