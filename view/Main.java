package view;

import controller.*;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        Controller controller = new Controller();

        int dividendo = Integer.parseInt(JOptionPane.showInputDialog("Insira o dividendo: "));
        int divisor = Integer.parseInt(JOptionPane.showInputDialog("Insira o divisor: "));

        if(divisor == 0){
            System.out.println("Divisor não pode ser zero");
            return;
        }

        int res = controller.divisaoRecursiva(dividendo,divisor);
        System.out.println("Resultado: "+res);

    }
}
