import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
       
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Chit Fund ID: ");
        int chitFundId = scanner.nextInt();

        System.out.print("Enter Total Members: ");
        int totalMembers = scanner.nextInt();

        System.out.print("Enter Total Amount: ");
        long totalAmount = scanner.nextLong();

        System.out.print("Enter Monthly Amount: ");
        long monthlyAmount = scanner.nextLong();

        ChitFund chitFund = new ChitFund(chitFundId, totalMembers, totalAmount, monthlyAmount);

        ArrayList<ChitFundMembers> members = new ArrayList<>();

        for (int i = 0; i < totalMembers; i++) {
            System.out.println("Enter details for Member " + (i + 1) + ":");
            System.out.print("Member ID: ");
            int memberId = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            System.out.print("Member Name: ");
            String memberName = scanner.nextLine();
            System.out.print("Monthly Amount: ");
            long memberMonthlyAmount = scanner.nextLong();
            members.add(new ChitFundMembers(memberId, memberName, memberMonthlyAmount, false));
        }

        ChitFundManager manager = new ChitFundManager();
        
        // Select winners and display results
        manager.selectWinner(members);
        manager.displayWinners(members);
        manager.RemainingMembers(members);

        scanner.close();
        
        
    }
}