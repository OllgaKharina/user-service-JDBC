package logger;

import java.time.LocalDateTime;

import org.bson.Document;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

public class TestLogger {

    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DB_NAME = "test_logs_db";
    private static final String COLLECTION_NAME = "test_logs";

    public static void log(String testName, String action, String result) {
        try (MongoClient client = MongoClients.create(CONNECTION_STRING)) {

            MongoDatabase database = client.getDatabase(DB_NAME);
            MongoCollection<Document> collection = database.getCollection(COLLECTION_NAME);

            Document logEntry = new Document()
                    .append("testName", testName)
                    .append("action", action)
                    .append("result", result)
                    .append("timestamp", LocalDateTime.now().toString());

            collection.insertOne(logEntry);
        }
    }

    public static void clearLogs() {
        try (MongoClient client = MongoClients.create(CONNECTION_STRING)) {
            client.getDatabase(DB_NAME)
                    .getCollection(COLLECTION_NAME)
                    .deleteMany(new Document());
        }
    }
}