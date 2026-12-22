package iii;

import iii.MyMath.MyException;                      // импорт отдельного класса пакета
import iii.MyMath.IntegralSolver;                   // импорт отдельного класса пакета
import static iii.MyMath.IntegralSolver.MyMathFunc; // импорт отдельного элемента класса пакета
import java.util.*;                                 // импорт всех классов пакета


public class Main {
    static final boolean TEST = false;

    public static void main(String[] args) throws MyException {
        double a;
        double b;
        long n;
        MyMathFunc func;
        IntegralSolver solver;
        Scanner input = new Scanner(System.in);

        System.out.print("Введите нижнюю границу интегрирования: ");
        a = input.nextDouble();
        System.out.print("Введите верхнюю границу интегрирования: ");
        b = input.nextDouble();
        System.out.print("Введите количество разбиений отрезка, не равное нулю, иначе прога упадёт: ");
        n = input.nextLong();

        solver = new IntegralSolver(a, b, n);
        func = solver.enterFunc();

        System.out.printf("\nНа отрезке [%.3f; %.3f] интеграл от введённой функции равен %.5f\n", a, b, solver.calculate(func));
        System.out.printf("Погрешность вычислений равна %.5f", solver.calculate_pogreshnost(func));

        if (TEST) {
            IntegralSolver.MyMathFunc f = (x) -> { return 3*Math.pow(x, 3); };
            double r = IntegralSolver.proizvodnaya(f, 1, 0.5);
            System.out.println(r);
        }
    }
}