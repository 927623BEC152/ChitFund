import java.util.ArrayList;

public class ChitFundManager{
    public void selectWinner(ArrayList<ChitFundMembers> members) {

    for (ChitFundMembers member : members) {

        if (!member.isHasWon()) {

            member.setHasWon(true);

            System.out.println("Winner selected: "
                    + member.getMembersName());

            return;
        }
    }

    System.out.println("All members have already won.");
        
     }
     public void displayWinners(ArrayList<ChitFundMembers> members) {
        System.out.println("Winners:");
        for (ChitFundMembers member : members) {
            if (member.isHasWon()) {
                System.out.println(member.getMembersName());
            }
        }
    }

    public void RemainingMembers(ArrayList<ChitFundMembers> members) {
        System.out.println("Remaining Members:");
        for (ChitFundMembers member : members) {
            if (!member.isHasWon()) {
                System.out.println(member.getMembersName());
            }
        }
    }
}

