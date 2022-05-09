package Model;

import Connection.ConnectionFactory;
import DataAccess.AbstractDAO;
import Presentation.ClientView;
import Presentation.MainView;
import DataAccess.ClientDAO;

import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        MainView mainView = new MainView();
        Client client;
        int id=1;
        ClientDAO clientDAO = new ClientDAO();
        client = clientDAO.findById(id);
        ClientView cl = new ClientView();

    }
}
