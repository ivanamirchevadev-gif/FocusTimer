import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int countDownInMinutes = scanner.nextInt();

        if (countDownInMinutes < 0 || countDownInMinutes > 60) {
            System.out.println("Invalid input");
        }

        for (int minutes = countDownInMinutes; minutes >= 0; minutes--) {
            int displayMinutes = minutes - 1;
            for (int displaySeconds = 59; displaySeconds >= 0; displaySeconds--)  {
                System.out.println(displayMinutes + ":" + displaySeconds + " minute(s) left");

                try {
                    Thread.sleep(1000); //waits 1 minute (60000 ms)

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        System.out.println("Time's up!");
        scanner.close();
    }
}