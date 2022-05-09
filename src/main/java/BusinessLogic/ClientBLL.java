package BusinessLogic;

import DataAccess.ClientDAO;
import Model.Client;

public class ClientBLL {
    private ClientDAO clientDAO;
    public ClientBLL(){
        clientDAO = new ClientDAO();
    }
    public Client insert(Client c) throws Exception {
        AgeValidator agev = new AgeValidator();
        agev.validate(c);
        clientDAO.insert(c);

        return c;
    }

}
