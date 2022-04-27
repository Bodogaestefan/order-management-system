package BusinessLogic;

public class ClientDLL {
    int clientId;
    String clientName;
    int clientAge;
    String clientAddress;

    public ClientDLL(int clientId, String clientName, int clientAge, String clientAddress) {
        this.clientId = clientId;
        this.clientName = clientName;
        this.clientAge = clientAge;
        this.clientAddress = clientAddress;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public int getClientAge() {
        return clientAge;
    }

    public void setClientAge(int clientAge) {
        this.clientAge = clientAge;
    }

    public String getClientAddress() {
        return clientAddress;
    }

    public void setClientAddress(String clientAddress) {
        this.clientAddress = clientAddress;
    }
}
