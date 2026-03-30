package dao;

import Client.Client;
import Logger.BankLogger;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.*;

public abstract class BaseDao<T> {

    private final String filePath;
    private final ObjectMapper objectMapper;
    protected final Class<T> type;
    private static final BankLogger logger = BankLogger.getInstance();

    public BaseDao(String filePath, Class<T> type) {
        this.type = type;
        this.filePath = filePath;
        this.objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());


    }

    public void create(T entity) {
        List<T> entities = readAll();
        entities.add(entity);
        saveAll(entities);
    }

    public T read(int id) {
        List<T> entities = readAll();
        for (T entity : entities) {
            if (getId(entity) == id) {
                return entity;
            }
        }
        return null;
    }

    protected abstract int getId(T entity);


    //    public List<T> readAll() {
//        try {
//            File file = new File(filePath);
//            if (!file.exists()) {
//                file.createNewFile();
//                saveAll(new ArrayList<>());
//            }
//            List<T> entities = objectMapper.readValue(file, objectMapper.getTypeFactory().constructCollectionType(List.class, type));
//            if (entities == null) {
//                return new ArrayList<>();
//            }
//            return entities;
//        } catch (IOException e) {
//            e.printStackTrace();
//            return new ArrayList<>();
//        }
//    }
    public List<T> readAll() {
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                return new ArrayList<>();
            }
            List<T> entities = objectMapper.readValue(file, objectMapper.getTypeFactory().constructCollectionType(List.class, type));
            if (entities == null) {
                return new ArrayList<>();
            }
            return entities;
        } catch (IOException e) {
            logger.error("Error reading data from file", e);
            return new ArrayList<>();
        }
    }



    public void update(int id, T updatedEntity) {
        List<T> entities = readAll();
        Iterator<T> iterator = entities.iterator();
        while (iterator.hasNext()) {
            T entity = iterator.next();
            if (getId(entity) == id) {
                iterator.remove();
                entities.add(updatedEntity);
                saveAll(entities);
                return;
            }
        }
        logger.error("Element not found", new IllegalArgumentException("Object with id " + id + " not found"));

    }

    public void delete(int id) {
        List<T> entities = readAll();
        Iterator<T> iterator = entities.iterator();
        while (iterator.hasNext()) {
            T entity = iterator.next();
            if (getId(entity) == id) {
                iterator.remove();
                saveAll(entities);
                return;
            }
        }
        logger.error("Element not found", new IllegalArgumentException("Object with id " + id + " not found"));

    }


    private void saveAll(List<T> entities) {
        try {
            Path filePath = Path.of(this.filePath);

            // Clear the file content
            try (PrintWriter writer = new PrintWriter(filePath.toFile())) {
                // Do nothing, just close the writer to clear the file
            }

            List<T> existingEntities = readAll();

            for (T newEntity : entities) {
                // Check if the entity already exists to avoid duplicates
                if (!entityAlreadyExists(newEntity, existingEntities)) {
                    existingEntities.add(newEntity);
                }
            }

            // Write new data to the file
            byte[] jsonData = objectMapper.writeValueAsBytes(existingEntities);
            Files.write(filePath, jsonData, StandardOpenOption.CREATE);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private boolean entityAlreadyExists(T newEntity, List<T> existingEntities) {
        // Реализуйте логику сравнения объектов здесь
        // Возможно, вам потребуется переопределить метод equals в ваших классах

        for (T existingEntity : existingEntities) {
            if (newEntity.equals(existingEntity)) {
                return true; // Объект уже существует
            }
        }

        return false; // Объект не найден
    }

}
