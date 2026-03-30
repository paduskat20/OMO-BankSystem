package dao;

import Account.Account;
import Client.Client;

import javax.persistence.NoResultException;
import java.util.ArrayList;
import java.util.List;

public class ClientDao extends BaseDao<Client>{
    public ClientDao() {
        super("src/main/resources/data/clients.json", Client.class);
    }
    public Client findByEmail(String email) {
        List<Client> clients = readAll();
        for (Client client : clients) {
            if (client.getEmail().equals(email)) {
                return client;

            }
        }
        throw new NoResultException("Client with email " + email + " not found");
    }

    public void createClient(Client client) {
        if (!isClientExists(client)) {
            create(client);
        } else {
            System.out.println("Client with the same email already exists");
            // Можно бросить исключение или сделать что-то другое в случае дубликата
        }
    }

    private boolean isClientExists(Client newClient) {
        List<Client> existingClients = readAll();
        // Проверяем уникальность по email
        return existingClients.stream().anyMatch(client -> client.getEmail().equals(newClient.getEmail()));
    }




    @Override
    protected int getId(Client client) {
        return client.getId();
    }

}
