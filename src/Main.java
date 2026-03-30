import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int hours = scanner.nextInt();
        int minutes = scanner.nextInt();

        if (minutes < 0 || minutes > 59 || hours < 0) {
            System.out.println("Invalid input");
            return;
        }

        int totalSeconds = hours * 3600 + minutes * 60;

        while (totalSeconds >= 0) {

            int displayHours = totalSeconds / 3600;
            int displayMinutes = (totalSeconds % 3600) / 60;
            int displaySeconds = totalSeconds % 60;

            System.out.printf("%02d:%02d:%02d minute(s) left%n",
                displayHours, displayMinutes, displaySeconds);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            totalSeconds--;
        }

        System.out.println("Time's up!");
        scanner.close();
    }
}