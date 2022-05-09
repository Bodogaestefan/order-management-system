package Presentation;

import javax.swing.*;
import java.awt.event.ActionListener;

public class MainView extends JFrame{
    private JLabel lTitle;
    private JButton bClients;
    private JButton bProducts;
    private JButton bOrders;
    private JPanel mainPanel;

    public MainView(){
        setContentPane(mainPanel);
        setVisible(true);
        setSize(500,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);


    }

    public void showProductsListner(ActionListener a)
    {
        bProducts.addActionListener(a);
    }
    public void showClientsListner(ActionListener a)
    {
        bClients.addActionListener(a);
    }
    public void showOrdersListner(ActionListener a)
    {
        bOrders.addActionListener(a);
    }
}
