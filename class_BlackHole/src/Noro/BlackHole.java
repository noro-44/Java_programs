package Noro;

import java.lang.Enum;
import java.lang.String;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;

/*===============================================================================*/
/**
 *
 */
public class BlackHole {
    //константы
    static double GRAVITATIONAL_CONSTANT = 6.67430 * Math.pow(10, -11); //
    static double SPEED_OF_LIGHT = 299792458.0; //метры/секунду
    static double PI = 3.1415926535; //число ПИ
    static double ELECTRIC_CONSTANT = 8.8541878 * Math.pow(10, -12); //
    static double BOLTZMANN_CONSTANT = 1.380649 * Math.pow(10, -23); //
    static double REDUCED_PLANCK_CONSTANT = 1.054572 * Math.pow(10, -34); //
    //поля класса
    private double weight; //масса (в килограммах (кг))
    public double electric_charge; //электрический заряд (в кулонах (Кл))
    public double angular_moment; //момент импульса (в кг * м^2 / с)
    //методы класса
    /*-------------------------------------------------------*/
    /**
     * Задаёт минимально возможные параметры (массу, электрический заряд, момент импульса) для чёрной дыры
     */
    public BlackHole() {
        weight = Math.pow(10, -8);
        electric_charge = 0.0;
        angular_moment = 0.0;
    }
    /*-------------------------------------------------------*/
    /**
     * Задаёт чёрной дыре новые (переданные) параметры (массу, электрический заряд, момент импульса)
     * @param nweight новая масса
     * @param nelectric_charge новый электрический заряд
     * @param nangular_moment новый момент импульса
     */
    public BlackHole(double nweight, double nelectric_charge, double nangular_moment) {
        set_weight(nweight);
        electric_charge = nelectric_charge;
        angular_moment = nangular_moment;
    }
    /*-------------------------------------------------------*/
    /**
     * Возвращает данные о содержимом полей класса
     * @return строку, содержащую основные данные из класса (массу, электрический заряд, момент импульса)
     */
    @Override
    public String toString() { //
        String inf = String.format("Масса: %.4f\nЭлектрический заряд: %.4f\nМомент импульса: %.4f", weight, electric_charge, angular_moment);
        return inf;
    }
    /*-------------------------------------------------------*/
    /**
     * Возвращает данные о содержимом полей и некоторых методов класса
     * @return строку, содержащую все данные из класса
     */
    public String AllToString() {
        String ainf = String.format("Масса: %.4f\n" +
                "Электрический заряд: %.4f\n" +
                "Момент импульса: %.4f\n" +
                "Тип чёрной дыры: %s\n" +
                "Количество гоизонтов: %d\n" +
                "Радиус горизонта событий (внешнего горизонта): %.4f\n" +
                "Радиус внутреннего горизонта (при наличии): %.4f\n" +
                "Тип сингулярности: %s\n" +
                "Предел статичности: %.4f\n" +
                "Поверхностная гравитация: %.4f\n" +
                "Площадь горизонта: %.4f\n" +
                "Температура Хокинга: %.4f\n" +
                "Энтропия: %.4f\n" +
                "Угловая скорость: %.4f\n" +
                "Безразмерный спин: %.4f\n" +
                "Метрика (решение уравнений Эйнштейна): %s\n",
                get_weight(),
                electric_charge, angular_moment,
                type_of_black_hole(this.electric_charge, this.angular_moment).getMessage(),
                count_of_horizon(this.weight, this.electric_charge),
                Schwarzschild_radius(),
                Cauchy_horizon(),
                type_of_singularity(this.weight, this.electric_charge).getMessage(),
                limit_of_staticity(this.weight, this.electric_charge),
                surface_gravity(this.weight),
                area_of_horizon(),
                Hawking_temperature(this.weight),
                entropy(),
                angular_velocity_of_horizon(),
                dimensionless_spin(this.weight, this.angular_moment),
                metrics().getMessage());
        return ainf;
    }
    /*-------------------------------------------------------*/
    /**
     * Задаёт новое (переданное) значение полю weight (масса)
     * @param nweight новая масса
     * @return ничего не возвращает
     * @throws IllegalArgumentException если: <br>
     * * масса отрицательная; <br>
     * * масса равна нулю; <br>
     */
    public boolean set_weight(double nweight) {
        if (nweight < 0.0) {
            //throw new IllegalArgumentException("Масса чёрной дыры не может быть отрицательной!");
            return false;
        }
       else if (nweight == 0.0) {
            //throw new IllegalArgumentException("Масса чёрной дыры не может быть равной нулю!");
            return false;
        }
        weight = nweight;
       return true;
    }
    /*-------------------------------------------------------*/
    /**
     * Возаращает значение поля weight класса
     * @return массу чёрной дыры
     */
    public double get_weight() {
        return weight;
    }
    /*-------------------------------------------------------*/
    /**
     * Возаращает значение поля electic_charge класса
     * @return электрический заряд чёрной дыры
     */
    public double get_electric_charge() {
        return electric_charge;
    }
    /*-------------------------------------------------------*/
    /**
     * Возаращает значение поля angular_moment класса
     * @return момент импульса чёрной дыры
     */
    public double get_angular_moment() {
        return angular_moment;
    }
    /*========================================================*/
    /**
     * Определяет тип чёрной дыры
     * @param weight масса чёрной дыры
     * @param electric_charge электрический заряд чёрной дыры
     * @param angular_moment момент импульса чёрной дыры
     * @return название типа чёрной дыры
     */
    public TypeBlackHole type_of_black_hole(double electric_charge, double angular_moment) {
        TypeBlackHole typ = TypeBlackHole.NOT_DEFINED;
        if ((electric_charge == 0) && (angular_moment == 0)) {
            typ = TypeBlackHole.SCHWARZSHILD;
        }
        else if ((electric_charge == 0) && (angular_moment != 0)) {
            typ = TypeBlackHole.KERR;
        }
        else if ((electric_charge != 0) && (angular_moment == 0)) {
            typ = TypeBlackHole.REISSNER_NORDSTROM;
        }
        else if ((electric_charge != 0) && (angular_moment != 0)) {
            typ = TypeBlackHole.KERR_NEWMAN;
        }
        else {
            typ = TypeBlackHole.NOT_DEFINED;
        }
        return typ;
    }
    /*-------------------------------------------------------*/
    /**
     * Определяет количество горизонтов у чёрной дыры
     * @param weight масса чёрной дыры
     * @param electric_charge электрический заряд чёрной дыры
     * @return количество горизонтов у чёрной дыры
     */
    public int count_of_horizon(double weight, double electric_charge) {
        int count_horizon = 1;
        TypeBlackHole typ = type_of_black_hole(electric_charge, angular_moment);
        double rotat = rotation(weight, angular_moment);

        if (typ == TypeBlackHole.SCHWARZSHILD) { //для незаряженной невращающейся
            count_horizon = 1;
        }
        else if (typ == TypeBlackHole.KERR) { //для незаряженной вращающейся
            if (Math.abs(rotat) < weight) {
                count_horizon = 2;
            }
            else if (Math.abs(rotat) == weight) {
                count_horizon = 1;
            }
            else if (Math.abs(rotat) > weight) {
                count_horizon = 0;
            }
        }
        else if (typ == TypeBlackHole.REISSNER_NORDSTROM) { //для заряженной невращающейся
            if (Math.abs(electric_charge) < weight) {
                count_horizon = 2;
            }
            else if (Math.abs(electric_charge) == weight) {
                count_horizon = 1;
            }
            else if (Math.abs(electric_charge) > weight) {
                count_horizon = 0;
            }
        }
        else if (typ == TypeBlackHole.KERR_NEWMAN) { //для заряженной вращающейся
            if (Math.pow(weight, 2.0) > Math.pow(rotat, 2.0) + Math.pow(electric_charge, 2.0)) {
                count_horizon = 2;
            }
            else if (Math.pow(weight, 2.0) == Math.pow(rotat, 2.0) + Math.pow(electric_charge, 2.0)) {
                count_horizon = 1;
            }
            else if (Math.pow(weight, 2.0) < Math.pow(rotat, 2.0) + Math.pow(electric_charge, 2.0)) {
                count_horizon = 0;
            }
        }
        return count_horizon;
    }
    /*-------------------------------------------------------*/
    /**
     * Вычисляет радиус горизонта событий (внешнего горизонта) (радиус Шварцшильда) чёрной дыры
     * @param weight масса чёрной дыры
     * @return значение радиуса горизонта событий
     */
    public double Schwarzschild_radius() { //в системе СИ
        double r = 0.0;
        TypeBlackHole typ = type_of_black_hole(electric_charge, angular_moment);
        double rotat = rotation(weight, angular_moment);
        double gravit_radius = gravitational_radius(weight);
        double geom_charge = geometric_charge(electric_charge);
        int cont = count_of_horizon(weight, electric_charge);

        if (cont == 0) { //если горизонтов нет
            return 0.0;
        }

        else if (typ == TypeBlackHole.SCHWARZSHILD) {
            r = 2 * gravit_radius;
        }
        else if (typ == TypeBlackHole.KERR) {
            r = (gravit_radius) + (safe_sqrt(((Math.pow(gravit_radius, 2.0)) - (Math.pow(rotat, 2.0)))));
        }
        else if (typ == TypeBlackHole.REISSNER_NORDSTROM) {
            r = (gravit_radius) + (safe_sqrt(((Math.pow(gravit_radius, 2.0)) - (geom_charge))));
        }
        else if (typ == TypeBlackHole.KERR_NEWMAN) {
            r = (gravit_radius) + (safe_sqrt(((Math.pow(gravit_radius, 2.0)) - (Math.pow(rotat, 2.0)) - (geom_charge))));
        }

        return r;
    }
    /*-------------------------------------------------------*/
    /**
     * Вычисляет радиус внутреннего горизонта (горизонта Коши) чёрной дыры
     * @param weight масса чёрной дыры
     * @param electric_charge электрический заряд чёрной дыры
     * @param angular_moment момент импульса чёрной дыры
     * @return значение радиуса внутреннего горизонта
     */
    public double Cauchy_horizon() { //в системе СИ
        double r = 0.0;
        TypeBlackHole typ = type_of_black_hole(electric_charge, angular_moment);
        double rotat = rotation(weight, angular_moment);
        double gravit_radius = gravitational_radius(weight);
        double geom_charge = geometric_charge(electric_charge);
        int cont = count_of_horizon(weight, electric_charge);

        if (cont == 0) { //если горизонтов нет
            return 0.0;
        }

        else if (typ == TypeBlackHole.SCHWARZSHILD) {
            r = 0.0;
        }
        else if (typ == TypeBlackHole.KERR) {
            r = (gravit_radius) - (safe_sqrt((Math.pow(gravit_radius, 2.0)) - (Math.pow(rotat, 2.0))));
        }
        else if (typ == TypeBlackHole.REISSNER_NORDSTROM) {
            r = (gravit_radius) - (safe_sqrt((Math.pow(gravit_radius, 2.0)) - (geom_charge)));
        }
        else if (typ == TypeBlackHole.KERR_NEWMAN) {
            r = (gravit_radius) - (safe_sqrt((Math.pow(gravit_radius, 2.0)) - (Math.pow(rotat, 2.0)) - (geom_charge)));
        }

        return r;
    }
    /*-------------------------------------------------------*/
    /**
     * Вычисляет предел статичности (внешнюю границу эргосферы) чёрной дыры
     * @param weight масса чёрной дыры
     * @param electric_charge электрический заряд чёрной дыры
     * @param angular_moment момент импульса чёрной дыры
     * @return значение предела статичности
     */
    public double limit_of_staticity(double weight, double electric_charge) {
        double lim = 0.0;
        TypeBlackHole typ = type_of_black_hole(electric_charge, angular_moment);
        double rotat = rotation(weight, angular_moment);
        double gravit_radius = gravitational_radius(weight);
        double geom_charge = geometric_charge(electric_charge);
        double teto = teta();
        int cont = count_of_horizon(weight, electric_charge);

        if (cont == 0) { //если горизонтов нет
            return 0.0;
        }

        else if (typ == TypeBlackHole.SCHWARZSHILD) {
            lim = Schwarzschild_radius(); //совпадает с горизонтом событий
        }
        else if (typ == TypeBlackHole.KERR) {
            lim = gravit_radius + safe_sqrt(((Math.pow(gravit_radius, 2.0)) - ((Math.pow(rotat, 2.0)) * Math.pow(Math.cos(teto), 2.0))));
        }
        else if (typ == TypeBlackHole.REISSNER_NORDSTROM) {
            lim = Schwarzschild_radius(); //совпадает с горизонтом событий
        }
        else if (typ == TypeBlackHole.KERR_NEWMAN) {
            lim = gravit_radius + safe_sqrt(((Math.pow(gravit_radius, 2.0)) - (Math.pow(rotat, 2.0)) - (geom_charge * Math.pow(Math.cos(teto), 2.0))));
        }

        return lim;
    }
    /*-------------------------------------------------------*/
    /**
     * Вычисляет поверхностную гравитацию чёрной дыры
     * @param weight масса чёрной дыры
     * @param electric_charge электрический заряд чёрной дыры
     * @param angular_moment момент импульса чёрной дыры
     * @return значение поверхностной гравитации
     */
    public double surface_gravity(double weight) {
        double gravity = 0.0;
        TypeBlackHole typ = type_of_black_hole(electric_charge, angular_moment);
        double rotat = rotation(weight, angular_moment);
        double gravit_radius = gravitational_radius(weight);
        double geom_charge = geometric_charge(electric_charge);
        int cont = count_of_horizon(weight, electric_charge);

        if (cont == 0) { //если горизонтов нет
            return 0.0;
        }

        else if (typ == TypeBlackHole.SCHWARZSHILD) {
            gravity = (Math.pow(SPEED_OF_LIGHT, 4.0)) / (4 * GRAVITATIONAL_CONSTANT * weight);
        }
        else if (typ == TypeBlackHole.KERR) {
            gravity = (Math.pow(SPEED_OF_LIGHT, 2.0)) * ((safe_sqrt((Math.pow(gravit_radius, 2.0) - Math.pow(rotat, 2.0)))) / (Math.pow(Schwarzschild_radius(), 2.0) + Math.pow(rotat, 2.0)));
        }
        else if (typ == TypeBlackHole.REISSNER_NORDSTROM) {
            gravity = (Math.pow(SPEED_OF_LIGHT, 2.0)) * ((safe_sqrt((Math.pow(gravit_radius, 2.0) - geom_charge))) / (Math.pow(Schwarzschild_radius(), 2.0)));
        }
        else if (typ == TypeBlackHole.KERR_NEWMAN) {
            gravity = (Math.pow(SPEED_OF_LIGHT, 2.0)) * ((safe_sqrt((Math.pow(gravit_radius, 2.0) - Math.pow(rotat, 2.0) - geom_charge))) / (Math.pow(Schwarzschild_radius(), 2.0) + Math.pow(rotat, 2.0)));
        }

        return gravity;
    }
    /*-------------------------------------------------------*/
    /**
     * Определяет тип сингулярности чёрной дыры
     * @param weight масса чёрной дыры
     * @param electric_charge электрический заряд чёрной дыры
     * @param angular_moment момент импульса чёрной дыры
     * @return название типа сингулярности
     */
    public TypeSingularity type_of_singularity(double weight, double electric_charge) {
        TypeSingularity styp = TypeSingularity.NOT_DEFINED;
        TypeBlackHole bhtyp = type_of_black_hole(electric_charge, angular_moment);
        double rotat = rotation(weight, angular_moment);

        while (true) {
            switch (bhtyp) {

                case SCHWARZSHILD:
                    return TypeSingularity.POINT;

                case REISSNER_NORDSTROM:
                    //сводится к Шварцшильду
                    if (Math.abs(electric_charge) < 1e-13) {
                        bhtyp = TypeBlackHole.SCHWARZSHILD;
                        continue; //«прыжок» к началу цикла
                    }
                    //горизонты исчезают -> голая сингулярность
                    if (electric_charge > weight) {
                        return TypeSingularity.NAKED;
                    }
                    return TypeSingularity.LINEAR;

                case KERR:
                    //сводится к Шварцшильду
                    if (Math.abs(rotat) < 1e-13) {
                        bhtyp = TypeBlackHole.SCHWARZSHILD;
                        continue;
                    }
                    //горизонты исчезают -> голая сингулярность
                    if (rotat > weight) {
                        return TypeSingularity.NAKED;
                    }
                    return TypeSingularity.RING;

                case KERR_NEWMAN:
                    //сводится к Рейсснеру–Нордстрёму
                    if (Math.abs(rotat) < 1e-13) {
                        bhtyp = TypeBlackHole.REISSNER_NORDSTROM;
                        continue;
                    }
                    //сводится к Керру
                    if (Math.abs(electric_charge) < 1e-13) {
                        bhtyp = TypeBlackHole.KERR;
                        continue;
                    }
                    //горизонты исчезают -> голая сингулярность
                    if ((Math.pow(rotat, 2.0) + (Math.pow(electric_charge, 2.0))) > Math.pow(weight, 2.0)) {
                        return TypeSingularity.NAKED;
                    }
                    return TypeSingularity.RING;

                case NOT_DEFINED:
                default:
                    return TypeSingularity.NOT_DEFINED;
            }
        }
    }
    /*-------------------------------------------------------*/
    /**
     * Вычисляет метрику чёрной дыры
     * @param weight масса чёрной дыры
     * @param electric_charge электрический заряд чёрной дыры
     * @param angular_moment момент импульса чёрной дыры
     * @return метрику, которой задана чёрная дыра
     */
    public Metric metrics() {
        Metric metric = Metric.NOT_DEFINED;
        TypeBlackHole typ = type_of_black_hole(electric_charge, angular_moment);
        double rotat = rotation(weight, angular_moment);

        if (typ == TypeBlackHole.SCHWARZSHILD) {
            metric = Metric.SCHWARZSHILD;
        }
        else if (typ == TypeBlackHole.KERR) {
            metric = Metric.KERR;
        }
        else if (typ == TypeBlackHole.REISSNER_NORDSTROM) {
            metric = Metric.REISSNER_NORDSTROM;
        }
        else if (typ == TypeBlackHole.KERR_NEWMAN) {
            metric = Metric.KERR_NEWMAN;
        }

        return metric;
    }
    /*-------------------------------------------------------*/
    /**
     * Определяет площадь горизонта чёрной дыры
     * @param weight масса чёрной дыры
     * @param electric_charge электрический заряд чёрной дыры
     * @param angular_moment момент импульса чёрной дыры
     * @return значение площади горизонта
     */
    public double area_of_horizon() {
        double area = 0.0;
        double rotat = rotation(weight, angular_moment);
        int cont = count_of_horizon(weight, electric_charge);

        if (cont == 0) { //если горизонтов нет
            return 0.0;
        }

        area = 4 * PI * (Math.pow(Schwarzschild_radius(), 2.0) + Math.pow(rotat, 2.0));

        return area;
    }
    /*-------------------------------------------------------*/
    /**
     * Определяет температуру Хокинга для чёрной дыры
     * @param weight масса чёрной дыры
     * @return значение температуры Хокинга
     */
    public double Hawking_temperature(double weight) {
        double temperatur = 0.0;
        int cont = count_of_horizon(weight, electric_charge);

        if (cont == 0) { //если горизонтов нет
            return 0.0;
        }

        temperatur = (REDUCED_PLANCK_CONSTANT * surface_gravity(weight)) / (2 * PI * SPEED_OF_LIGHT * BOLTZMANN_CONSTANT);

        return temperatur;
    }
    /*-------------------------------------------------------*/
    /**
     * Вычисляет энтропию чёрной дыры
     * @param weight масса чёрной дыры
     * @param electric_charge электрический заряд чёрной дыры
     * @param angular_moment момент импульса чёрной дыры
     * @return значение энтропии
     */
    public double entropy() {
        double entr = 0.0;
        int cont = count_of_horizon(weight, electric_charge);

        if (cont == 0) { //если горизонтов нет
            return 0.0;
        }

        entr = (BOLTZMANN_CONSTANT * Math.pow(SPEED_OF_LIGHT, 3.0) * area_of_horizon()) / (4 * GRAVITATIONAL_CONSTANT * REDUCED_PLANCK_CONSTANT);

        return entr;
    }
    /*-------------------------------------------------------*/
    /**
     * Определяет угловую скорость горизонта чёрной дыры
     * @param weight масса чёрной дыры
     * @param electric_charge электрический заряд чёрной дыры
     * @param angular_moment момент импульса чёрной дыры
     * @return значение угловой скорости горизонта
     */
    public double angular_velocity_of_horizon() {
        double v = 0.0;
        double rotat = rotation(weight, angular_moment);
        TypeBlackHole typ = type_of_black_hole(electric_charge, angular_moment);

        //вращение (и скорость вращения) есть только у вращающихся чёрных дыр
        if ((typ == TypeBlackHole.KERR) || (typ == TypeBlackHole.KERR_NEWMAN)) {
            v = (rotat * SPEED_OF_LIGHT) / (Math.pow(Schwarzschild_radius(), 2.0) + Math.pow(rotat,2.0));
        }
        else {
            v = 0.0;
        }

        return v;
    }
    /*-------------------------------------------------------*/
    /**
     * Определяет безразмерный спин (параметр предела вращения) чёрной дыры
     * @param weight масса чёрной дыры
     * @param angular_moment момент импульса чёрной дыры
     * @return значение спина чёрной дыры
     */
    public double dimensionless_spin(double weight, double angular_moment) {
        double spin = 0.0;
        TypeBlackHole typ = type_of_black_hole(electric_charge, angular_moment);
        int cont = count_of_horizon(weight, electric_charge);

        if (cont == 0) { //если горизонтов нет
            return 0.0;
        }

        spin = (SPEED_OF_LIGHT * angular_moment) / (GRAVITATIONAL_CONSTANT * Math.pow(weight, 2.0));

        return spin;
    }
    /*-------------------------------------------------------*/
    /**
     * Определяет скорость вращения чёрной дыры (параметр вращения Керра)
     * @param weight масса чёрной дыры
     * @param angular_moment момент импульса чёрной дыры
     * @return значение вращения чёрной дыры
     */
    public double rotation(double weight, double angular_moment) {
        double a = 0.0;
        TypeBlackHole typ = type_of_black_hole(electric_charge, angular_moment);

        //вращение есть только у вращающихся чёрных дыр
        if ((typ == TypeBlackHole.KERR) || (typ == TypeBlackHole.KERR_NEWMAN)) {
            a = (angular_moment) / (weight * SPEED_OF_LIGHT);
        }
        else {
            a = 0.0;
        }

        return a;
    }
    /*-------------------------------------------------------*/
    /**
     *
     */
    public double gravitational_radius(double weight) {
        double r = 0.0;

        r = (GRAVITATIONAL_CONSTANT * weight) / (Math.pow(SPEED_OF_LIGHT, 2.0));

        return r;
    }
    /*-------------------------------------------------------*/
    /**
     *
     */
    public double geometric_charge(double electric_charge) {
        double q = 0.0;

        q = (Math.pow(electric_charge, 2.0) * GRAVITATIONAL_CONSTANT) / (4 * PI * ELECTRIC_CONSTANT * Math.pow(SPEED_OF_LIGHT, 4.0));

        return q;
    }
    /*-------------------------------------------------------*/
    /**
     *
     */
    public double teta() {
        double teto = 0.0;
        TypeBlackHole typ = type_of_black_hole(electric_charge, angular_moment);
        int n = 10;

        for (int i = 0; i <= n; i++) {
            teto = Math.PI * i / n; // от 0 до pi
            //return teto;
        }
        return teto;
    }
    /*-------------------------------------------------------*/

