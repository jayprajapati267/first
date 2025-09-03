import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    static double num1 = 0;
    static double num2 = 0;
    static TextField tf = new TextField();
    static TextField first = new TextField();
    static int cnt = 0;
    static double total = 0;


    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setVisible(true);
        frame.setLayout(null);
        frame.setSize(500, 620);
        frame.getContentPane().setBackground(Color.BLACK);

        tf.setBounds(10, 100, 460, 130);
        tf.setBackground(new Color(233, 245, 181));
        tf.setFont(new Font("Arial", Font.BOLD, 50));
        tf.setEditable(false);
        first.setBounds(10, 10, 460, 100);
        first.setBackground(new Color(233, 245, 181));
        first.setFont(new Font("Arial", Font.BOLD, 50));
        first.setEditable(false);

        Button ac = new Button("AC");
        ac.setBackground(Color.MAGENTA);
        ac.setForeground(Color.black);
        ac.setFont(new Font("Arial", Font.BOLD, 50));
        ac.setBounds(10, 170, 150, 70);
        ac.addActionListener(e -> operator("AC"));

        Button c = new Button("X");
        c.setBackground(Color.MAGENTA);
        c.setForeground(Color.black);
        c.setFont(new Font("Arial", Font.BOLD, 50));
        c.setBounds(165, 170, 100, 70);
        c.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ct = tf.getText();
                if (!ct.isEmpty()) {
                    tf.setText(ct.substring(0, ct.length() - 1));
                }
            }
        });

        Button per = new Button("%");
        per.setBackground(Color.MAGENTA);
        per.setForeground(Color.black);
        per.setFont(new Font("Arial", Font.BOLD, 50));
        per.setBounds(270, 170, 100, 70);
        per.addActionListener(e -> operator("%"));

        Button devi = new Button("/");
        devi.setBackground(Color.MAGENTA);
        devi.setForeground(Color.black);
        devi.setFont(new Font("Arial", Font.BOLD, 50));
        devi.setBounds(375, 170, 100, 70);
        devi.addActionListener(e -> operator("/"));

        Button multi = new Button("*");
        multi.setBackground(Color.MAGENTA);
        multi.setForeground(Color.black);
        multi.setFont(new Font("Arial", Font.BOLD, 50));
        multi.setBounds(330, 250, 144, 70);
        multi.addActionListener(e -> operator("*"));

        Button bt9 = new Button("9");
        bt9.setBackground(Color.lightGray);
        bt9.setForeground(Color.black);
        bt9.setFont(new Font("Arial", Font.BOLD, 50));
        bt9.setBounds(220, 250, 100, 70);
        bt9.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getvalue("9");
            }
        });

        Button bt8 = new Button("8");
        bt8.setBackground(Color.lightGray);
        bt8.setForeground(Color.black);
        bt8.setFont(new Font("Arial", Font.BOLD, 50));
        bt8.setBounds(115, 250, 100, 70);
        bt8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getvalue("8");
            }
        });

        Button bt7 = new Button("7");
        bt7.setBackground(Color.lightGray);
        bt7.setForeground(Color.black);
        bt7.setFont(new Font("Arial", Font.BOLD, 50));
        bt7.setBounds(10, 250, 100, 70);
        bt7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getvalue("7");
            }
        });

        Button bt4 = new Button("4");
        bt4.setBackground(Color.lightGray);
        bt4.setForeground(Color.black);
        bt4.setFont(new Font("Arial", Font.BOLD, 50));
        bt4.setBounds(10, 330, 100, 70);
        bt4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getvalue("4");
            }
        });

        Button bt5 = new Button("5");
        bt5.setBackground(Color.lightGray);
        bt5.setForeground(Color.black);
        bt5.setFont(new Font("Arial", Font.BOLD, 50));
        bt5.setBounds(115, 330, 100, 70);
        bt5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getvalue("5");
            }
        });


        Button bt6 = new Button("6");
        bt6.setBackground(Color.lightGray);
        bt6.setForeground(Color.black);
        bt6.setFont(new Font("Arial", Font.BOLD, 50));
        bt6.setBounds(220, 330, 100, 70);
        bt6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getvalue("6");
            }
        });

        Button plus = new Button("+");
        plus.setBackground(Color.MAGENTA);
        plus.setForeground(Color.black);
        plus.setFont(new Font("Arial", Font.BOLD, 50));
        plus.setBounds(330, 330, 144, 70);
        plus.addActionListener(e -> operator("+"));

        Button bt3 = new Button("3");
        bt3.setBackground(Color.lightGray);
        bt3.setForeground(Color.black);
        bt3.setFont(new Font("Arial", Font.BOLD, 50));
        bt3.setBounds(220, 410, 100, 70);
        bt3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getvalue("3");
            }
        });

        Button bt2 = new Button("2");
        bt2.setBackground(Color.lightGray);
        bt2.setForeground(Color.black);
        bt2.setFont(new Font("Arial", Font.BOLD, 50));
        bt2.setBounds(115, 410, 100, 70);
        bt2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getvalue("2");
            }
        });

        Button bt1 = new Button("1");
        bt1.setBackground(Color.lightGray);
        bt1.setForeground(Color.black);
        bt1.setFont(new Font("Arial", Font.BOLD, 50));
        bt1.setBounds(10, 410, 100, 70);
        bt1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getvalue("1");
            }
        });

        Button sub = new Button("-");
        sub.setBackground(Color.MAGENTA);
        sub.setForeground(Color.black);
        sub.setFont(new Font("Arial", Font.BOLD, 50));
        sub.setBounds(330, 410, 144, 70);
        sub.addActionListener(e -> operator("-"));

        Button bt0 = new Button("0");
        bt0.setBackground(Color.lightGray);
        bt0.setForeground(Color.black);
        bt0.setFont(new Font("Arial", Font.BOLD, 50));
        bt0.setBounds(10, 490, 100, 70);
        bt0.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getvalue("0");
            }
        });

        Button dot = new Button(".");
        dot.setBackground(Color.yellow);
        dot.setForeground(Color.black);
        dot.setFont(new Font("Arial", Font.BOLD, 55));
        dot.setBounds(115, 490, 159, 70);
        dot.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                getvalue(".");
            }
        });

        Button equl = new Button("=");
        equl.setBackground(Color.MAGENTA);
        equl.setForeground(Color.black);
        equl.setFont(new Font("Arial", Font.BOLD, 55));
        equl.setBounds(280, 490, 192, 70);

        equl.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                num2 = Double.parseDouble(tf.getText());
                tf.setText("");
