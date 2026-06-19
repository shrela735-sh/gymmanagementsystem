public class PremiumMember extends GymMember {
    private static final double premiumCharge = 50000;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;

    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }
    
    
    public boolean isFullPayment() {
        return isFullPayment;
    }
    
    
    public double getDiscountAmount() {
        return discountAmount;
    }
    
    
    //Override the abstract method to amrk attendance 
    @Override
    public void markAttendance(){
        attendance++;
        loyaltyPoints +=10;
    }
    // Pay due amount method
    public String payDueAmount(double amount) {
        if (this.isFullPayment== true) {
            return "Payment is already full."; // payment already made
        }
        this.paidAmount += amount;
        if (this.paidAmount > premiumCharge) {
            return "Paid amount exceeds premium charge."; 
        }
        
        if(this.paidAmount == premiumCharge){
            this.isFullPayment= true;
            return "Payment completed. Remaining amount: 0";
        }
        return "Remaining amount: " + (premiumCharge - this.paidAmount);
    }

    // Method to Calculate discount
    public void calculateDiscount() {
        if (isFullPayment) {
            discountAmount = 0.10 * premiumCharge; //10% discount
            System.out.println("Discount amount: " + discountAmount);
        }
        else{
            System.out.println("No disocunt. Payment is not completed");
        }
    }

    //Method to Revert premium member details
    public void revertPremiumMember() {
        super.resetmember();
        this.personalTrainer = "";
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    // Display premium member details
    @Override
    public void display() {
        super.display();
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Is Full Payment: " + isFullPayment);
        if (isFullPayment) {
            System.out.println("Discount Amount: " + discountAmount);
        }
        // remaining amount to be paid
        System.out.println("Remaining Amount: " + (premiumCharge - paidAmount)); 
    }
    
    
}

