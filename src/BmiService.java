public class BmiService {
    public int calculate(int mass, double body) {
        double bmi = mass / (body * body);

        return (int) bmi;
    }
}