//                System.out.println(""+num1);
//                System.out.println(""+num2);
//                System.out.println(""+total);

                if (cnt == 1) {
                    total = num1 + num2;
                    tf.setText("" + total);
                } else if (cnt == 2) {
                    tf.setText("" + (num1 - num2));
                } else if (cnt == 3) {
                    tf.setText("" + (num1 * num2));
                } else if (cnt == 4) {
                    tf.setText("" + (num1 / num2));
                } else if (cnt == 5) {
                    tf.setText("" + (num1 % num2));
                }
            }
        });

        frame.add(equl);
        frame.add(dot);
        frame.add(bt0);
        frame.add(sub);
        frame.add(bt1);
        frame.add(bt2);
        frame.add(bt3);
        frame.add(plus);
        frame.add(bt6);
        frame.add(bt5);
        frame.add(bt4);
        frame.add(bt8);
        frame.add(bt7);
        frame.add(bt9);
        frame.add(multi);
        frame.add(devi);
        frame.add(per);
        frame.add(c);
        frame.add(ac);
        frame.add(tf);
        frame.add(first);


    }

    private static void operator(String s) {
        //  a + b +  c = a + b  + d = c +d  , e = d +e + +
        //12+12=24+12=36

         double temp = 0;
        temp = num1;
        num1 = Double.parseDouble(tf.getText());
        tf.setText("");

//        System.out.println(""+temp);
//        num1=num1+temp;
//        System.out.println(""+num1);

        if (s.equals("+")) {
            if (cnt == 1) {
                num1 = num1 + temp;
                System.out.println("" + num1);
            }
        } else if (s.equals("-")) {
            cnt = 2;
        } else if (s.equals("*")) {
            cnt = 3;
        } else if (s.equals("/")) {
            cnt = 4;
        } else if (s.equals("%")) {
            cnt = 5;
        } else if (s.equals("AC")) {
            tf.setText("");
            num1 = 0;
            num2 = 0;
            cnt = 0;
        }
        first.setText("" + num1);
    }

    private static void getvalue(String number) {
        tf.setText(tf.getText() + number);
    }
}

