package Noro;

import java.lang.Enum;
import java.lang.String;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Промежуточный класс Холодное оружие
 * Наследуется от класса Оружие
 * Содержит новые поля, не реализует абстрактные методы
 */
public abstract class EdgedWeapon extends Weapon {
    //константы
    public static double SPEED_OF_IMPACT = 20.0; //среднестатистическая скорость замаха и удара (в метрах/секунду)
    public static double TIME_OF_IMPACT = 0.5; //среднестатистическое время замаха и удара (в секундах)
    public static double SWING_ANGLE = ((110.0 * PI) / 180.0); //среднестатистический угол замаха при ударе (в радианах)
    //поля класса
    private double lenght; //длина в метрах
    // методы класса
    /*---------------------------------------*/
    /**
     * Задаёт холодному оружию минимально возможные параметры (масса, длина)
     */
    public EdgedWeapon() {
        super(Math.pow(10, -10));
        lenght = Math.pow(10, -10);
    }
    /*---------------------------------------*/
    /**
     * Задаёт холодному оружию новые (переданные) параметры (масса, длина)
     * @param nweight новое значение массы
     * @param nlenght новое значение длины
     */
    public EdgedWeapon(double nweight, double nlenght) {
        super(nweight);
        set_lenght(nlenght);
    }
    /*---------------------------------------*/
    /**
     * Задаёт новое (переданное) значение полю lenght (длина)
     * @param nlenght новое значение длины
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
    /*-------------------------------------------------------*/
    /**
     * Возвращает значение поля lenght класса
     * @return длину холодного оружия
     */
    public double get_lenght() {
        return lenght;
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
                String.format("Длина оружия: %.4f м\n", lenght);

        return inf;
    }
    /*---------------------------------------*/
}