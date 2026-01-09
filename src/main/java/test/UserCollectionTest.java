package test;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Map.Entry;

import org.bson.BsonValue;
import org.bson.Document;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.InsertManyResult;

import util.MongodbConnector;

public class UserCollectionTest {

	public static void main(String[] args) {
		MongoDatabase db = MongodbConnector.getInstance().getDatabase();
		//Create a collection called "users" in the mongo database server 
		db.createCollection("users");
		//Consult the names of all collections that we have created in the database then print them
		db.listCollectionNames().forEach(e -> {System.out.println(e);});
		//Get the object that represents the "users" collection to interact 
		//with the data in the collection of the database
		MongoCollection<Document> userCollection = db.getCollection("users");
		//Create a document object that encapsulates the information of a user
		Document doc = new Document();
		doc.append("name", "manolo")
		.append("createdAt", Instant.now())
		.append("balance", 234)
		.append("email", "manu@gmail.com")
		.append("country", "Spain");
		
		userCollection.insertOne(doc);
		
		Document doc1 = new Document();
		doc1.append("name", "Pablo")
		.append("createdAt", Instant.now())
		.append("balance", 234)
		.append("email", "manu@gmail.com")
		.append("country", "Spain");
		Document doc2 = new Document();
		doc2.append("name", "Vicoria")
		.append("createdAt", Instant.now())
		.append("balance", 234)
		.append("email", "manu@gmail.com")
		.append("country", "Spain");
		Document doc3 = new Document();
		doc3.append("name", "Anna")
		.append("createdAt", Instant.now())
		.append("balance", 234)
		.append("email", "manu@gmail.com")
		.append("country", "Spain");
		ArrayList<Document> docs = new ArrayList<Document>();
		docs.add(doc1);
		docs.add(doc2);
		docs.add(doc3);
		//Receive the data returned by the database
		InsertManyResult result = userCollection.insertMany(docs);
		//The ids returned by the database after the insert operation
		//result.getInsertedIds().entrySet();
		
		//Print the ids returned
		//"Entry" represents a key-value pair in the map/dictionary
		for (Entry<Integer, BsonValue> entry : result.getInsertedIds().entrySet()) {
			//Obtain the key
			Integer key = entry.getKey();
			//Obtain the value
			BsonValue val = entry.getValue();
			//Print in the console the key value pair
			System.out.println("key = " + key + ";" + "value = " + val.asObjectId());
		}
		
//		for (Document e : docs) {
//			System.out.println(e.toJson());
//		}
		
		//Retrieve all the user documents, for each user document we print it 
		//in the format of json
		userCollection.find().forEach(e -> {System.out.println(e.toJson());});
		System.out.println("----------------------------------");
		//Find the documents that meet the condition of the filter
		userCollection.find(Filters.eq("name", "manolo")).forEach(e -> {System.out.println(e.toJson());});
		
		//Delete the first document found that meets the conditions
		DeleteResult delResult = userCollection.deleteOne(Filters.eq("name", "manolo"));
		System.out.println(delResult.getDeletedCount());
		//Delete all the documents that meet the filter's conditions
		userCollection.deleteMany(Filters.eq("name", "manolo"));
		
		//Update the first document found that satisfies the conditions
		// Buscamos al usuario por su nombre y actualizamos su balance
		userCollection.updateOne(
		    Filters.eq("name", "Manu"), 
		    Updates.inc("balance", 10.0)
		);
		//Update all documents that satisfy the conditions in the filters
		// Ejemplo: Sube 20.0 al balance de TODOS los usuarios que sean de "Spain"
		userCollection.updateMany(
		    Filters.eq("country", "Spain"), 
		    Updates.inc("balance", 20.0)
		);
		
//		MongoCollection<User> users = db.getCollection("users", User.class);
//		users.insertOne(new User("manolo", Instant.now(), 0, "manu@gmail.com", "Spain"));
		
	}
}
