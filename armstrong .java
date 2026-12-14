import java.util.Scanner;

class Prg1 {
    public static void main(String args[]) {
        for (int i = 10; i <= 10000; i++) {
            int temp = i, dig = 0, sum = 0;

            // 1. Count the number of digits
            for (int j = temp; j > 0; j = j / 10) {
                dig++;
            }

            temp = i;

            // 2. Armstrong number logic
            for (int k = temp; k > 0; k = k / 10) {
                int digit = k % 10;
                int pow = 1;

                // Calculate digit raised to the power of 'dig'
                for (int m = 1; m <= dig; m++) {
                    pow = pow * digit;
                }
                sum = sum + pow;
            }

            // 3. Check and print if it matches the original number
            if (sum == i) {
                System.out.print(i + " ");
            }
        }
    }
}
