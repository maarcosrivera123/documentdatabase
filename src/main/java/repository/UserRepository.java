package repository;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;

import util.MongodbConnector;

public class UserRepository {

   private MongoCollection<Document> userCollection;

   public UserRepository() {
       MongoDatabase db = MongodbConnector.getInstance().getDatabase();
       userCollection = db.getCollection("users");
   }

   // --- GUARDAR ---
   public void save(String name, double balance, String email, String country) {
       Document doc = new Document()
               .append("name", name)
               .append("createdAt", Instant.now())
               .append("balance", balance)
               .append("email", email)
               .append("country", country);
       userCollection.insertOne(doc);
   }

   public void save(User u) {
       Document doc = new Document()
               .append("name", u.getName())
               .append("createdAt", Instant.now())
               .append("balance", u.getBalance())
               .append("email", u.getEmail())
               .append("country", u.getCountry());
       userCollection.insertOne(doc);
   }

   public void save(List<User> users) {
       List<Document> docs = new ArrayList<>();
       for (User u : users) {
           docs.add(new Document("name", u.getName())
                   .append("createdAt", Instant.now())
                   .append("balance", u.getBalance())
                   .append("email", u.getEmail())
                   .append("country", u.getCountry()));
       }
       if (!docs.isEmpty()) userCollection.insertMany(docs);
   }

   // --- BUSCAR (FIND) ---
   public List<Document> find() {
       return userCollection.find().into(new ArrayList<Document>());
   }

   public Document findByName(String name) {
       return userCollection.find(Filters.eq("name", name)).first();
   }

   public Document findByEmail(String email) {
       return userCollection.find(Filters.eq("email", email)).first();
   }

   // --- BORRAR ---
   public void deleteByName(String name) {
       userCollection.deleteOne(Filters.eq("name", name));
   }

   public void deleteById(String id) {
       userCollection.deleteOne(Filters.eq("_id", new ObjectId(id)));
   }

   // --- ACTUALIZAR ---
   public void update(User u) {
       userCollection.updateOne(
           Filters.eq("name", u.getName()), 
           Updates.combine(
               Updates.set("balance", u.getBalance()),
               Updates.set("email", u.getEmail()),
               Updates.set("country", u.getCountry())
           )
       );
   }

   public static void main(String[] args) {
       UserRepository ur = new UserRepository();
       
       // Guardamos uno de prueba
       ur.save("Manolopeng", 0.0, "em@gmail.com", "Spain");

       // Creamos objeto User (ahora no dará error)
       User u = new User("Manolotan", 0.0, "em@gmail.com", "Spain");
       ur.save(u);
       
       System.out.println("Proceso OK. Usuarios: " + ur.find().size());
   }
}