package Noro;

import java.lang.Enum;
import java.lang.String;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Конкретное холодное оружие - двуручный топор
 * Наследуется от класса Холодное оружие
 * Содержит новые поля, реализует абстрактные методы
 */
public class TwoHandedAxe extends EdgedWeapon {
    //константы

    //поля класса
    private double mass_of_the_finial; //масса металлической головы топора (боевой части) в килограммах
    //методы класса
    /*---------------------------------------*/
    /**
     * Задаёт двуручному топору минимально возможные параметры (масса, длина, масса боевой головы)
     */
    public TwoHandedAxe() {
        super(Math.pow(10, -10), Math.pow(10, -10));
        mass_of_the_finial = Math.pow(10, -11);
    }
    /*---------------------------------------*/
    /**
     * Задаёт двуручному топору новые (переданные) параметры (масса, длина, масса боевой головы)
     * @param nweight новое значение массы
     * @param nlenght новое значение длины
     * @param nmass_of_the_finial новое значение массы боевой головы
     */
    public TwoHandedAxe(double nweight, double nlenght, double nmass_of_the_finial) {
        super(nweight, nlenght);
        set_mass_of_the_finial(nmass_of_the_finial);
    }
    /*---------------------------------------*/
    /**
     * Задаёт новое (переданное) значение полю mass_of_the_finial (масса боевой головы)
     * @param nmass_of_the_finial новое значение массы боевой головы
     * @return "1" - если удалось задать новое значение, "0" - если не удалось
     */
    public boolean set_mass_of_the_finial(double nmass_of_the_finial) {
        if (nmass_of_the_finial < 0.0) {
            //throw new IllegalArgumentException("Масса не может быть отрицательной!");
            return false;
        }
        else if (nmass_of_the_finial == 0.0) {
            //throw new IllegalArgumentException("Масса не может быть равной нулю!");
            return false;
        }
        else if (nmass_of_the_finial > get_weight()) {
            //throw new IllegalArgumentException("Масса боевой головы не может быть больше массы топора!");
            return false;
        }
        mass_of_the_finial = nmass_of_the_finial;
        return true;
    }
    /*-------------------------------------------------------*/
    /**
     * Возвращает значение поля mass_of_the_finial класса
     * @return массу боевой головы двуручного топора
     */
    public double get_mass_of_the_finial() {
        return mass_of_the_finial;
    }
    /*-------------------------------------------------------*/
    /**
     * Возвращает данные о содержимом полей и некоторых методов класса
     * @return строку, содержащую данные из класса
     */
    @Override
    public String toString() {
        String inf = "";

        inf = super.toString() +
                String.format("Масса боевой головы топора: %.4f кг\n" +
                        "Точка баланса (центр тяжести): %.4f м\n" +
                        "Момент инерции оружия (внутренний): %.4f кг*м^2\n" +
                        "Момент инерции при ударе (плечо): %.4f кг*м^2\n" +
                        "Кинетическая энергия: %.4f Дж\n" +
                        "Средняя сила удара (сила замаха): %.4f Н\n",
                        mass_of_the_finial,
                        balance_point(mass_of_the_finial),
                        intrinsic_moment_inertia(mass_of_the_finial),
                        moment_of_inertia(),
                        kinetic_energy(),
                        force_of_impact());

        return inf;
    }
    /*-------------------------------------------------------*/
    /**
     * Вычисляет силу удара (замаха) двуручного топора
     * @return значение силы удара
     */
    @Override
    public double force_of_impact() {
        double f = 0.0;
        double moment_of_inertia_weapon = moment_of_inertia();
        double t = oscillation_period();
        double r = get_lenght() + ARM_LENGTH;
        double v = ((2.0 * PI * r) / t);

        f = ((moment_of_inertia_weapon * Math.pow(v, 2.0)) / (2.0 * SWING_ANGLE * Math.pow(r, 3.0)));

        return f;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет кинетическую энергию двуручного топора при ударе
     * @return значение кинетической энергии
     */
    @Override
    public double kinetic_energy() {
        double ek = 0.0;

        ek = (get_weight() * Math.pow(SPEED_OF_IMPACT, 2.0)) / 2.0;

        return ek;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет момент инерции двуручного топора при ударе
     * @return значение момента инерции
     */
    @Override
    public double moment_of_inertia() {
        double i = 0.0;
        double io = intrinsic_moment_inertia(mass_of_the_finial);
        double d = balance_point(mass_of_the_finial);

        i = io + (get_weight() * Math.pow((ARM_LENGTH + d), 2.0));

        return i;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет точку баланса (центр тяжести) двуручного топора
     * @param mass_of_the_finial масса боевой головы
     * @return значение точки баланса
     */
    public double balance_point(double mass_of_the_finial) {
        double d = 0.0;

        d = get_lenght() * (mass_of_the_finial / get_weight());

        return d;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет внутренний момент инерции двуручного топора
     * @param mass_of_the_finial масса боевой головы
     * @return значение момента инерции
     */
    public double intrinsic_moment_inertia(double mass_of_the_finial) {
        double io = 0.0;
        double d = balance_point(mass_of_the_finial);
        double t = oscillation_period();

        double a = (4.0 * PI * d) / (Math.pow(t, 2.0));
        io = mass_of_the_finial * Math.pow(d, 2.0) * ((ACCELERATION_OF_GRAVITY / a) - 1.0);

        return io;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет период колебаний двуручного топора
     * @return значение периода колебаний
     */
    public double oscillation_period() {
        double t = 0.0;
        double d = balance_point(mass_of_the_finial);

        t = 2.0 * PI * Math.pow((d / ACCELERATION_OF_GRAVITY), 0.5);

        return t;
    }
    /*---------------------------------------*/
}