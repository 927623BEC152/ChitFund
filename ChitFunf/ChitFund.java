public class ChitFund{
    
    private int chitFundId;
    private int totalMembers;
    private long totalAmount;
    private long monthlyAmount;

    public ChitFund(int chitFundId, int totalMembers, long totalAmount, long monthlyAmount) {
        this.chitFundId = chitFundId;
        this.totalMembers = totalMembers;
        this.totalAmount = totalAmount;
        this.monthlyAmount = monthlyAmount;
    }

    
    public int getChitFundId() {
        return chitFundId;
    }
    public void setChitFundId(int chitFundId) {
        this.chitFundId = chitFundId;
    }
    public int getTotalMembers() {
        return totalMembers;
    }
    public void setTotalMembers(int totalMembers) {
        this.totalMembers = totalMembers;
    }
    public long getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(long totalAmount) {
        this.totalAmount = totalAmount;
    }
    public long getMonthlyAmount() {
        return monthlyAmount;
    }
    public void setMonthlyAmount(long monthlyAmount) {
        this.monthlyAmount = monthlyAmount;
    }



}