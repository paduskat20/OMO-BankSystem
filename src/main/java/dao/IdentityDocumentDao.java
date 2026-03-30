package dao;
import Client.Client;
import IdentityDocument.IdentityDocument;

import javax.persistence.NoResultException;
import java.util.ArrayList;
import java.util.List;

public class IdentityDocumentDao extends BaseDao<IdentityDocument>{
    public IdentityDocumentDao() {
        super("src/main/resources/data/identityDocuments.json", IdentityDocument.class);

    }
    public List<IdentityDocument> findByOwner(int ownerId) {
        List<IdentityDocument> clientDocument = new ArrayList<>();
        List<IdentityDocument> identityDocuments = readAll();
        for (IdentityDocument identityDocument : identityDocuments) {
            if (identityDocument.getOwner()== ownerId) {
                clientDocument.add(identityDocument);
            }
        }
        if (clientDocument.isEmpty()) {
            throw new NoResultException("Client's documents not found");

        } else {
            return clientDocument;
        }
    }
    public List<IdentityDocument> getAllIdentityDocuments() {
        return readAll();
    }

    public void createIdentityDocument(IdentityDocument identityDocument) {
        // Проверка на уникальность по номеру
        if (isNumberUnique(identityDocument.getNumber())) {
            create(identityDocument);
        } else {
            throw new IllegalArgumentException("Identity document with number " + identityDocument.getNumber() + " already exists");
        }
    }

    private boolean isNumberUnique(String number) {
        List<IdentityDocument> existingDocuments = readAll();
        return existingDocuments.stream()
                .noneMatch(document -> document.getNumber().equals(number));
    }

    public void updateIdentityDocument(int id, IdentityDocument updatedDocument) {
        update(id, updatedDocument);
    }

    public void deleteIdentityDocument(int id) {
        delete(id);
    }

    public List<IdentityDocument> getIdentityDocumentsByOwner(int ownerId) {
        return findByOwner(ownerId);
    }

    @Override
    protected int getId(IdentityDocument identityDocument) {
        return identityDocument.getId();
    }

}
