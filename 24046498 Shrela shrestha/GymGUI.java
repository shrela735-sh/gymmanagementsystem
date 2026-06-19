import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GymGUI {
    // ArrayList to store GymMember objects (assuming GymMember is implemented elsewhere)
    ArrayList<GymMember> memberList = new ArrayList<GymMember>();

    // Labels
    private JLabel idLabel, nameLabel, locationLabel, phoneLabel, emailLabel, genderLabel, dobLabel, membershipStartDateLabel, referralSourceLabel, paidAmountLabel, regularChargeLabel, premiumChargeLabel, removalReasonLabel, personalTrainerLabel, planLabel, regularPlanPriceLabel, premiumPlanPriceLabel, discountAmountLabel, instructionLabel;

    // Panels for different sections
    private JPanel homePanel, regularPanel, premiumPanel;

    // Text Fields
    private JTextField idText, nameText, phoneText, emailText, dobText, membershipStartDateText, referralSourceText, paidAmountText, regularPlanPriceText, regularChargeText, premiumChargeText, personalTrainerText, discountAmountText;
    private JTextArea removalReasonTA, instructionTA;

    // Buttons for member actions
    private JButton addRegularMemberButton, addPremiumMemberButton, activateMembership, deactivateMembership, markAttendanceButton, upgradePlanButton, calculateDiscountButton, revertRegularMemberButton, revertPremiumMemberButton, paydueAmountButton, displayButton, clearButton;

    // ComboBoxes for Date and Plan selection
    private JComboBox<String> plan, dobDay, dobMonth, dobYear, memStartDay, memStartMonth, memStartYear, locationComboBox;

    // Radio buttons for gender selection
    private JRadioButton maleRadioButton, femaleRadioButton, otherRadioButton;
    private ButtonGroup genderGroup;

    public static void main(String[] args) {
        new GymGUI();
    }

    public GymGUI(){
                // JFrame for the main window
        JFrame guiFrame = new JFrame("24046498 Shrela Shrestha - Gym GUI");
        guiFrame.setSize(800, 800);
        guiFrame.setResizable(true);
        guiFrame.setLayout(null);
        guiFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        idLabel = new JLabel("ID:");
        idLabel.setBounds(70, 50, 150, 25);
        idText = new JTextField(50);
        idText.setBounds(140, 50, 200, 25);

        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(370, 50, 150, 25);
        nameText = new JTextField(50);
        nameText.setBounds(440, 50, 200, 25);

        locationLabel = new JLabel("Location:");
        locationLabel.setBounds(70, 90, 150, 25);

        String[] locationOptions = {"Dillibazar", "Chabahil", "Bouddha", "Asan", "Kapan"};
        locationComboBox = new JComboBox<>(locationOptions);
        locationComboBox.setBounds(140, 90, 200, 25);

        emailLabel = new JLabel("Email:");
        emailLabel.setBounds(370, 90, 150, 25);
        emailText = new JTextField(50);
        emailText.setBounds(440, 90, 200, 25);

        phoneLabel = new JLabel("Phone No.:");
        phoneLabel.setBounds(70, 130, 150, 25);
        phoneText = new JTextField(50);
        phoneText.setBounds(140, 130, 200, 25);

        // Date of Birth Label and Combo Boxes
        dobLabel = new JLabel("DOB:");
        dobLabel.setBounds(370, 130, 150, 25);
        String[] years = new String[18];
        for (int i = 0; i < 18; i++) {
            years[i] = String.valueOf(1990 + i);
        }
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        String[] dates = new String[31];
        for (int i = 0; i < 31; i++) {
            dates[i] = String.valueOf(i + 1);
        }
        dobYear = new JComboBox<>(years);
        dobMonth = new JComboBox<>(months);
        dobDay = new JComboBox<>(dates);

        dobYear.setBounds(440, 130, 60, 25);
        dobMonth.setBounds(510, 130, 60, 25);
        dobDay.setBounds(580, 130, 60, 25);

        genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(70, 160, 60, 25);
        maleRadioButton = new JRadioButton("Male");
        maleRadioButton.setBounds(160, 160, 60, 25);
        femaleRadioButton = new JRadioButton("Female");
        femaleRadioButton.setBounds(260, 160, 80, 25);
        otherRadioButton = new JRadioButton("Other");
        otherRadioButton.setBounds(360, 160, 60, 25);

        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadioButton);
        genderGroup.add(femaleRadioButton);
        genderGroup.add(otherRadioButton);

        membershipStartDateLabel = new JLabel("Membership Start Date:");
        membershipStartDateLabel.setBounds(70, 190, 150, 25);

        String[] startYears = new String[22];
        for (int i = 0; i < 22; i++) {
            startYears[i] = String.valueOf(2004 + i);
        }
        String[] startMonths = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        String[] startDays = new String[31];
        for (int i = 0; i < 31; i++) {
            startDays[i] = String.valueOf(i + 1);
        }

        memStartDay = new JComboBox<>(startDays);
        memStartMonth = new JComboBox<>(startMonths);
        memStartYear = new JComboBox<>(startYears);

        memStartDay.setBounds(230, 190, 60, 25);
        memStartMonth.setBounds(300, 190, 60, 25);
        memStartYear.setBounds(370, 190, 60, 25);
        
        referralSourceLabel = new JLabel("Referral Source:");
        referralSourceLabel.setBounds(70, 230, 150, 25);
        referralSourceText = new JTextField(50);
        referralSourceText.setBounds(230, 230, 200, 25);

        removalReasonLabel = new JLabel("Removal Reason:");
        removalReasonLabel.setBounds(70, 270, 150, 25);
        removalReasonTA = new JTextArea( );
        removalReasonTA.setBounds(230, 265, 200, 35);


        paidAmountLabel = new JLabel("Paid Amount:");
        paidAmountLabel.setBounds(70, 310, 150, 25);
        paidAmountText = new JTextField(50);
        paidAmountText.setBounds(230, 310, 200, 25);
        
        //Combo box for Plan type
        planLabel = new JLabel ("Select Plan Type:");
        planLabel.setBounds(70, 340, 150, 25);
        
        String[] plans = {"Basic", "Standard", "Deluxe"};
        plan = new JComboBox<>(plans);
        plan.setBounds(230,340,130,25);
        
        regularChargeLabel = new JLabel("Regular Plan Charge:");
        regularChargeLabel.setBounds (70, 370,150,25);
        regularChargeText = new JTextField();
        regularChargeText.setBounds (230 ,370 ,200,25);
        regularChargeText.setEditable(false);
        
        
        personalTrainerLabel = new JLabel("Trainer's Name:");
        personalTrainerLabel.setBounds(70, 410, 150, 25);
        personalTrainerText = new JTextField(50);
        personalTrainerText.setBounds(230, 410, 200, 25);
        
        premiumChargeLabel = new JLabel("Premium Plan Charge:");
        premiumChargeLabel.setBounds (70, 440,150,25);
        premiumChargeText = new JTextField("50000");
        premiumChargeText.setBounds (230 ,440 ,200,25);
        premiumChargeText.setEditable(false);
        
        discountAmountLabel = new JLabel ("Discount Amount:");
        discountAmountLabel.setBounds(70, 470, 150, 25);
        discountAmountText = new JTextField("0.0");
        discountAmountText.setBounds(230, 470, 200, 25);
        discountAmountText.setEditable(false);
        
        // Add regular member button
        addRegularMemberButton = new JButton("Be a Regular Member");
        addRegularMemberButton.setBounds(70, 510,180, 30);
        
        //Add premium member button
        addPremiumMemberButton = new JButton ("Be a Premium Member");
        addPremiumMemberButton.setBounds(270, 510, 180, 30);
        
        revertRegularMemberButton = new JButton("Revert Regular Member");
        revertRegularMemberButton.setBounds(470, 510, 180, 30);

        revertPremiumMemberButton = new JButton("Revert Premium Member");
        revertPremiumMemberButton.setBounds(670, 510, 180, 30);
        
        activateMembership = new JButton("Activate Membership");
        activateMembership.setBounds(70, 550,180,30);
        
        deactivateMembership = new JButton("Deactivate Membership");
        deactivateMembership.setBounds(270, 550, 180, 30);
        
        markAttendanceButton = new JButton("Mark Attendance");
        markAttendanceButton.setBounds(470, 550, 180, 30);
        
        upgradePlanButton= new JButton("Upgrade Plan");
        upgradePlanButton.setBounds(670,550,180,30);
        
        calculateDiscountButton = new JButton ("Calculate Discount");
        calculateDiscountButton.setBounds (70, 590, 180, 30);

        paydueAmountButton = new JButton ("Pay Due Amount");
        paydueAmountButton.setBounds(270, 590, 180, 30);
        
        displayButton = new JButton ("Display");
        displayButton.setBounds(470, 590, 180,30);
        
        clearButton = new JButton ("Clear");
        clearButton.setBounds(670, 590, 180, 30);
        
        instructionLabel = new JLabel ("INSTRUCTION");
        instructionLabel.setBounds (70, 620, 150, 25);
        instructionTA = new JTextArea(
            "For Regular Member:\n"
          +"- Fill in all the details up to Paid Amount.\n"
          +"- Select a plan type.\n"
          +"- Click on 'Be a Regular Member' Button.\n\n"
          + "For Premium Member:\n"
          +"- Fill in all the required fields up to Membership Start Date.\n"
          +"- Enter the Trainer's Name.\n"
          +"- Click on 'Be a Premium Member' Button."
          );

        instructionTA.setBounds (70,650, 295,150);
        instructionTA.setEditable(false);
        
        
        
        // Add components to the frame
        guiFrame.add(idLabel);
        guiFrame.add(idText);
        guiFrame.add(nameLabel);
        guiFrame.add(nameText);
        guiFrame.add(locationLabel);
        guiFrame.add(locationComboBox);  // Added the Location combo box
        guiFrame.add(emailLabel);
        guiFrame.add(emailText);
        guiFrame.add(phoneLabel);
        guiFrame.add(phoneText);
        guiFrame.add(dobLabel);
        guiFrame.add(dobYear);
        guiFrame.add(dobMonth);
        guiFrame.add(dobDay);
        guiFrame.add(genderLabel);
        guiFrame.add(maleRadioButton);
        guiFrame.add(femaleRadioButton);
        guiFrame.add(otherRadioButton);
        guiFrame.add(membershipStartDateLabel);
        guiFrame.add(memStartDay);
        guiFrame.add(memStartMonth);
        guiFrame.add(memStartYear);
        guiFrame.add(referralSourceLabel);
        guiFrame.add(referralSourceText);
        guiFrame.add(removalReasonLabel);
        guiFrame.add(removalReasonTA);
        guiFrame.add(paidAmountLabel);
        guiFrame.add(paidAmountText);
        guiFrame.add(planLabel);
        guiFrame.add(plan);
        guiFrame.add(regularChargeLabel);
        guiFrame.add(regularChargeText);
        guiFrame.add(personalTrainerLabel);
        guiFrame.add(personalTrainerText);
        guiFrame.add(premiumChargeLabel);
        guiFrame.add(premiumChargeText);
        guiFrame.add(discountAmountLabel);
        guiFrame.add(discountAmountText);
        guiFrame.add(addRegularMemberButton);
        guiFrame.add(addPremiumMemberButton);
        guiFrame.add(activateMembership);
        guiFrame.add(deactivateMembership);
        guiFrame.add(markAttendanceButton);
        guiFrame.add(upgradePlanButton);
        guiFrame.add(calculateDiscountButton);
        guiFrame.add(revertRegularMemberButton);
        guiFrame.add(revertPremiumMemberButton);
        guiFrame.add(paydueAmountButton);
        guiFrame.add(displayButton);
        guiFrame.add(clearButton);
        guiFrame.add(instructionLabel);
        guiFrame.add(instructionTA);
        guiFrame.add(instructionTA);
          
        
        
        
        
        
        
          markAttendanceButton.addActionListener(new ActionListener() {
              @Override
              public void actionPerformed(ActionEvent e) {
                  try {
                      int enteredId = Integer.parseInt(idText.getText());
                      boolean found = false;
                      
                      for (GymMember member : memberList) {
                          if (member.id == enteredId) {
                              found = true;
                              
                              if (member.activeStatus) {
                                  member.markAttendance();
                                  JOptionPane.showMessageDialog(guiFrame, "Attendance marked successfully for ID: ","Success", JOptionPane.INFORMATION_MESSAGE);
                              } 
                              else {
                                  JOptionPane.showMessageDialog(guiFrame, "Member with this ID is not active. Cannot mark attendance.", "Inactive Member", JOptionPane.WARNING_MESSAGE);
                              }
                              break;
                          }
                      }
                      
                      if (!found) {
                          JOptionPane.showMessageDialog(guiFrame, "No member found with ID: ","Not Found", JOptionPane.WARNING_MESSAGE);
                      }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(guiFrame, "Please enter a valid ID.","Invalid ID", JOptionPane.WARNING_MESSAGE);
                  }
              }
          });
      
          
                       // Add action listener to the register button
            addRegularMemberButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e){
                    
                    if (idText.getText().isEmpty() || 
                       nameText.getText().isEmpty() || 
                       emailText.getText().isEmpty() || 
                       phoneText.getText().isEmpty() ||
                       emailText.getText().isEmpty() ||
                       dobYear.getSelectedItem() ==null ||
                       dobMonth.getSelectedItem() ==null ||
                       dobDay.getSelectedItem() ==null ||
                       referralSourceText.getText().isEmpty() ||
                       removalReasonTA.getText().isEmpty()){
                           JOptionPane.showMessageDialog(guiFrame, "Please fill out all the fields.", "Missing Information", JOptionPane.WARNING_MESSAGE);
                           return;
                        } 
                    
                    try{
                     
                        int id = Integer.parseInt(idText.getText());
                        String name = nameText.getText();
                        String location = (String) locationComboBox.getSelectedItem();  // Get the selected location
                        String email = emailText.getText();
                        String phone = phoneText.getText();
                        String gender = maleRadioButton.isSelected() ? "Male" : femaleRadioButton.isSelected() ? "Female" : "Other";
                        String DOB = dobYear.getSelectedItem() + "-" + dobMonth.getSelectedItem() + "-" +  dobDay.getSelectedItem();
                        String membershipStartDate = memStartDay.getSelectedItem() + "-" + memStartMonth.getSelectedItem() + " "+ memStartYear.getSelectedItem();
                        String selectedplan = (String) plan.getSelectedItem();
                        String referralSource = referralSourceText.getText();
                        String removalReason = removalReasonTA.getText();
                        
                      
                        
                       //checking for duplicates
                        for (GymMember m: memberList){
                             if (m.id == id){
                              JOptionPane.showMessageDialog(guiFrame, "This Id is already taken. Please choose a different one.","Duplicate ID", JOptionPane.WARNING_MESSAGE);
                              return;
                             }
                        }
            
                        RegularMember newMember = new RegularMember(id, name, location, email, phone, gender, DOB, membershipStartDate, referralSource);
                        memberList.add(newMember);
                        

                        JOptionPane.showMessageDialog(guiFrame, "Regular Member Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(guiFrame, "Please enter a valid ID", "Invalid ID", JOptionPane.INFORMATION_MESSAGE);
                    }
              }
         });
         
         
         plan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedPlan = (String) plan.getSelectedItem();
                switch (selectedPlan) {
                    case "Basic":
                        regularChargeText.setText("6500");
                        break;
                    case "Standard":
                        regularChargeText.setText("12500");
                        break;
                    case "Deluxe":
                        regularChargeText.setText("18500");
                        break;
                    default:
                        regularChargeText.setText("0");
                        break;
                }
            }
         });
         
         
         upgradePlanButton.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 try {
                    int enteredId = Integer.parseInt(idText.getText());
                    String selectedPlan = (String) plan.getSelectedItem();
                    boolean found = false;
                    
                    for (GymMember member : memberList) {
                        if (member.id == enteredId) {
                            found = true;
                            
                            if (member instanceof RegularMember) {
                                RegularMember regularMember = (RegularMember) member;
                                
                                String result = regularMember.upgradePlan(selectedPlan);
                                JOptionPane.showMessageDialog(guiFrame, "You are upgraded successfully","Upgrade" ,JOptionPane.INFORMATION_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(guiFrame, "This member is not a Regular Member.", "Invalid Member ", JOptionPane.WARNING_MESSAGE);
                            }
                            break;
                        }
                    }
                    if (!found) {
                        JOptionPane.showMessageDialog(guiFrame, "No member found with ID: " ,"Not Found", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                     JOptionPane.showMessageDialog(guiFrame, "Please enter a valid ID.", "Invalid ID", JOptionPane.WARNING_MESSAGE);
                }
             }
         });


        
            addPremiumMemberButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e){
                    if (idText.getText().isEmpty() || 
                       nameText.getText().isEmpty() || 
                       emailText.getText().isEmpty() || 
                       phoneText.getText().isEmpty() ||
                       dobYear.getSelectedItem() ==null ||
                       dobMonth.getSelectedItem() ==null ||
                       dobDay.getSelectedItem() ==null ||
                       personalTrainerText.getText().isEmpty()){
                           JOptionPane.showMessageDialog(guiFrame, "Please fill out all the fields.", "Missing Information", JOptionPane.WARNING_MESSAGE);
                           return;
                        }
                    try{
                        
                        int id = Integer.parseInt(idText.getText());
                        String name = nameText.getText();
                        String location = (String) locationComboBox.getSelectedItem();  // Get the selected location
                        String email = emailText.getText();
                        String phone = phoneText.getText();
                        String gender = maleRadioButton.isSelected() ? "Male" : femaleRadioButton.isSelected() ? "Female" : "Other";
                        String DOB = dobYear.getSelectedItem() + "-" + dobMonth.getSelectedItem() + "-" +  dobDay.getSelectedItem();
                        String membershipStartDate = memStartDay.getSelectedItem() + "-" + memStartMonth.getSelectedItem() + " "+ memStartYear.getSelectedItem();
                        String trainersName = personalTrainerText.getText();
                         
        
                       //checking for duplicates
                       for (GymMember m: memberList){
                            if (m.id == id){
                             JOptionPane.showMessageDialog(guiFrame, "This Id is already taken. Please choose a different one.","Duplicate ID", JOptionPane.WARNING_MESSAGE);
                             return;
                            }
                       }
        
                       PremiumMember newMember = new PremiumMember(id, name, location, phone, email, gender, DOB, membershipStartDate, trainersName);
                       memberList.add(newMember);
                       
                       JOptionPane.showMessageDialog(guiFrame, "Premium Member Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                    } catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(guiFrame, "Please enter a valid  ID", "Invalid ID", JOptionPane.INFORMATION_MESSAGE);
                    }
              }
         });
         
            calculateDiscountButton.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    try{
                        int enteredId = Integer.parseInt(idText.getText());
                        boolean found = false;
                        
                        for (GymMember member : memberList){
                            if(member.id == enteredId){
                                found = true;
                            
                               if (member instanceof PremiumMember){
                                   PremiumMember premiumMember = (PremiumMember) member;
                                   premiumMember.calculateDiscount(); 
                                   JOptionPane.showMessageDialog(guiFrame, "Discount calculated successfully for the entered ID: " , "Discount", JOptionPane.INFORMATION_MESSAGE);
                               }
                               else{
                                   JOptionPane.showMessageDialog(guiFrame, "The member with this ID is not applicable for discount (Full payment is not done).", "No discount", JOptionPane.WARNING_MESSAGE);
                                
                               }  
                               break;
                            
                            }  
                        }
                    }catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(guiFrame, "Please enter a valid ID.", "Invalid ID", JOptionPane.WARNING_MESSAGE);
                    }
                        
                }
            });
            
            
             paydueAmountButton.addActionListener(new ActionListener() {
                 @Override
                 public void actionPerformed(ActionEvent e) {
                     try {
                         int enteredId = Integer.parseInt(idText.getText());
                         double amountToPay = Double.parseDouble(paidAmountText.getText());
                         boolean found = false;
                         
                         
                         for (GymMember member : memberList) {
                             if (member.id == enteredId) {
                                 found = true;
                                 
                                 if (member instanceof PremiumMember) {
                                     PremiumMember premiumMember = (PremiumMember) member;
                                     String result = premiumMember.payDueAmount(amountToPay);
                                     JOptionPane.showMessageDialog(guiFrame, result, "Payment Info", JOptionPane.INFORMATION_MESSAGE);
                                 } else {
                                     JOptionPane.showMessageDialog(guiFrame, "This member is not a Premium Member.", "Invalid Member", JOptionPane.WARNING_MESSAGE);
                                 }
                                 break;
                                }
                            }
                            
                            if (!found) {
                                JOptionPane.showMessageDialog(guiFrame, "No member found with ID.", "Not Found", JOptionPane.WARNING_MESSAGE);
                            }
                            
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(guiFrame, "Please enter valid numeric ID and amount.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    }
                }
           });

        
        // Make the frame visible
        guiFrame.setVisible(true);
       }
}    