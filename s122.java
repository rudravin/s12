import java.awt.event.*;
import javax.swing.*;
import java.awt.*;

class MyCalculator1 implements ActionListener {
    JFrame f;
    JTextField t;
    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b0,bdiv,bmul,bsub,badd,bdec,beq,bdel,bclr;
    static double a=0, b=0, result=0;
    static int operator=0;

    MyCalculator1() {
        f = new JFrame("Calculator");
        f.setSize(400,500);

        t = new JTextField();
        f.add(t, BorderLayout.NORTH);

        JPanel p = new JPanel();
        p.setLayout(new GridLayout(5,4));

        b1 = new JButton("1");
         b2 = new JButton("2");
          b3 = new JButton("3"); 
          badd = new JButton("+");
        b4 = new JButton("4"); 
        b5 = new JButton("5"); 
        b6 = new JButton("6"); 
        bsub = new JButton("-");
        b7 = new JButton("7");
         b8 = new JButton("8"); 
         b9 = new JButton("9");
          bmul = new JButton("*");
        b0 = new JButton("0"); 
        bdec = new JButton(".");
         beq = new JButton("=");
          bdiv = new JButton("/");
        bdel = new JButton("Delete");
         bclr = new JButton("Clear");

        JButton[] buttons = {b7,b8,b9,bdiv,b4,b5,b6,bmul,b1,b2,b3,bsub,bdec,b0,beq,badd,bdel,bclr};
        for(JButton btn : buttons) {
            p.add(btn);
            btn.addActionListener(this);
        }

        f.add(p, BorderLayout.CENTER);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == b1) 
        t.setText(t.getText()+"1");
        if(e.getSource() == b2)
         t.setText(t.getText()+"2");
        if(e.getSource() == b3)
         t.setText(t.getText()+"3");
        if(e.getSource() == b4) 
        t.setText(t.getText()+"4");
        if(e.getSource() == b5) 
        t.setText(t.getText()+"5");
        if(e.getSource() == b6) 
        t.setText(t.getText()+"6");
        if(e.getSource() == b7)
         t.setText(t.getText()+"7");
        if(e.getSource() == b8) 
        t.setText(t.getText()+"8");
        if(e.getSource() == b9) 
        t.setText(t.getText()+"9");
        if(e.getSource() == b0)
         t.setText(t.getText()+"0");
        if(e.getSource() == bdec) 
        t.setText(t.getText()+".");

        if(e.getSource() == badd)
         {
             a = Double.parseDouble(t.getText());
             operator=1; 
             t.setText(""); 
            }
        if(e.getSource() == bsub) 
        {
             a = Double.parseDouble(t.getText());
              operator=2; t.setText("");
             }
        if(e.getSource() == bmul) 
        {
             a = Double.parseDouble(t.getText());
              operator=3;
               t.setText("");
            }
        if(e.getSource() == bdiv)
         {
             a = Double.parseDouble(t.getText());
              operator=4;
               t.setText("");
             }

        if(e.getSource() == beq) {
            b = Double.parseDouble(t.getText());
            switch(operator) {
                case 1: result=a+b; break;
                case 2: result=a-b; break;
                case 3: result=a*b; break;
                case 4: result=a/b; break;
                default: result=0;
            }
            t.setText(""+result);
        }

        if(e.getSource() == bclr) t.setText("");
        if(e.getSource() == bdel) {
            String s = t.getText();
            t.setText(s.length()>0 ? s.substring(0,s.length()-1) : "");
        }
    }

    public static void main(String[] args) {
        new MyCalculator1();
    }
}
