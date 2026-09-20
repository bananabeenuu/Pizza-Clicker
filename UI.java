import javax.swing.*;
import java.awt.*;

public class UI {

    JFrame window = new JFrame();
    JLabel counterLabel, perSecLabel;
    JButton button1, button2, button3, button4;
    Font font1, font2;
    JTextArea messageText;


    public UI(PizzaMain main){
        createFont();
        createUI(main);
    }
    public void createFont(){
        font1 = new Font("Comic Sans MS", Font.PLAIN, 32);
        font2 = new Font("Comic Sans MS", Font.PLAIN, 15);
    }

    public void createUI(PizzaMain main){
        JFrame window = new JFrame();
        window.setSize(800, 600);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.getContentPane().setBackground(Color.orange);
        window.setLayout(null);

        JPanel pizzaPanel = new JPanel();
        pizzaPanel.setBounds(40, 170, 400, 400);
        pizzaPanel.setBackground(Color.orange);
        window.add(pizzaPanel);

        ImageIcon pizza = new ImageIcon(getClass().getClassLoader().getResource("pixel_pizza.png"));
        JButton pizzaButton = new JButton();
        pizzaButton.setBackground(null);
        pizzaButton.setFocusPainted(false);
        pizzaButton.setContentAreaFilled(false);
        pizzaButton.setBorder(null);
        pizzaButton.setIcon(pizza);
        pizzaButton.addActionListener(main.pHandler);
        pizzaButton.setActionCommand("pizza");
        pizzaPanel.add(pizzaButton);


        JPanel counterPanel = new JPanel();
        counterPanel.setBounds(100, 75, 200, 100);
        counterPanel.setBackground(null);
        counterPanel.setLayout(new GridLayout(2, 1));
        window.add(counterPanel);

        counterLabel = new JLabel(main.pizzaCounter + " Pizza");
        counterLabel.setForeground(Color.white);
        counterLabel.setFont(font1);
        counterPanel.add(counterLabel);


        perSecLabel = new JLabel();
        perSecLabel.setForeground(Color.white);
        perSecLabel.setFont(font2);
        counterPanel.add(perSecLabel);

        JPanel itemPanel = new JPanel();
        itemPanel.setBounds(500, 170, 250, 250);
        itemPanel.setBackground(Color.orange);
        itemPanel.setLayout(new GridLayout(4, 1));
        window.add(itemPanel);

        button1 = new JButton("Grandpa");
        button1.setFont(font1);
        button1.setFocusPainted(false);
        button1.addActionListener(main.pHandler);
        button1.setActionCommand("Grandpa");
        button1.addMouseListener(main.mHandler);
        itemPanel.add(button1);

        button2 = new JButton("?");
        button2.setFont(font1);
        button2.setFocusPainted(false);
        button2.addActionListener(main.pHandler);
        button2.addMouseListener(main.mHandler);
        button2.setActionCommand("Baker");
        itemPanel.add(button2);

        button3 = new JButton("?");
        button3.setFont(font1);
        button3.setFocusPainted(false);
        button3.addActionListener(main.pHandler);
        button3.addMouseListener(main.mHandler);
        button3.setActionCommand("World Class Chef");
        itemPanel.add(button3);

        button4 = new JButton("?");
        button4.setFont(font1);
        button4.setFocusPainted(false);
        button4.addActionListener(main.pHandler);
        button4.addMouseListener(main.mHandler);
        button4.setActionCommand("Karel");
        itemPanel.add(button4);

        JPanel messagePanel = new JPanel();
        messagePanel.setBounds(500, 70, 250, 250);
        messagePanel.setBackground(Color.orange);
        window.add(messagePanel);

        messageText = new JTextArea();
        messageText.setBounds(500, 70, 250, 150);
        messageText.setForeground(Color.white);
        messageText.setBackground(Color.orange);
        messageText.setFont(font2);
        messageText.setLineWrap(true);
        messageText.setWrapStyleWord(true);
        messageText.setEditable(false);
        messagePanel.add(messageText);


        window.setVisible(true);

    }
}
