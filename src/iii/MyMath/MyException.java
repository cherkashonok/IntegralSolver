package iii.MyMath;


public class MyException extends Exception {
    private String error;

    MyException(String error) {
        this.error = error;
    }

    @Override
    public String toString() {
        return "Произошла ошибка: " + error;
    }

    static long CheckDivByZero(long x) throws MyException {
        if (Math.abs(x) >= Math.pow(10, -5))
            return x;
        throw new MyException("Деление на ноль");
    }

    static double CheckConstOnZero(double x) throws MyException {
        if (Math.abs(x) >= Math.pow(10, -5))
            return x;
        throw new MyException("Константа равна нулю");
    }
}
