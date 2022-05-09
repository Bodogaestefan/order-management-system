package BusinessLogic;

import Model.Client;

public class AgeValidator implements BusinessLogic.Validator<Client> {

    @Override
    public void validate(Client client) throws Exception {
        if (client.getAge() <= 0)
            throw new Exception("Please provide a valid age");
    }
}
