public abstract class GymMember{
    protected int id;
    protected String DOB;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    
    //constructor for initializing the GymMember class with the member's personal details
    public  GymMember(int id, String name, String location, String Phone, String email, String gender,String DOB, String membershipStartDate) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.DOB =DOB;
        this.membershipStartDate = membershipStartDate;
        this.attendance = 0;
        this.loyaltyPoints = 0.0;
        this.activeStatus = false;
    }
    
    
    //accessor method
    public int getid(){
        return id;
    }
    public String getname(){
        return name;
    }
    public String getlocation(){
        return location;
    }
    public String getphone(){
        return phone;
    }
    public String getemail(){
        return email;
    }
    public String getgender(){
        return gender;
    }
    public String getDOB(){
        return DOB;
    }
    public String getmembershipStartDate(){
        return membershipStartDate;
    }
    public int getattendance(){
        return attendance;
    }
    public double getloyaltyPoints(){
        return loyaltyPoints;
    }
    public boolean getactiveStatus(){
        return activeStatus;
    }
    
    //Abstract method to mark attendance to be implemented in subclasses
    public abstract void markAttendance();
    
    //Method to activate membership; set activeStatus to true
    public void activateMembership(){
        if(activeStatus == false){
        this.activeStatus = true; // sets to true when membership is activated
        System.out.println("Your membership has been activated");
    }
    else{
        System.out.println("Your membership had always been active");
    }
        }
        
    //Method to deactivate membership; sets activeStatus to false
    public void deactivateMembership(){
        if(activeStatus == true){
            this.activeStatus = false; //Only deactivate if the membership is already active
            System.out.println("Your membership has been deactivated");
        }
        else{
            System.out.println("Your membership has always been inactive");
        }
    }
    
    //Method to Reset member
    public void resetmember(){
        this.activeStatus = false;//deactivate the member
        this.attendance = 0;
        this.loyaltyPoints = 0.0;
    }
    
    //Method to display member's details
    public void display(){
        //Displaying the member's personal details
        System.out.println("ID: "+ id);
        System.out.println("Name: "+ name);
        System.out.println("Location: "+ location);
        System.out.println("Phone: "+ phone);
        System.out.println("Email: "+ email);
        System.out.println("Gender: "+ gender);
        System.out.println("DOB: "+ DOB);
        System.out.println("Membership Start Date: "+ membershipStartDate);
        System.out.println("Attendance: "+ attendance);
        System.out.println("Loyalty Points: "+ loyaltyPoints);
        System.out.println("Active Status: "+ activeStatus);
        
    }
    
    
}