package iii.MyMath;

import java.util.Scanner;


// класс вычисляющий интегралы от функции одной переменной по методу Симпсона
// границы вычисления не могут быть бесконечными
// парсер для функций долго писать, поэтому будет последовательный вариант ввода функции
public class IntegralSolver {
    private double a;
    private double b;
    private double h;
    private long n;
    private final Scanner input = new Scanner(System.in);


    public IntegralSolver(double a, double b, long n) throws MyException {
        this.a = a;
        this.b = b;
        this.n = MyException.CheckDivByZero(n);
        this.h = (b - a) / n;
    }

    public void setA(double a) {
        this.a = a;
        this.h = (b - a) / n;
    }

    public void setB(double b) {
        this.b = b;
        this.h = (b - a) / n;
    }

    public void setN(long n) throws MyException {
        this.n = MyException.CheckDivByZero(n);
        this.h = (b - a) / n;
    }

    public double calculate(MyMathFunc func) {
        double result = 0;
        for (int j=1; j<=n/2; j++)
            // за выводом формулы обращаться к учебнику по численным методам:
            // Д.П.Костомаров, А.П.Фаворский "Вводные лекции по численным методам"
            // п. 4.2.1, с.113
            result += (h/3) * (func.f(a + (2*j-2)*h) + 4*func.f(a + (2*j-1)*h) + func.f(a + 2*j*h));

        return result;
    }

    public MyMathFunc enterFunc() {
        System.out.println("""
                           \nВыберите выражение:
                           1) f(x) * g(x)
                           2) f(x) / g(x)
                           3) f(x) + g(x)
                           4) f(x) - g(x)
                           5) pow(f(x), g(x))
                           6) sqrt(f(x))
                           7) ln(f(x))
                           8) e(f(x))
                           9) sin(f(x))
                           10) cos(f(x))""");

        while (true) {
            try {
                System.out.print(">");
                int ch = input.nextInt();

                MyMathFunc loc_g, loc_f;
                switch (ch) {
                    case 1:
                        loc_f = enter_f_or_g();
                        loc_g = enter_f_or_g();
                        return new  MyMathFunc() {
                            public double f(double x) {
                                return loc_f.f(x) * loc_g.f(x);
                            }
                        };
                    case 2:
                        loc_f = enter_f_or_g();
                        loc_g = enter_f_or_g();
                        return new  MyMathFunc() {
                            public double f(double x) {
                                return loc_f.f(x) / loc_g.f(x);
                            }
                        };
                    case 3:
                        loc_f = enter_f_or_g();
                        loc_g = enter_f_or_g();
                        return new  MyMathFunc() {
                            public double f(double x) {
                                return loc_f.f(x) + loc_g.f(x);
                            }
                        };
                    case 4:
                        loc_f = enter_f_or_g();
                        loc_g = enter_f_or_g();
                        return new  MyMathFunc() {
                            public double f(double x) {
                                return loc_f.f(x) - loc_g.f(x);
                            }
                        };
                    case 5:
                        loc_f = enter_f_or_g();
                        loc_g = enter_f_or_g();
                        return new  MyMathFunc() {
                            public double f(double x) {
                                return Math.pow(loc_f.f(x), loc_g.f(x));
                            }
                        };
                    case 6:
                        loc_f = enter_f_or_g();
                        return new  MyMathFunc() {
                            public double f(double x) {
                                return Math.sqrt(loc_f.f(x));
                            }
                        };
                    case 7:
                        loc_f = enter_f_or_g();
                        return new  MyMathFunc() {
                            public double f(double x) {
                                return Math.log(loc_f.f(x));
                            }
                        };
                    case 8:
                        loc_f = enter_f_or_g();
                        return new  MyMathFunc() {
                            public double f(double x) {
                                return Math.exp(loc_f.f(x));
                            }
                        };
                    case 9:
                        loc_f = enter_f_or_g();
                        return new  MyMathFunc() {
                            public double f(double x) {
                                return Math.sin(loc_f.f(x));
                            }
                        };
                    case 10:
                        loc_f = enter_f_or_g();
                        return new  MyMathFunc() {
                            public double f(double x) {
                                return Math.cos(loc_f.f(x));
                            }
                        };
                    default:
                        throw new IllegalArgumentException("Аргумент должен быть в дапазоне [1; 10]");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.toString());
                System.out.println("Выберите выражение снова(1-10):");
            }
        }
    }

    private MyMathFunc enter_f_or_g() {
        System.out.println("""
                           \nВведите функцию:
                           1) новое выражение
                           2) x
                           3) вещественно число""");

        while (true) {
            try {
                System.out.print(">");
                int ch = input.nextInt();
                switch (ch) {
                    case 1:
                        return enterFunc();
                    case 2:
                        return x -> x;
                    case 3:
                        System.out.print(">");
                        double t = input.nextDouble();
                        MyException.CheckConstOnZero(t);
                        return _ -> t;
                    default:
                        throw new IllegalArgumentException("Аргумент должен быть в дапазоне [1; 3]");
                }
            } catch (MyException | IllegalArgumentException e) {
                System.out.println(e.toString());
                System.out.println("Выберите функцию снова(1-3):");
            }
        }
    }

    public interface MyMathFunc {
        double f(double x);
    }

    public double calculate_pogreshnost(MyMathFunc func) {
        // за выводом формулы обращаться к учебнику по численным методам:
        // Д.П.Костомаров, А.П.Фаворский "Вводные лекции по численным методам"
        // п. 4.2.2, с.123
        double eps, loc_proizvodnaya, M=Double.NEGATIVE_INFINITY;

        for (double x=a; x<=b; x+=0.05) {
            loc_proizvodnaya = Math.abs(proizvodnaya(func, 4, x));
            M = (loc_proizvodnaya <= M) ? M : loc_proizvodnaya + 0.1;
        }

        eps = Math.abs(Math.pow(h, 5) * n * M / 180);

        // с помощью eps можно оценить точность вычисления
        // реальная точность будет меньше eps
        return eps;
    }

    public static double proizvodnaya(MyMathFunc func, int n, double a) throws IllegalArgumentException{
        /* Формула для вычисления n-ой производной взята из книги
        *  "Численные методы", Н.С. Бахвалов, Н.П.Жидков, Г.М.Кобельков, параграф 3, пункт 15
        *  http://www.physics.gov.az/book_Ch/Bahvalov.pdf
        *  Вычисление бесконечного ряда в формуле упрощено отношением членов ряда*/

        if (n <= 0)
            throw new IllegalArgumentException("Разряд производной неверен");

        double res, h = Math.pow(10, -2), f_k, f_k1, T_k, T_k1;
        res = T_k = Math.pow(-1, n) * func.f(a);

        for (int k=0; k<n; k++) {
           f_k = func.f(a + k*h);
           f_k1 = func.f(a + (k+1)*h);
           T_k1 = (-T_k) * (n-k) * f_k1 / (k+1) / f_k;
           res += T_k1;
           T_k = T_k1;
        }
        res *= 1 / Math.pow(h, n);
        return res;
    }
}