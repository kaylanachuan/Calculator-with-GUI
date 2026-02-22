import javax.swing.*; //gui
import java.awt.*; //graphics
import java.awt.event.*; //user actions

public class calc {
    static double num1 = 0;
    static String op = "";
    public static void main(String[] args){
        JFrame frame = new JFrame("mini calculator"); //opens the window
        frame.setSize(500, 500);
        frame.setLayout(null);

        JTextField display = new JTextField();
        display.setBounds(50, 50, 400, 100);
        display.setFont(new Font("Arial", Font.PLAIN, 24));
        display.setHorizontalAlignment(JTextField.RIGHT); //align numbers to right
        display.setEditable(false);
        frame.add(display);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 5, 5)); //layout
        
        //buttons
        String[] buttons = {"7","8","9","/","4","5","6","*","1","2","3","-","0","C","=","+"};
        for(int i = 0; i < buttons.length; i++){
            JButton button = new JButton(buttons[i]);
            button.setFont(new Font("Arial", Font.PLAIN, 18));
            button.setBackground(Color.LIGHT_GRAY);
            button.setForeground(Color.BLUE); //text color
            button.setFocusable(false);

            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e){
                    String value = button.getText();
                    if(value.equals("C")){
                        display.setText("");
                    }
                    else if("+-*/".contains(value)){
                        num1 = Double.parseDouble(display.getText());
                        op = value;
                        display.setText("");
                    }
                    else if(value.equals("=")){
                        double num2 = Double.parseDouble(display.getText());
                        double result = 0;

                        if(op.equals("+")){
                            result = num1 + num2;
                        }
                        else if(op.equals("-")){
                            result = num1 - num2;
                        }
                        else if(op.equals("*")){
                            result = num1 * num2;
                        }
                        else if(op.equals("/")){
                            if(num2 != 0){
                                result = num1/num2;
                            }
                            else{
                                display.setText("Error");
                                return;
                            }
                        }
                        display.setText(String.valueOf(result));
                    }
                    else{
                        display.setText(display.getText() + value + " "); //add buttons to display
                    }
                }
            });
            panel.add(button);

        

        }
        panel.setBounds(50, 160, 400, 300);
        frame.add(panel);



        frame.setVisible(true);

    }
}
