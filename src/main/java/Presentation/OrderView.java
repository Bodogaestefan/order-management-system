package Presentation;

import javax.swing.*;
import java.awt.event.ActionListener;

public class OrderView extends JFrame{
    private JComboBox comboBox1;
    private JComboBox comboBox2;
    private JFormattedTextField fOrder;
    private JButton bOrder;
    private JTable table1;
    private JButton bBack;
    private JPanel OrderView;

    public OrderView(){
        setContentPane(OrderView);
        //setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800,600);
    }

    public void goBackMainO(ActionListener a)
    {
        bBack.addActionListener(a);
    }

    public void order(ActionListener a)
    {
        bOrder.addActionListener(a);
    }

    public String getOrder(){
        return fOrder.getText();
    }
}
