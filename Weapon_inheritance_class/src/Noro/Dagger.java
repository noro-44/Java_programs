package Noro;

import java.lang.Enum;
import java.lang.String;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Конкретное холодное оружие - кинжал
 * Наследуется от класса Холодное оружие
 * Не содержит новых полей, реализует абстрактные методы
 */
public class Dagger extends EdgedWeapon {
    //константы

    //поля класса

    //методы класса
    /*---------------------------------------*/
    /**
     * Задаёт кинжалу минимально возможные параметры (масса, длина)
     */
    public Dagger() {
        super(Math.pow(10, -10), Math.pow(10, -10));
     }
    /*---------------------------------------*/
    /**
     * Задаёт кинжалу новые (переданные) параметры (масса, длина)
     * @param nweight новое значение массы
     * @param nlenght новое значение длины
     */
    public Dagger(double nweight, double nlenght) {
        super(nweight, nlenght);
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
                String.format("Точка баланса (центр тяжести): %.4f м\n" +
                                "Момент инерции оружия (внутренний): %.4f кг*м^2\n" +
                                "Момент инерции при ударе (плечо): %.4f кг*м^2\n" +
                                "Кинетическая энергия: %.4f Дж\n" +
                                "Средняя сила удара (сила замаха): %.4f Н\n",
                        balance_point(),
                        intrinsic_moment_inertia(),
                        moment_of_inertia(),
                        kinetic_energy(),
                        force_of_impact());

        return inf;
    }
    /*-------------------------------------------------------*/
    /**
     * Вычисляет силу удара (замаха) кинжала
     * @return значение силы удара
     */
    @Override
    public double force_of_impact() { 
        double f = 0.0;
        double moment_of_inertia_weapon = moment_of_inertia();
        double r = get_lenght() + ARM_LENGTH;

        f = ((moment_of_inertia_weapon + MOMENT_OF_INERTIA_OF_THE_ARM) * Math.pow(SPEED_OF_IMPACT, 2.0)) / (2.0 * SWING_ANGLE * Math.pow(r, 3.0));

        return f;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет кинетическую энергию кинжала при ударе
     * @return значение кинетической энергии
     */
    @Override
    public double kinetic_energy() {
        double ek = 0.0;
        double moment_of_inertia_weapon = intrinsic_moment_inertia();

        ek = (0.5 * (moment_of_inertia_weapon + MOMENT_OF_INERTIA_OF_THE_ARM) * Math.pow(SPEED_OF_IMPACT / (ARM_LENGTH + get_lenght()), 2.0));

        return ek;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет момент инерции кинжала при ударе (замахе)
     * @return
     */
    @Override
    public double moment_of_inertia() {
        double i = 0.0;
        double io = intrinsic_moment_inertia();
        double d = balance_point();

        i = io + get_weight() * Math.pow((ARM_LENGTH + d), 2.0);

        return i;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет точку баланса (центр тяжести) кинжала
     * @return значение точки баланса
     */
    public double balance_point() {
        double d = 0.0;

        d = get_lenght() / 2.0;

        return d;
    }
    /*---------------------------------------*/
    /**
     * Вычисляет внутренний момент инерции кинжала
     * @return значение момента инерции
     */
    public double intrinsic_moment_inertia() {
        double io = 0.0;
        double d = balance_point();

        io = (1.0 / 12.0) * (get_weight() * Math.pow(get_lenght(), 2.0));

        return io;
    }
    /*---------------------------------------*/
}