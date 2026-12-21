package Noro;

import java.lang.Enum;
import java.lang.String;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {


        //проверки конструктора без парамтров
        assert((Math.abs(new BlackHole().get_weight() - 1e-8)) <= 1e-13): "er";
        assert(new BlackHole().get_electric_charge() == 0.0): "er";
        assert(new BlackHole().get_angular_moment() == 0.0): "er";

        //проверки конструктора с параметрами
        assert((Math.abs(new BlackHole(3.9, 2.6, 0.1).get_weight() - 3.9)) <= 1e-13): "er";
        assert((Math.abs(new BlackHole(3.9, 2.6, 0.1).get_electric_charge() - 2.6)) <= 1e-13): "er";
        assert((Math.abs(new BlackHole(3.9, 2.6, 0.1).get_angular_moment() - 0.1)) <= 1e-13): "er";

        //проверки геттеров
        assert((Math.abs(new BlackHole(4.5, -1.0, 7.7).get_weight() - 4.5)) <= 1e-13): "er";
        assert(new BlackHole(4.5, -1.0, 7.7).get_electric_charge() == -1.0): "er";
        assert(new BlackHole(4.5, -1.0, 7.7).get_angular_moment() == 7.7): "er";

        //проверки сеттеров
        //assert((Math.abs((new BlackHole(3.9, 2.6, 0.1) {{set_weight(6.4);}}).get_weight()) - 6.4) <= 1e-13): "er";
        //assert((Math.abs((new BlackHole(3.9, 2.6, 0.1) {{set_weight(-5.1);}}).get_weight())) == IllegalArgumentException): "er";
        assert((Math.abs((new BlackHole(3.9, 2.6, 0.1) {{set_weight(6.4);}}).get_weight() - 6.4)) <= 1e-13): "er";
        //вариация:
        //assert((new BlackHole(3.9, 2.6, 0.1).set_weight(6.4)) == true): "er";
        assert((new BlackHole(3.9, 2.6, 0.1).set_weight(-5.1)) == false): "er";
        assert((new BlackHole(3.9, 2.6, 0.1).set_weight(0.0)) == false): "er";

        //тип чёрной дыры
        assert(new BlackHole(4.3, 0.0, 0.0).type_of_black_hole(0.0, 0.0) == TypeBlackHole.SCHWARZSHILD): "er";
        assert(new BlackHole(4.3, 0.0, 1.1).type_of_black_hole(0.0, 1.1) == TypeBlackHole.KERR): "er";
        assert(new BlackHole(4.3, 2.6, 0.0).type_of_black_hole(2.6, 0.0) == TypeBlackHole.REISSNER_NORDSTROM): "er";
        assert(new BlackHole(4.3, 2.6, 1.1).type_of_black_hole(2.6, 1.1) == TypeBlackHole.KERR_NEWMAN): "er";

        //количество горизонтов
        assert(new BlackHole(4.3, 0.0, 0.0).count_of_horizon(4.3, 0.0) == 1): "er";
        assert(new BlackHole(4.3, 0.0, 0.1).count_of_horizon(4.3, 0.0) == 2): "er";
        assert(new BlackHole(4.3, 1.0, 0.0).count_of_horizon(4.3, 1.1) == 2): "er";
        assert(new BlackHole(4.3, 1.0, 0.1).count_of_horizon(4.3, 1.1) == 2): "er";

        //радиус внешний (Шварцшильда)
        assert(Math.abs(new BlackHole(2 * Math.pow(10, 31), 1.76 * Math.pow(10, 43), 1.72 * Math.pow(10, 20)).Schwarzschild_radius() - 0.0) <= 1e-3) : "er";
        assert(Math.abs(new BlackHole(4.22 * Math.pow(10, 31), 0.0, 3.95 * Math.pow(10, 44)).Schwarzschild_radius() - 34034.1961) <= 1e-3): "er";
        assert(Math.abs(new BlackHole(1.99 * Math.pow(10, 31), 8.57 * Math.pow(10, 20), 0.0).Schwarzschild_radius() - 27578.4363) <= 1e-3): "er";
        assert(Math.abs(new BlackHole(1.99 * Math.pow(10, 31), 0.0, 0.0).Schwarzschild_radius() - 29556.1179) <= 1e-3): "er";

        //радиус внутренний (Коши)
        assert(Math.abs(new BlackHole(2 * Math.pow(10, 31), 1.76 * Math.pow(10, 43), 1.72 * Math.pow(10, 20)).Cauchy_horizon() - 0.0) <= 1e-3) : "er";
        assert(Math.abs(new BlackHole(4.22 * Math.pow(10, 31), 0.0, 3.95 * Math.pow(10, 44)).Cauchy_horizon() - 28642.60) <= 1e-3): "er";
        assert(Math.abs(new BlackHole(1.99 * Math.pow(10, 31), 8.57 * Math.pow(10, 20), 0.0).Cauchy_horizon() - 1977.6816) <= 1e-3): "er";
        assert(Math.abs(new BlackHole(1.99 * Math.pow(10, 31), 0.0, 0.0).Cauchy_horizon() - 0.0) <= 1e-3): "er";


        Locale lc = new Locale("ru", "RU");
        Random rand = new Random();

        BlackHole woid = new BlackHole(); //пустая ссылка (объект без параметров)
        BlackHole M87 = new BlackHole((1.29 * Math.pow(10, 40.0)), 0.0, (3.0 * Math.pow(10, 61))); //ссылка на класс (объект с параметрами
        int n = 10;
        BlackHole[] BH1 = new BlackHole[n];//ccskrb
        ArrayList<BlackHole> BH2 = new ArrayList<BlackHole>(n); //

        for (int i = 0; i < n; i += 1) {
            BH1[i] = new BlackHole((100 + rand.nextDouble() * (1100 - 100)), (100 + rand.nextDouble() * (1100 - 100)), (100 + rand.nextDouble() * (1100 - 100)));
        }

        for (int j = 0; j < n; j += 1) {
            BH2.add(new BlackHole((100 + rand.nextDouble() * (1100 - 100)), (100 + rand.nextDouble() * (1100 - 100)), (100 + rand.nextDouble() * (1100 - 100))));
        }

        //System.out.printf("Тип чёрной дыры: %s\n", M87.type_of_black_hole(M87.electric_charge, M87.angular_moment).getMessage());
        //System.out.printf("Количесво горизонтов: %d\n", M87.count_of_horizon(M87.get_weight(), M87.electric_charge));
        //System.out.printf("Радиус горизонта событий (внешний радиус): %.4f\n", M87.Schwarzschild_radius());
        //System.out.printf("Внутренний радиус (при наличии): %.4f\n", M87.Cauchy_horizon());
        //System.out.printf("Тип сингулярности: %s\n", M87.type_of_singularity(M87.get_weight(), M87.electric_charge).getMessage());
        //System.out.printf("Предел статичности: %.4f\n", M87.limit_of_staticity(M87.get_weight(), M87.electric_charge));
        //System.out.printf("Поверхностная гравитация: %.4f\n", M87.surface_gravity(M87.get_weight()));
        //System.out.printf("Площадь горизонта: %.4f\n", M87.area_of_horizon());
        //System.out.printf("Температура Хокинга: %.4f\n", M87.Hawking_temperature(M87.get_weight()));
        //System.out.printf("Энтропия: %.4f\n", M87.entropy());
        //System.out.printf("Угловая скорость: %.4f\n", M87.angular_velocity_of_horizon());
        //System.out.printf("Безразмерный спин: %.4f\n", M87.dimensionless_spin(M87.get_weight(), M87.angular_moment));
        //System.out.printf("Метрика (решение уравнений Эйнштейна): %s\n", M87.metrics().getMessage());

        System.out.println(M87.AllToString());
    }
}
