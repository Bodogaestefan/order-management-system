package Presentation;

import javax.swing.*;

public class TableView extends JFrame{
    private JPanel tableView;

    public JPanel getTableView() {
        return tableView;
    }

    public TableView(){
        setContentPane(tableView);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(1000,1000);

    }
}
