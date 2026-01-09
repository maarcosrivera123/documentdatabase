package test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.bson.Document;

import util.MongodbConnector;

/**
 * We test here if the singleton design in our project 
 * works the same as in an concurrent environment
 */
public class DBConnectorConcurrencyTest {

	public static void main(String[] args) {
		//1 Create a group of reusable threads
		ExecutorService executor = Executors.newFixedThreadPool(13);
		
		//2 Submit 80 tasks to the threads
		for (int i = 0; i < 20; i++) {
			executor.submit(()->{
//				System.out.println("the connector object" + MongodbConnector.getInstance());
				final MongodbConnector connector = MongodbConnector.getInstance();
				System.out.println("the connector object" + connector);
				System.out.println("number of documents = " + connector.getDatabase().getCollection("users").countDocuments());
				
//				MongodbConnector.getInstance().getDatabase().listCollections().forEach((Document d) -> {System.out.println(d.toString());});
			});
		}
		
		executor.shutdown();
		
	}
}
