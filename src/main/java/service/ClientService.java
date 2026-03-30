package service;

import Account.Account;
import Client.Client;
import IdentityDocument.IdentityDocument;
import Logger.BankLogger;
import dao.AccountDao;
import dao.ClientDao;
import dao.IdentityDocumentDao;

import java.util.List;

public class ClientService {


    private final ClientDao clientDao;
    private AccountService accountService;
    private IdentityDocumentService identityDocumentService = new IdentityDocumentService(new IdentityDocumentDao());;


    private static final BankLogger logger = BankLogger.getInstance();

    public ClientService(ClientDao clientDao, AccountService accountService) {
        this.clientDao = clientDao;
        this.accountService = accountService;
    }

    public void clientCreation(Client client, Account account){
        clientDao.createClient(client);
        accountService.createAccount(account);
        logger.info("Client was added to bank system successfully");

    }

    public void createClient(Client client) {

        clientDao.create(client);
    }

    public Client getClientById(int id) {
        Client client = clientDao.read(id);
        client.setIdentityDocuments(identityDocumentService.getIdentityDocumentsByOwner(id));
        return client;

    }

    public List<Client> getAllClients() {
        List<Client> clients = clientDao.readAll();
        for (Client client: clients) {
            client.setIdentityDocuments(identityDocumentService.getIdentityDocumentsByOwner(client.getId()));
        }
        return clients;
    }

    public Client getClientByEmail(String email) {
        return clientDao.findByEmail(email);

    }

    public void updateClient(int id, Client updatedClient) {
        clientDao.update(id, updatedClient);
    }

    public void deleteClient(int id) {
        clientDao.delete(id);
    }

    public void addAccount(Account account){
        accountService.createAccount(account);
    }

    public List<Account> getClientsAccounts(String email){

        return accountService.getAccountsByOwnerId(getClientByEmail(email).getId());

    }
    public List<IdentityDocument> getIdentityDocuments(int clientId){
        return  identityDocumentService.getIdentityDocumentsByOwner(clientId);
    }
    public Account getClientsAccountByAccountNumber(String accountNumber){
        return accountService.getAccountByAccountNumber(accountNumber);
    }
    public void addIdentityDocument(IdentityDocument identityDocument) {
        identityDocumentService.createIdentityDocument(identityDocument);
    }
    public IdentityDocumentService getIdentityDocumentService() {
        return identityDocumentService;
    }
}
