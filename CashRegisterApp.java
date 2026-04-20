/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cashregisterapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


/**
 *
 * @author Thobie
 */
public class CashRegisterApp extends JFrame  {

private JLabel mainTitle;
private JComboBox<String>chipsComboBox;
private JComboBox<String>fishComboBox;
private JCheckBox coolDrinkCheckBox;
private JCheckBox rollsCheckBox;
private JTextField quantityTextField;
private JTextField quantityTextField2;
private JTextField quantityTextField3;
private JTextField quantityTextField4;
private JTextField totalTextField;
private JTextField amountPaidTextField;
private JTextField changeTextField;
private JButton processButton;


public CashRegisterApp(){

setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

JPanel panel = new JPanel();
JPanel panel2 = new JPanel();
JPanel panel3 = new JPanel();
Font font = new Font("MV Boli",Font.ITALIC,18);

 
JLabel mainTitle = new JLabel("Fish and Chips Tuck Shop");

chipsComboBox = new JComboBox<>(new String[]{"Small", "Medium", "Large"});
fishComboBox = new JComboBox<>(new String[]{"Snoek", "Hake"});

coolDrinkCheckBox = new JCheckBox("Cool Drink");
rollsCheckBox = new JCheckBox("Rolls");

quantityTextField = new JTextField(2);
quantityTextField2 = new JTextField(2);
quantityTextField3 = new JTextField(2);
quantityTextField4 = new JTextField(2);
totalTextField = new JTextField(10);
amountPaidTextField = new JTextField(10);
changeTextField = new JTextField(10);

processButton = new JButton("Process");
processButton.addActionListener(new ActionListener(){
@Override
public void actionPerformed(ActionEvent e){
calculateTotalAndChange();
}
});
panel.setLayout(new FlowLayout(FlowLayout.CENTER,10,5));
   panel.add(mainTitle);
    mainTitle.setFont(font);
   add(panel,BorderLayout.NORTH);
     ;

panel2.setLayout(new GridBagLayout());
GridBagConstraints GRD  = new GridBagConstraints();
   GRD.insets = new Insets(38,2,0,30);
   GRD.anchor= GridBagConstraints.FIRST_LINE_START;
   
 GRD.gridx=0;GRD.gridy=0;panel2.add(new JLabel("Chips"),GRD);
    GRD.gridx=1;GRD.gridy=0;panel2.add(chipsComboBox,GRD);
    
    GRD.gridx=30;GRD.gridy=0;panel2.add(coolDrinkCheckBox,GRD);
    
    GRD.gridx=29;GRD.gridy=4;panel2.add(new JLabel("Qty"),GRD);
    GRD.gridx=30;GRD.gridy=4;panel2.add(quantityTextField2,GRD);
    
    GRD.gridx=30;GRD.gridy=8;panel2.add(rollsCheckBox,GRD);
    
    GRD.gridx=29;GRD.gridy=12;panel2.add(new JLabel("Qty"),GRD);
    GRD.gridx=30;GRD.gridy=12;panel2.add(quantityTextField4,GRD);
    
    
    GRD.gridx=0;GRD.gridy=4;panel2.add(new JLabel("Qty"),GRD);
    GRD.gridx=1;GRD.gridy=4; panel2.add(quantityTextField,GRD);
    
    GRD.gridx=0;GRD.gridy=8; panel2.add(new JLabel("Fish"),GRD);
    GRD.gridx=1;GRD.gridy=8; panel2.add(fishComboBox,GRD);
    
    GRD.gridx=0;GRD.gridy=12; panel2.add(new JLabel("Qty"),GRD);
    GRD.gridx=1;GRD.gridy=12; panel2.add(quantityTextField3,GRD);
    
    GRD.gridx=0;GRD.gridy=16; panel2.add(new JLabel("Total"),GRD);
    GRD.gridx=1;GRD.gridy=16; panel2.add(totalTextField,GRD);
    
    GRD.gridx=0;GRD.gridy=20; panel2.add(new JLabel("Amount Paid"),GRD);
    GRD.gridx=1;GRD.gridy=20; panel2.add(amountPaidTextField,GRD);
    
    GRD.gridx=0;GRD.gridy=24; panel2.add(new JLabel("Change Amt"),GRD);
    GRD.gridx=1;GRD.gridy=24; panel2.add(changeTextField,GRD);
 
 add(panel2,BorderLayout.WEST);

panel3.setLayout(new FlowLayout(FlowLayout.CENTER,20,15));
panel3.add(processButton);
add(panel3,BorderLayout.SOUTH);

pack();
setVisible(true);
}

private void calculateTotalAndChange(){

String selectedChips = (String)
chipsComboBox.getSelectedItem();
int Qty = Integer.parseInt(quantityTextField.getText());
String selectedFish = (String)
fishComboBox.getSelectedItem();
int Qty2 = Integer.parseInt(quantityTextField2.getText());
boolean hasCoolDrink = coolDrinkCheckBox.isSelected();
int Qty3 = Integer.parseInt(quantityTextField3.getText());
boolean hasRolls = rollsCheckBox.isSelected();
int Qty4 = Integer.parseInt(quantityTextField4.getText());

double totalPrice = calculatePrice(selectedChips,selectedFish, hasCoolDrink, hasRolls, Qty, Qty2, Qty3,Qty4);

totalTextField.setText(String.valueOf(totalPrice));

double amountPaid = Double.parseDouble(amountPaidTextField.getText());
double change = amountPaid - totalPrice;

changeTextField.setText(String.valueOf(change));
}

private double calculatePrice(String chips, String fish, boolean hasCoolDrink, boolean hasRolls, int Qty, int Qty2, int Qty3, int Qty4){

double chipsPrice = 0 ;
if(chips.equals("Small")){
chipsPrice = 15*Qty;
} 
else if(chips.equals("Medium")){
chipsPrice = 20*Qty;
}
else if(chips.equals("Large")){
chipsPrice = 25*Qty;
}

double fishPrice = 0;
if(fish.equals("Snoek")){
fishPrice = 40*Qty2;
} 
else if(fish.equals("Hake")){
fishPrice = 45*Qty2;
}

double coolDrinkPrice = 10 * Qty3;
double rollsPrice = 2.50 * Qty4;

double totalPrice = (chipsPrice+ fishPrice);

if(hasCoolDrink){
totalPrice += coolDrinkPrice;
}

if(hasRolls){
totalPrice += rollsPrice;
}

return totalPrice;
}

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable(){
        @Override
    public void run(){
    new CashRegisterApp();
}
});
    }
    
}
