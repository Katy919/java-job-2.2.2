public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();
        double body = 1.87;
        int mass = 98;
        int bmi = service.calculate(mass, body);
        System.out.println(bmi);
    }
}