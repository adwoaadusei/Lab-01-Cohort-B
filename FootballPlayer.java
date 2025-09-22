import java.util.Scanner;

public class FootballPlayer{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        final double POUND_TO_KG = 0.453592;
        final int METER_TO_CM = 100;

        System.out.print("Enter player name: ");
        String name = input.nextLine();

        System.out.print("Enter player age: ");
        int age = input.nextInt();

        System.out.print("Enter height(in meters): ");
        double heightMeters = input.nextDouble();

        System.out.print("Enter weight(in pounds): ");
        double weightPounds = input.nextDouble();

        System.out.print("Enter jersey number: ");
        int jerseyNumber = input.nextInt();

        int heightCm = (int)(heightMeters * METER_TO_CM);
        int weightKg = (int)(weightPounds * POUND_TO_KG);

        String category;
        if (age < 20) {
            category = "Rising Star";
        } else if (age <= 30) {
            category = "Prime Player";
        } else {
            category = "Veteran";
        }

        String position;
        switch (jerseyNumber) {
            case 1: position = "Goalkeeper"; break;
            case 3: case 5: position = "Defender"; break;
            case 6: case 8: position = "Midfielder"; break;
            case 7: case 11: position = "Winger"; break;
            case 9: position = "Striker"; break;
            case 10: position = "Playmaker"; break;
            default: position = "Player position not known"; break;
        }

        boolean isAttacker = (jerseyNumber == 7 || jerseyNumber == 9 || jerseyNumber == 10 || jerseyNumber == 11);
        boolean eligible = (age >= 18 && age <= 35 && weightKg < 90);

        String lineupDecision;
        if (category.equals("Prime Player")) {
            if (weightKg < 80) {
                lineupDecision = "Starting lineup";
            } else {
                lineupDecision = "Bench";
            }
    } else {
            lineupDecision = "Bench";
    }    

    String finalDecision = eligible ? "Play" : "Rest"; 

    System.out.println("\nPlayer Report:");
        System.out.println("Player: " + name);
        System.out.println("Age: " + age + " (" + category + ")");
        System.out.println("Height: " + heightCm + " cm");
        System.out.println("Weight: " + weightKg + " kg");
        System.out.println("Position: " + position);
        System.out.println("Attacker jersey: " + (isAttacker ? "Yes" : "No"));
        System.out.println("Eligibilty: " + (eligible ? "Eligible" : "Not Eligible"));
        System.out.println("Lineup Decision: " + lineupDecision);
        System.out.println("Final Decision: " + finalDecision);

        input.close();
    }
}