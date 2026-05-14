import java.util.Scanner;

public class FoodVote {
    // We use a static Scanner so all methods can access it
    static Scanner scanner = new Scanner(System.in);
    static String n1;

    public static void main(String[] args) {
        // Method calls stored in variables
        n1 = getName();
        int vote = getVote();

        // Run the food check functions and store the results
        int c = chineseFoodCheck(vote);
        int m = mexicanFoodCheck(vote);
        int a = americanFoodCheck(vote);

        // Finally, print the tally
        System.out.println("Chinese food was voted for, " + c + " times. " +
                           "Secondly, Mexican food was voted for, " + m + " times. " +
                           "And lastly, American food was voted for, " + a + " times.");
        
        System.out.println("\nThis program was written by Anthony T");
    }

    /** Our function for taking a name entry from the user */
    public static String getName() {
        System.out.print("Enter your name: ");
        return scanner.nextLine();
    }

    /** Our function for taking a number from 1 through max options */
    public static int getVote() {
        System.out.print("Enter 1 for a Chinese food vote, 2 for a Mexican food vote, or 3 for an American food vote: ");
        // Note: Still needs an error check for non-integers, similar to the Python version
        int choice = scanner.nextInt();
        return choice;
    }

    /** Function for checking if the input matches CHINESE FOOD */
    public static int chineseFoodCheck(int voteNum) {
        int chineseFoodCount = 0;
        if (voteNum == 1) {
            chineseFoodCount += 1;
            System.out.println(n1 + " you have chosen Chinese food for your vote.");
            return chineseFoodCount;
        } else {
            return 0; // Java requires a return value if the method signature says 'int'
        }
    }

    /** Function for checking if the input matches MEXICAN FOOD */
    public static int mexicanFoodCheck(int voteNum) {
        int mexicanFoodCount = 0;
        if (voteNum == 2) {
            mexicanFoodCount += 1;
            System.out.println(n1 + " you have chosen Mexican food for your vote.");
            return mexicanFoodCount;
        } else {
            return 0;
        }
    }

    /** Function for checking if the input matches AMERICAN FOOD */
    public static int americanFoodCheck(int voteNum) {
        int americanFoodCount = 0;
        if (voteNum == 3) {
            americanFoodCount += 1;
            System.out.println(n1 + " you have chosen American food for your vote");
            return americanFoodCount;
        } else {
            return 0;
        }
    }
}