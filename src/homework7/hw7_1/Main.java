package homework7.hw7_1;

public class Main {

    public static void main(String[] args) {
        Figura[] figuras = new Figura[5];
        figuras[0] = new Circle(5.0);          // Круг с радиусом 5
        figuras[1] = new Rectangle(4.0, 6.0);  // Прямоугольник 4x6
        figuras[2] = new Triangle(3.0, 4.0, 5.0); // Треугольник (египетский)
        figuras[3] = new Circle(2.5);          // Еще один круг
        figuras[4] = new Rectangle(10.0, 2.0); // Еще один прямоугольник

        double sumPerimeter = 0;
        for (Figura f : figuras) {
            sumPerimeter += f.getPerimeter();
        }
        System.out.println("Сумма периметров всех фигур в массиве: " + Math.round(sumPerimeter));
    }
}
