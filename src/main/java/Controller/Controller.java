package Controller;

import DataAccess.ClientDAO;
import DataAccess.ProductDAO;
import Model.Client;
import Model.Product;
import Presentation.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Controller {

    private MainView mainView;
    private OrderView orderView;
    private ClientView clientView;
    private ProductView productView;

    public Controller(MainView mainView, OrderView orderView, ClientView clientView, ProductView productView) {
        this.mainView = mainView;
        this.orderView = orderView;
        this.clientView = clientView;
        this.productView = productView;


        mainView.showProductsListner(new ShowProductsView());
        mainView.showClientsListner(new ShowsClientsView());
        mainView.showOrdersListner(new ShowOrdersView());
        orderView.goBackMainO(new GoToMainP());
        productView.goBackMainP(new GoToMainP());
        clientView.goBackMainC(new GoToMainP());
        clientView.addClient(new InsertClient());
        clientView.editClient(new EditClient());
        clientView.removeClient(new RemoveClient());
        productView.addProduct(new InsertProduct());
        productView.editProduct(new EditProduct());
        productView.removeProduct(new RemoveProduct());
        orderView.order(new Order());


    }

    private class ShowProductsView implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent a){
            mainView.setVisible(false);
            productView.setVisible(true);
        }
    }
    private class ShowsClientsView implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent a){
            mainView.setVisible(false);
            clientView.setVisible(true);
            ClientDAO clientDAO = new ClientDAO();
            try {
                clientDAO.viewAllClients(clientView);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    private class ShowOrdersView implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent a){
            mainView.setVisible(false);
            orderView.setVisible(true);
        }
    }
    private class GoToMainP implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent a){
            mainView.setVisible(true);
            orderView.setVisible(false);
            productView.setVisible(false);
            clientView.setVisible(false);
        }
    }

    private class InsertClient implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent a){
            try {
                ClientDAO clientDAO = new ClientDAO();
                int ID = clientView.getId();
                System.out.println(ID);
                Client client = new Client(ID, clientView.getName(), clientView.getAge(), clientView.getAddress());
                System.out.println(client.toString());
                clientDAO.insert(client);
                List<Client> clienti = clientDAO.findAll();

                for(Client c : clienti) {
                    System.out.println(c.toString());
                }
            } catch (Exception exception) {
                JOptionPane.showMessageDialog(mainView, "Invalid data");
            }

        }
    }

    private class InsertProduct implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent a){
            try {
                ProductDAO productDAO = new ProductDAO();
                Product product = new Product(productView.getId(), productView.getName(), productView.getStock(), productView.getPrice());
                System.out.println(product.toString());
                productDAO.insert(product);
                List<Product>  products= productDAO.findAll();
                for(Product p : products) {
                    System.out.println(p.toString());
                }
            } catch (Exception exception) {
                JOptionPane.showMessageDialog(mainView, "Invalid data");
            }
        }
    }

    private class Order implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent a){
            try {
                System.out.println(orderView.getOrder());
            } catch (Exception exception) {
                JOptionPane.showMessageDialog(mainView, "Invalid data");
            }

        }
    }

    private class EditClient implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent a){
            try {
                ClientDAO clientDAO = new ClientDAO();
                int ID = clientView.getId();
                System.out.println(ID);
                Client client = new Client(ID, clientView.getName(), clientView.getAge(), clientView.getAddress());
                System.out.println(client.toString());
                clientDAO.update(client);
                List<Client> clienti = clientDAO.findAll();
                for(Client c : clienti) {
                    System.out.println(c.toString());
                }            } catch (Exception exception) {
                JOptionPane.showMessageDialog(mainView, "Invalid data");
            }

        }
    }

    private class RemoveClient implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent a){
            try {
                ClientDAO clientDAO = new ClientDAO();
                int id = clientView.getId();
                Client c = clientDAO.findById(id);
                clientDAO.delete(c);
                List<Client> clienti = clientDAO.findAll();
                for(Client client : clienti) {
                    System.out.println(client.toString());
                }
            } catch (Exception exception) {
                JOptionPane.showMessageDialog(mainView, "Invalid data");
            }

        }
    }

    private class EditProduct implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent a){
            try {
                ProductDAO productDAO = new ProductDAO();
                Product product = new Product(productView.getId(), productView.getName(), productView.getStock(), productView.getPrice());
                System.out.println(product.toString());
                productDAO.update(product);
                List<Product> products = productDAO.findAll();
            } catch (Exception exception) {
                JOptionPane.showMessageDialog(mainView, "Invalid data");
            }

        }
    }

    private class RemoveProduct implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent a){
            try {
                ProductDAO productDAO = new ProductDAO();
                Product product = new Product(productView.getId(), productView.getName(), productView.getStock(), productView.getPrice());
                System.out.println(product.toString());
                productDAO.delete(product);
                List<Product> products = productDAO.findAll();            } catch (Exception exception) {
                JOptionPane.showMessageDialog(mainView, "Invalid data");
            }

        }
    }


}
