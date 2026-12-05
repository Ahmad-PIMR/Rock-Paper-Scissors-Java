import java.util.*;
public class game{

    public static void main(String[] args) {
        // 0 for Rock
        // 1 for paper
        // 2 for scissor
        Scanner sc = new Scanner(System.in);
        System.out.println("-> 0 for Rock!");
        System.out.println("-> 1 for Paper!");
        System.out.println("-> 2 for Scisor!");
        System.out.print("Enter your Number : ");
        int UI = sc.nextInt();

        Random random = new Random();
        int CI = random.nextInt(3);

        if(UI < 0 || UI > 2 || CI < 0 || CI > 2) {
            System.out.println("Invalid Number!");
        }
        else if(UI == CI) {
            System.out.println("Match draw!");
        }
        else if(UI == 0 && CI == 2 || UI == 1 && CI == 0 || UI == 2 && CI == 1) {
            System.out.println("You win the match!");
        }
        else {
            System.out.println("Computer win the Match");
        }
        System.out.println("Computer Choice : "+ CI);
    }
}
