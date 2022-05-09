package Controller;

import Connection.ConnectionFactory;
import DataAccess.AbstractDAO;
import Model.Client;
import Presentation.ClientView;
import Presentation.MainView;
import DataAccess.ClientDAO;
import Presentation.OrderView;
import Presentation.ProductView;

import java.sql.Connection;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MainView mainView = new MainView();
        Client client;
        int id=1;
        ClientDAO clientDAO = new ClientDAO();
       // client = clientDAO.findById(id);

        ClientView clientView = new ClientView();
        OrderView orderView = new OrderView();
        ProductView productView = new ProductView();

        Controller controller = new Controller(mainView,orderView,clientView,productView);
        /*Client c1 = new Client(5,"ionut",21,"pula1");
        clientDAO.insert(c1);
        List<Client> list = clientDAO.findAll();
        for(Client c : list){
            System.out.println(c.toString());
        }*/

    }
}
