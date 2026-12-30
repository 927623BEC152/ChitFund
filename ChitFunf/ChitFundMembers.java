public class ChitFundMembers{
    
    private int membersId;
    private String membersName;
    private long monthlyAmount;
    private boolean hasWon;

    public ChitFundMembers(int membersId, String membersName, long monthlyAmount, boolean hasWon) {
        this.membersId = membersId;
        this.membersName = membersName;
        this.monthlyAmount = monthlyAmount;
        this.hasWon = hasWon;
    }

    public int getMembersId() {
        return membersId;
    }

    public void setMembersId(int membersId) {
        this.membersId = membersId;
    }

    public String getMembersName() {
        return membersName;
    }

    public void setMembersName(String membersName) {
        this.membersName = membersName;
    }

    public long getMonthlyAmount() {
        return monthlyAmount;
    }

    public void setMonthlyAmount(long monthlyAmount) {
        this.monthlyAmount = monthlyAmount;
    }

    public boolean isHasWon() {
        return hasWon;
    }

    public void setHasWon(boolean hasWon) {
        this.hasWon = hasWon;
    }

    
}