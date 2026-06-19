 public class RegularMember extends GymMember{
    private static final int attendanceLimit = 30;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;
    
    //Constructor for initializing the RegularMember with all personal and membership details
    public RegularMember( int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String referralSource){
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.referralSource = referralSource;
        this.isEligibleForUpgrade = false;
        this.plan = "basic"; //paln type for the regular member, default is "basic"
        this.price = 6500;
        this.removalReason ="";
    }
    
    //Abstract method implementation
    @Override
    public void markAttendance(){
        if (activeStatus) { //checking if the member is active before marking attendance
            attendance++;
            loyaltyPoints +=5;
            //Checking if the member is eligible for an upgrade after reaching the attendance limit
            if (attendance >= attendanceLimit) {
                isEligibleForUpgrade = true;
            }
        }
    }
    
    //Method to get the plan price
    public double getPlanPrice(String plan){
        switch (plan.toLowerCase()){
            case "basic": return 6500;
            case "standard": return 12500;
            case "deluxe": return 18500;
            default: return -1; //invalid plan 
        }
    }
    
    //upgrade plan method
    public String upgradePlan(String newPlan){
        if (activeStatus){
            return "Member is not active.";
        }
        if (newPlan.equals(plan)) {
            return "Member has already subscribed to this plan.";
        }
        double newPrice = getPlanPrice(newPlan);
        if (newPrice == -1) {
            return "Invalid plan.";
        }
        this.plan = newPlan;
        this.price = newPrice;
        return "Plan upgraded to " + newPlan + " with price " + newPrice;
    }

    // Revert regular member
    public void revertRegularMember(String removalReason) {
        super.resetmember();
        this.removalReason = removalReason;
        this.plan = "basic";
        this.price = 6500;
        this.isEligibleForUpgrade = false;
    }

    // Display regular member details
    @Override
    public void display() {
        super.display();
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }

    // Getters and setters (not fully listed for brevity)
    public boolean isEligibleForUpgrade() {
        return isEligibleForUpgrade;
    }
}
