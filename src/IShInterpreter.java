// Foi nos dito que nao era necessario fazer a linguagem secundaria, ja que eramos so 4
import java.util.Scanner;

public class IShInterpreter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("a: ");
            int a = Integer.parseInt(sc.nextLine());

            System.out.print("b: ");
            int b = Integer.parseInt(sc.nextLine());

            System.out.println(a + b);
        } catch (NumberFormatException e) {
            System.out.println("Error: user must input numbers!");
        }
    }
}