    /**
     *
     * @param x
     * @return
     */
    private static double safe_sqrt(double x) {
        if (x < 0.0) {
            return 0.0;
        }
        return Math.sqrt(x);
    }
    /*-------------------------------------------------------*/
}
/*===============================================================================*/
//типы чёрных дыр
enum TypeBlackHole {
    SCHWARZSHILD("Чёрная дыра Шваршильда - незаряженная невращающаяся"),
    KERR("Чёрная дыра Керра - незаряженая вращающаяся"),
    REISSNER_NORDSTROM("Чёрная дыра Рейсснера-Нордстрёма - заряженная невращающаяся"),
    KERR_NEWMAN("Чёрная дыра Керра-Ньюмена - заряженная вращающаяся"),
    NOT_DEFINED("Не определён");

    private String message;
    TypeBlackHole(String message) {
        this.message = message;
    }
    public String getMessage() {
        return message;
    }
}
/*===============================================================================*/
//типы сингулярностей чёрных дыр
enum TypeSingularity {
    POINT("Точнечная сингулярность (пространствоподобная)"),
    RING("Кольцевая сингулярность (сингулярность Керра)"),
    LINEAR("Линейная сингулярность (времениподобная)"),
    NAKED("Голая сингулярность"),
    NOT_DEFINED("Не определён");

