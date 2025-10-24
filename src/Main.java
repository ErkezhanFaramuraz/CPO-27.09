import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {1, 2, 3, 4, 5, 6};
        System.out.print("X санын енгізіңіз: ");
        int X = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == X) {
                    System.out.println("Индекстер: " + i + " және " + j + " -> " + arr[i] + " + " + arr[j] + " = " + X);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("Мұндай қосынды табылмады.");
        }

        System.out.println("sum(2,3) = " + sum(2, 3));
        System.out.println("sum(1,2,3) = " + sum(1, 2, 3));
        System.out.println("sum(1,2,3,4) = " + sum(1, 2, 3, 4));
    }

    public static int sum(int a, int b) {
        return a + b;
    }

    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    public static int sum(int a, int b, int c, int d) {
        return a + b + c + d;
    }
}