import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.Timer;
import javax.swing.JButton;


public class PizzaMain {

    int pizzaCounter, timerSpeed, grandpaNumber, grandpaPrice;
    double perSecond;
    boolean timerOn;
    PizzaHandler pHandler = new PizzaHandler();
    Timer timer;
    MouseHandler mHandler = new MouseHandler();

    UI ui;

    int bakerNumber, bakerPrice;
    boolean bakerUnlocked;

    // wcc stands for World Class Chef
    int wccNumber, wccPrice;
    boolean wccUnlocked;

    int karelNumber, karelPrice;
    boolean karelUnlocked;


    public static void main(String[] args) {
        new PizzaMain();


    }
    public PizzaMain(){
        timerOn = false;
        perSecond = 0;
        pizzaCounter = 0;
        grandpaNumber = 0;
        grandpaPrice = 10;

        bakerNumber = 0;
        bakerPrice = 100;
        bakerUnlocked = false;

        wccNumber = 0;
        wccPrice = 500;
        wccUnlocked = false;

        karelNumber = 0;
        karelPrice = 1000;
        karelUnlocked = false;

        ui = new UI(this);
    }


    public void setTimer(){
        timer = new Timer(timerSpeed, new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                pizzaCounter++;
                ui.counterLabel.setText(pizzaCounter + " pizzas");

                if(bakerUnlocked == false){
                    if(pizzaCounter >= 100){
                        bakerUnlocked = true;
                        ui.button2.setText("Baker " + "(" + bakerNumber + ")");
                    }
                }

                if(wccUnlocked == false){
                    if(pizzaCounter >= 500){
                        wccUnlocked = true;
                        ui.button3.setText("WC Chef  " + "(" + wccNumber + ")");
                    }
                }

                if(karelUnlocked == false){
                    if(pizzaCounter >= 1000){
                        karelUnlocked = true;
                        ui.button4.setText("Karel  " + "(" + karelNumber + ")");
                    }
                }
            }
        });
    }
    public void timerUpdate(){
        if(timerOn){
            timerOn = true;
        }
        else if(timerOn){
            timer.stop();
        }

        String s = String.format("%.2f", perSecond);
        ui.perSecLabel.setText("per second: " + s);
        double speed = 1/perSecond*1000;
        timerSpeed = (int)Math.round(speed);

        setTimer();
        timer.start();
    }

    public class PizzaHandler implements ActionListener{

        public void actionPerformed(ActionEvent event){
            String action = event.getActionCommand();
            switch(action){
                case "pizza":
                    pizzaCounter++;
                    ui.counterLabel.setText(pizzaCounter + " pizzas");
                    break;
                case "Grandpa":
                    if(pizzaCounter >= grandpaPrice){
                        pizzaCounter -= grandpaPrice;
                        grandpaPrice += 5;
                        ui.counterLabel.setText(pizzaCounter + " pizzas");

                        grandpaNumber+= 1;
                        ui.button1.setText("Grandpa " + "(" + grandpaNumber + ")");
                        perSecond += 1;
                        timerUpdate();
                    }
                    else{
                        ui.messageText.setText("You need more pizzas!");
                    }
                    break;
                case "Baker":
                    if(pizzaCounter >= bakerPrice){
                        pizzaCounter -= bakerPrice;

                        bakerNumber += 1;
                        bakerPrice += 25;
                        ui.counterLabel.setText(pizzaCounter + " pizzas");
                        ui.button2.setText("Baker " + "(" + bakerNumber + ")");
                        ui.messageText.setText("Baker\n[price: " + bakerPrice + "]\nEach baker produces 5 pizzas per second");
                        perSecond += 5;
                        timerUpdate();
                    }
                    else{
                        ui.messageText.setText("You need more pizzas!");
                    }
                    break;
                case "World Class Chef":
                    if(pizzaCounter >= wccPrice){
                        pizzaCounter -= wccPrice;

                        wccNumber += 1;
                        wccPrice += 100;
                        ui.counterLabel.setText(pizzaCounter + " pizzas");
                        ui.button3.setText("WC Chef " + "(" + wccNumber + ")");
                        ui.messageText.setText("World Class Chef\n[price: " + wccPrice + "]\nEach World Class Chef produces 10 pizzas per second");
                        perSecond += 10;
                        timerUpdate();
                    }
                    else{
                        ui.messageText.setText("You need more pizzas!");
                    }
                    break;
                case "Karel":
                    if(pizzaCounter >= karelPrice){
                        pizzaCounter -= karelPrice;

                        karelNumber += 1;
                        karelPrice += 100;
                        ui.counterLabel.setText(pizzaCounter + " pizzas");
                        ui.button4.setText("Karel " + "(" + karelNumber + ")");
                        ui.messageText.setText("Karel\n[price: " + karelPrice + "]\nEach Karel produces 25 pizzas per second");
                        perSecond += 25;
                        timerUpdate();
                    }
                    else{
                        ui.messageText.setText("You need more pizzas!");
                    }
                    break;
            }
        }
    }

    public class MouseHandler implements MouseListener{
        @Override
        public void mouseClicked(MouseEvent e){

        }

        @Override
        public void mousePressed(MouseEvent e){

        }
        @Override
        public void mouseReleased(MouseEvent e){

        }

        @Override
        public void mouseEntered(MouseEvent e){

            JButton button = (JButton)e.getSource();

            if(button == ui.button1){
                ui.messageText.setText("Grandpa\n[price: " + grandpaPrice + "]\nEach Grandpa produces 1 pizza per second");
            }
            else if(button == ui.button2){
                if(!bakerUnlocked) {
                    ui.messageText.setText("This item is currently locked!");
                } else{
                    ui.messageText.setText("Baker\n[price: " + bakerPrice + "]\nEach baker produces 5 pizzas per second");
                }
            }
            else if(button == ui.button3){
                if(!wccUnlocked) {
                    ui.messageText.setText("This item is currently locked!");
                } else{
                    ui.messageText.setText("World Class Chef\n[price: " + wccPrice + "]\nEach World Class Chef produces 10 pizzas per second");
                }
            } else if(button == ui.button4){
                if(!karelUnlocked) {
                    ui.messageText.setText("This item is currently locked!");
                } else{
                    ui.messageText.setText("Karel\n[price: " + karelPrice + "]\nEach Karel produces 25 pizzas per second");
                }
            }
        }

        @Override
        public void mouseExited(MouseEvent e){

            JButton button = (JButton)e.getSource();
            if(button == ui.button1){
                ui.messageText.setText(null);
            }
            else if(button == ui.button2){
                ui.messageText.setText(null);
            }
            else if(button == ui.button3){
                ui.messageText.setText(null);
            }
            else if(button == ui.button4){
                ui.messageText.setText(null);
            }
        }
    }
}