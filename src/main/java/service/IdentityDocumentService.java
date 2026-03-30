package service;

import IdentityDocument.IdentityDocument;
import Logger.BankLogger;
import dao.IdentityDocumentDao;

import java.util.List;

public class IdentityDocumentService {
    private final IdentityDocumentDao identityDocumentDao;
    private static final BankLogger logger = BankLogger.getInstance();

    public IdentityDocumentService(IdentityDocumentDao identityDocumentDao) {
        this.identityDocumentDao = identityDocumentDao;
    }

    public void createIdentityDocument(IdentityDocument identityDocument) {
        identityDocumentDao.create(identityDocument);
        logger.info("Identity document was added to bank system successfully");

    }

    public IdentityDocument getIdentityDocumentById(int id) {
        return identityDocumentDao.read(id);
    }

    public List<IdentityDocument> getAllIdentityDocuments() {
        return identityDocumentDao.readAll();
    }

    public List<IdentityDocument> getIdentityDocumentsByOwner(int ownerId) {
        return identityDocumentDao.findByOwner(ownerId);
    }

    public void updateIdentityDocument(int id, IdentityDocument updatedDocument) {
        identityDocumentDao.update(id, updatedDocument);
    }

    public void deleteIdentityDocument(int id) {
        int owner = getIdentityDocumentById(id).getOwner();
        List<IdentityDocument> clientsDocuments = getIdentityDocumentsByOwner(owner);
        if (clientsDocuments.size() > 1) {
            identityDocumentDao.delete(id);
        }else{
            logger.error("The document could not be deleted. Please add another one first", new IllegalStateException("Delete is not available."));

        }
    }

}