    private String message;
    TypeSingularity(String message) {
        this.message = message;
    }
    public String getMessage() {
        return message;
    }
}
/*===============================================================================*/
//метрики чёрных дыр
enum Metric {
    SCHWARZSHILD("(ds)^2 = - (1 - (r+) / (r)) * (c)^2 * (dt)^2 + (1 - (r+) / (r))^-1 * (dr)^2 + (r)^2 * ((dθ)^2 + (sin(θ))^2 * (dφ)^2))"),
    REISSNER_NORDSTROM("(ds)^2 = - (1 - ((r+) / (r)) + ((Q)^2 / (r)^2)) * (c)^2 * (dt)^2 + (1 - ((r+) / (r)) + ((Q)^2 / (r)^2))^-1 * (dr)^2 + (r)^2 * ((dθ)^2 + (sin(θ))^2 * (dφ)^2))"),
    KERR("(ds)^2 = - ((r)^2 - 2 * m * r + (α)^2) * ((r)^2 + (α)^2 * (cos(o))^2) * (dt - (sqrt((α * (sin(θ))^2) / ((r)^2 + (α)^2 * (cos(θ))^2))) * dφ)^2 + ((p)^2 / ((r)^2 - 2 * m * r + (α)^2)) * (dr)^2 + (p)^2 * (dθ)^2"),
    KERR_NEWMAN("(ds)^2 = - ((r)^2 - 2 * m * r + (α)^2 + (Q)^2) * ((r)^2 + (α)^2 * (cos(θ))^2) * (dt - (sqrt((α * (sin(θ))^2) / ((r)^2 + (α)^2 * (cos(o))^2))) * dφ)^2 + ((p)^2 / ((r)^2 - 2 * m * r + (α)^2) + (Q)^2) * (dr)^2 + (p)^2 * (dθ)^2"),
    NOT_DEFINED("Не определена");

    private String message;
    Metric(String message) {
        this.message = message;
    }
    public String getMessage() {
        return message;
    }
}
/*===============================================================================*/
//топологии горизонта чёрных дыр
enum TopologyHorizon {
    SPHERE(""), //сфера
    THOR(""), //тор (бублик)
    BLACK_STRING(""), //чёрная струна
    BLACK_RING(""), //чёрное кольцо
    NOT_DEFINED(""); //не определена

    private String message;
    TopologyHorizon(String message) {
        this.message = message;
    }
    public String getMessage() {
        return message;
    }
}
/*===============================================================================*/

