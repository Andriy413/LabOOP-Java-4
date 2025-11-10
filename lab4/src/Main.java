import java.util.Scanner;

// Базовий абстрактний клас
abstract class Solid {
    protected String name;               // приклад protected

    public Solid(String name) {          // конструктор бази
        this.name = name;
    }

    public abstract double getVolume();

    // метод порівняння, приймає інший об'єкт
    public int compareVolume(Solid other) {
        return Double.compare(this.getVolume(), other.getVolume());
    }

    public String getName() {
        return name;
    }
}

class Pyramid extends Solid {
    private double A;
    private double H;

    public static int count = 0;         // статичне поле — демонстрація

    // початкові значення
    {
        A = 1.0;
        H = 1.0;
    }

    // конструктор
    public Pyramid() {
        this(1.0, 1.0);                 // this(...) — приклад
    }

    // головний конструктор
    public Pyramid(double A, double H) {
        super("Pyramid");
        this.A = A;                     // this. поле = параметр
        this.H = H;
        count++;
    }

    public double getA() { return A; }  // геттер
    public double getH() { return H; }

    public void setA(double A) { if (A>0) this.A = A; }
    public void setH(double H) { if (H>0) this.H = H; }

    @Override
    public double getVolume() {
        return (1.0/3.0) * A * A * H;
    }

    // приклад методу, що порівнює з іншим об'єктом (передача об'єкта)
    public boolean isLargerThan(Solid other) {
        return this.getVolume() > other.getVolume();
    }
}

// Куля
class Sphere extends Solid {
    private double R;

    public Sphere(double R) {
        super("Sphere");
        this.R = R;
    }

    public double getR() { return R; }
    public void setR(double R) { if (R>0) this.R = R; }

    @Override
    public double getVolume() {
        return (4.0/3.0) * Math.PI * R * R * R;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введіть A (сторона піраміди), H (висота), R (радіус кулі):");

        double A = readPositive(sc, "A: ");
        double H = readPositive(sc, "H: ");
        double R = readPositive(sc, "R: ");

        Pyramid p = new Pyramid(A, H);
        Sphere s = new Sphere(R);

        System.out.printf("Об'єм піраміди: %.4f%n", p.getVolume());
        System.out.printf("Об'єм кулі: %.4f%n", s.getVolume());

        // базовий метод порівняння
        int cmp = p.compareVolume(s);
        if (cmp > 0) System.out.println("Піраміда більша за кулю (за об'ємом).");
        else if (cmp == 0) System.out.println("Піраміда і куля мають однаковий об'єм.");
        else System.out.println("Куля більша за піраміду (за об'ємом).");

        System.out.println("isLargerThan (Pyramid vs Sphere): " + p.isLargerThan(s));

        System.out.println("Створено пірамід: " + Pyramid.count);

        sc.close();
    }

    private static double readPositive(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String t = sc.next().replace(',', '.');
            try {
                double v = Double.parseDouble(t);
                if (v <= 0) {
                    System.out.println("Введіть додатнє число.");
                    continue;
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Некоректне число. Спробуйте ще.");
            }
        }
    }
}
