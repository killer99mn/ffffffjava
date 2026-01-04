import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("ماشین حساب ساده جاوا");
        System.out.print("عدد اول را وارد کنید: ");
        double a = input.nextDouble();

        System.out.print("عملگر را وارد کنید (+ - * /): ");
        char op = input.next().charAt(0);

        System.out.print("عدد دوم را وارد کنید: ");
        double b = input.nextDouble();

        double result;

        switch (op) {
            case '+':
                result = a + b;
                System.out.println("نتیجه: " + result);
                break;
            case '-':
                result = a - b;
                System.out.println("نتیجه: " + result);
                break;
            case '*':
                result = a * b;
                System.out.println("نتیجه: " + result);
                break;
            case '/':
                if (b == 0) {
                    System.out.println("خطا: تقسیم بر صفر مجاز نیست.");
                } else {
                    result = a / b;
                    System.out.println("نتیجه: " + result);
                }
                break;
            default:
                System.out.println("عملگر نامعتبر است.");
        }

        input.close();
    }
}
