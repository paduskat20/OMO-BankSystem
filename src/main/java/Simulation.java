import Account.*;
import Account.CheckingAccount.CheckingAccountFactory;
import Account.CheckingAccount.CheckingAccountFactoryImpl;
import Account.SavingAccount.InterestAdding;
import Account.SavingAccount.SavingAccountFactoryImpl;
import Account.SavingAccount.SavingsAccountFactory;
import Client.Client;
import Currency.CurrencyType;
import IdentityDocument.IdentityDocument;
import Transaction.Transaction;
import dao.AccountDao;
import dao.ClientDao;
import service.*;
import Transaction.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Simulation {
    public static void main(String[] args) {

//_______________________________________________Before_all_____________________________________________________________

        CheckingAccountFactory checkingAccountFactory = new CheckingAccountFactoryImpl();
        SavingsAccountFactory savingsAccountFactory = new SavingAccountFactoryImpl();


        AccountService accountService = new AccountService(new AccountDao());
        ClientService clientService = new ClientService(new ClientDao(), accountService);

//Please, feel all empty String
        //For checking currency dynamic rate change we have test

        //executor for saving accounts
//        InterestAdding interestAdding = new InterestAdding(accountService);
//        interestAdding.startAccrualTask();




//_____________________________________Part_1_:__banker's_(admin)_functionality_________________________________________

        //________Adding_new_client_to_system________

//        //Client creation
//        Client client = new Client("Steve", "Smith", LocalDate.of(1989, 5, 20), "steve.smith@example.com", "9876543260","1jbdbsk");
//
//        //Checking account creation example
//        Account checkingAccount = checkingAccountFactory.createCheckingAccount(
//                "9876543272",
//                LocalDateTime.now(),
//                LocalDateTime.now().plusYears(5),
//                client.getId(),
//                CurrencyType.CZK,
//                BigDecimal.valueOf(0.0)
//        );
//        //Saving account creation example
//        Account savingsAccountAccount = savingsAccountFactory.createSavingsAccount(
//                "1234567894",
//                LocalDateTime.now(),
//                LocalDateTime.now().plusYears(5),
//                client.getId(), CurrencyType.EUR,
//                BigDecimal.valueOf(0.05),
//                BigDecimal.valueOf(0.025),
//                30) ;
//
//
//        //Identity card creation example
//                IdentityDocument identityCard = new IdentityDocument(
//                "987654321",
//                LocalDate.of(2022, 1, 1),
//                LocalDate.of(2032, 1, 1),
//                "1234567890",
//                        client.getId()
//        );
//        //Passport creation example
//                IdentityDocument passport = new IdentityDocument(
//                "123456789",              // Номер
//                LocalDate.of(2022, 1, 1),  // Дата начала действия
//                LocalDate.of(2032, 1, 1),  // Дата окончания действия
//                "US",                     // Код страны
//                "Tourist",                // Виза (пример)
//                24                         // Владелец (пример)
//        );
//
//
//
//        //Add client
//        clientService.clientCreation(client,checkingAccount );
//        clientService.addIdentityDocument(identityCard);
//
//        //You can add more Identity doc
//        clientService.addIdentityDocument(passport);
//
//        //Add account to user
//        clientService.addAccount(savingsAccountAccount);
//
//        //Banker will update and delete accounts and clients
//







//_______________________________________________Before_2_&_3___________________________________________________________



// Take id from client.json. It is inconvenient now, but this problem will disappear after GUI and controllers realisation

        Service service = new Service(getUserEmail(clientService,81 ));


//_________________________________________Part_2_:__client's_functionality_____________________________________________


        //all this functions are available for client after authorization


//    service.clientInfo();
//    service.identityDocumentInfo();
//    service.clientsAccountsInfo();
//    service.clientsAccountInfoByAccountNumber("");
//    service.settingCreditLimit(BigDecimal.valueOf(100), "");
//    service.resetPassword("", "");
    //service.clientsTransactionsForPeriod(LocalDate startDate, LocalDate endDate);






//______________________________Part_3_:__Transactions_functionality_(also_for_client)__________________________________

        //DTO will be created in controller from some form in GUI
        //without Effective date

        TransactionDTO transaction1 = new TransactionDTO("1234567898",
                "1234567875",
                BigDecimal.valueOf(100),
                CurrencyType.CZK,
                TransactionType.ATM,
                "Description");
        //with Effective date
        TransactionDTO transaction2 = new TransactionDTO("1234567898",
                "1234567875",
                BigDecimal.valueOf(100),
                CurrencyType.USD,
                TransactionType.TRANSFER,
                "Description",
                LocalDate.now().plusDays(1));

        //service.newTransaction(transaction1);
        service.newTransaction(transaction1);
    }




    //we did not make GUI. This method is instead of login
    public static String getUserEmail(ClientService clientService, int id){
       return clientService.getClientById(id).getEmail();
    }


}
